@file:Suppress("ktlint:standard:no-wildcard-imports")

package org.alter.game.service

import gg.rsmod.util.ServerProperties
import gg.rsmod.util.concurrency.ThreadFactoryBuilder
import io.github.oshai.kotlinlogging.KotlinLogging
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.asCoroutineDispatcher
import net.rsprot.crypto.xtea.XteaKey
import net.rsprot.protocol.game.outgoing.info.npcinfo.SetNpcUpdateOrigin
import net.rsprot.protocol.game.outgoing.info.util.BuildArea
import net.rsprot.protocol.game.outgoing.map.RebuildNormal
import net.rsprot.protocol.game.outgoing.map.RebuildRegion
import net.rsprot.protocol.game.outgoing.map.util.RebuildRegionZone
import net.rsprot.protocol.game.outgoing.worldentity.SetActiveWorld
import org.alter.game.model.Coordinate
import org.alter.game.model.Tile
import org.alter.game.model.World
import org.alter.game.model.entity.Npc
import org.alter.game.model.entity.Pawn
import org.alter.game.model.entity.Player
import org.alter.game.model.instance.InstancedChunkSet
import org.alter.game.model.region.Chunk
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.TimeUnit

/**
 * The service used to schedule and execute logic needed for the game to run properly.
 *
 * @author Tom <rspsmods@gmail.com>
 */
class GameService : Service {
    /**
     * The associated world with our current game.
     */
    lateinit var world: World

    /**
     * The max amount of incoming [org.alter.game.message.Message]s that can be
     * handled per cycle.
     */
    private var maxMessagesPerCycle = 0

    /**
     * The scheduler for our game cycle logic as well as coroutine dispatcher.
     */
    private val executor: ScheduledExecutorService =
        Executors.newSingleThreadScheduledExecutor(
            ThreadFactoryBuilder()
                .setNameFormat("game-context")
                .setUncaughtExceptionHandler { t, e -> logger.error(e) { "Error with thread $t" } }
                .build(),
        )

    /**
     * A list of jobs that will be executed on the next cycle after being
     * submitted.
     */
    private val gameThreadJobs = ConcurrentLinkedQueue<() -> Unit>()

    /**
     * The amount of ticks that have gone by since the last debug log.
     */
    private var debugTick = 0

    /**
     * The total time, in milliseconds, that the past [TICKS_PER_DEBUG_LOG]
     * cycles have taken to complete.
     */
    private var cycleTime = 0

    /**
     * The Kotlin Coroutine dispatcher to submit suspendable plugins.
     */
    val dispatcher: CoroutineDispatcher = executor.asCoroutineDispatcher()

    /**
     * The amount of time, in milliseconds, that each [GameTask] has taken away
     * from the game cycle.
     */
    private val taskTimes = Object2LongOpenHashMap<String>()

    /**
     * The amount of time, in milliseconds, that [PlayerCycleTask]
     * has taken for each [org.alter.game.model.entity.Player].
     */
    internal val playerTimes = Object2LongOpenHashMap<String>()

    /**
     * This flag indicates that the game cycles should pause.
     *
     * Should not be used without proper knowledge of how it works!
     */
    internal var pause = false

    override fun init(
        server: org.alter.game.Server,
        world: World,
        serviceProperties: ServerProperties,
    ) {
        this.world = world
        maxMessagesPerCycle = serviceProperties.getOrDefault("messages-per-cycle", 30)
    }

    override fun bindNet(
        server: org.alter.game.Server,
        world: World,
    ) {
        executor.scheduleAtFixedRate(this::cycle, 0, world.gameContext.cycleTime.toLong(), TimeUnit.MILLISECONDS)
    }

    /**
     * Submits a job that must be performed on the game-thread.
     */
    fun submitGameThreadJob(job: Function0<Unit>) {
        gameThreadJobs.offer(job)
    }

    private fun cycle() {
        if (pause) {
            return
        }
        val start = System.currentTimeMillis()

        /*
         * Clear the time it has taken to complete [GameTask]s from last cycle.
         */
        taskTimes.clear()
        playerTimes.clear()

        /*
         * Execute any logic jobs that were submitted.
         */
        gameThreadJobs.forEach { job ->
            try {
                job()
            } catch (e: Exception) {
                logger.error(e) { "Error executing game-thread job." }
            }
        }
        /*
         * Reset the logic jobs as they have been completed.
         */
        gameThreadJobs.clear()

        world.players.forEach { p ->
            val start = System.currentTimeMillis()
            p.handleMessages()
            /*
             * Log the time it takes for the task to handle all the player's
             * incoming messages.
             */
            val time = System.currentTimeMillis() - start
            playerTimes.merge(p.username, time) { _, oldTime -> oldTime + time }
        }

        world.queueList.cycle()

        world.npcs.forEach { n ->
            n.queues.cycle()
            n.cycle()
            n.npcPreSynchronizationTask()
        }

        world.players.forEach { p ->
            val start = System.currentTimeMillis()
            p.queues.cycle()
            p.cycle()
            p.playerPreSynchronizationTask()
            /*
             * Log the time it takes for task to handle the player's cycle
             * logic.
             */
            val time = System.currentTimeMillis() - start
            playerTimes.merge(p.username, time) { _, oldTime -> oldTime + time }
        }

        world.players.forEach { p ->
            p.changeChunks(world, createChunkIfNeeded = true)
        }

        world.npcs.forEach { npc ->
            if (npc.isActive()) {
                npc.changeChunks(world, createChunkIfNeeded = CREATE_CHUNK_FOR_NPC)
            }
        }

        for (i in 0 until world.npcs.capacity) {
            val npc = world.npcs[i] ?: continue
            if (npc.owner?.isOnline == false) {
                world.remove(npc)
            }
        }

        val taskStart = System.currentTimeMillis()
        processLogic(world)
        taskTimes["sequential"] = System.currentTimeMillis() - taskStart

        world.cycle()

        /*
         * Calculate the time, in milliseconds, it took for this cycle to complete
         * and add it to [cycleTime].
         */
        cycleTime += (System.currentTimeMillis() - start).toInt()

        if (debugTick++ >= TICKS_PER_DEBUG_LOG) {
            val freeMemory = Runtime.getRuntime().freeMemory()
            val totalMemory = Runtime.getRuntime().totalMemory()
            val maxMemory = Runtime.getRuntime().maxMemory()

            /*
             * Description:
             *
             * Cycle time:
             * the average time it took for a game cycle to
             * complete the last [TICKS_PER_DEBUG_LOG] game cycles.
             *
             * Entities:
             * The amount of entities in the world.
             * p: players
             * n: npcs
             *
             * Map:
             * The amount of map entities that are currently active.
             * c: chunks [org.alter.game.model.region.Chunk]
             * r: regions
             * i: instanced maps [org.alter.game.model.instance.InstancedMap]
             *
             * Mem Usage:
             * Memory usage statistics.
             * U: used memory, in megabytes
             * R: reserved memory, in megabytes
             * M: max memory available, in megabytes
             */
            logger.info("[Cycle time: {}ms] [Entities: {}p / {}n] [Map: {}c / {}r / {}i] [Mem usage: U={}MB / R={}MB / M={}MB].",
                   cycleTime / TICKS_PER_DEBUG_LOG, world.players.count(), world.npcs.count(),
                   world.chunks.getActiveChunkCount(), world.chunks.getActiveRegionCount(), world.instanceAllocator.activeMapCount,
                   (totalMemory - freeMemory) / (1024 * 1024), totalMemory / (1024 * 1024), maxMemory / (1024 * 1024))
            debugTick = 0
            cycleTime = 0
        }

        val freeTime = world.gameContext.cycleTime - (System.currentTimeMillis() - start)
        if (freeTime < 0) {
            /**
             * @TODO
             * If the cycle took more than [GameContext.cycleTime]ms, we log the
             * occurrence as well as the time each [GameTask] took to complete,
             * as well as how long each [org.alter.game.model.entity.Player] took
             * to process this cycle.
             */
            logger.error { "Cycle took longer than expected: ${(-freeTime) + world.gameContext.cycleTime}ms / ${world.gameContext.cycleTime}ms!" }
            logger.error { taskTimes.toList().sortedByDescending { (_, value) -> value }.toMap() }
            logger.error { playerTimes.toList().sortedByDescending { (_, value) -> value }.toMap() }
        }
    }

    private fun <T : Pawn> T.changeChunks(
        world: World,
        createChunkIfNeeded: Boolean,
    ) {
        val lastTile = lastChunkTile
        val sameTile = lastTile?.sameAs(tile) ?: false

        if (sameTile) {
            return
        }

        if (lastTile != null) {
            world.chunks.get(lastTile)?.removeEntity(world, this, lastTile)
        }

        world.chunks.get(tile, createIfNeeded = createChunkIfNeeded)?.addEntity(world, this, tile)
        lastChunkTile = Tile(tile)
    }

    companion object {
        private val logger = KotlinLogging.logger {}

        /**
         * The amount of ticks that must go by for debug info to be logged.
         */
        private const val TICKS_PER_DEBUG_LOG = 10

        /**
         * Flag that specifies if [org.alter.game.model.region.Chunk] should be
         * created if an npc is on it and it doesn't already exist.
         */
        private const val CREATE_CHUNK_FOR_NPC = false
    }


    private fun processLogic(world: World) {
        val worldPlayers = world.players
        val worldNpcs = world.npcs

        worldPlayers.forEach(Player::playerCoordCycleTask)

        world.network.worldEntityInfoProtocol.update()

        // First off, write the world entity info to the client - it must
        // be aware of the updates before receiving the rebuild world entity packets
        world.players.forEach {
            if (it.entityType.isHumanControlled && it.initiated) {
                it.write(it.worldEntityInfo.toPacket()) // try-catch it, this _can_ throw exceptions during .toPacket()
            }
        }

        world.players.forEach {
            if (it.entityType.isHumanControlled && it.initiated) {
                // If the player is not on a dynamic world entity, we can set the
                // origin point as the local player coordinate
                val (x, z, level) = it.tile
                it.npcInfo.updateCoord(-1, level, x, z)
                it.playerInfo.updateRenderCoord(-1, level, x, z)
            }
        }
        world.network.playerInfoProtocol.update()
        world.network.npcInfoProtocol.update()

        world.players.forEach {
            /**
             * Non-human [org.alter.game.model.entity.Player]s do not need this
             * to send any synchronization data to their game-client as they do
             * not have one.
             */
            if (it.entityType.isHumanControlled && it.initiated) {
                it.write(SetActiveWorld(SetActiveWorld.RootWorldType(it.tile.height)))
                it.write(it.playerInfo.toPacket()) // try-catch it, this _can_ throw exceptions during .toPacket()
                it.write(
                    SetNpcUpdateOrigin(
                        it.tile.x - (it.buildArea.zoneX shl 3),
                        it.tile.z - (it.buildArea.zoneZ shl 3),
                    ),
                )
                it.write(it.npcInfo.toPacket(-1))
            }
        }

        for (n in worldNpcs.entries) {
            n?.npcPostSynchronizationTask()
        }
        worldPlayers.forEach(Player::postCycle)
    }
}


fun Player.playerPreSynchronizationTask() {
    val pawn = this
    pawn.movementQueue.cycle()
    val last = pawn.lastKnownRegionBase
    val current = pawn.tile
    if (last == null || shouldRebuildRegion(last, current)) {
        val regionX = ((current.x shr 3) - (Chunk.MAX_VIEWPORT shr 4)) shl 3
        val regionZ = ((current.z shr 3) - (Chunk.MAX_VIEWPORT shr 4)) shl 3
        // @TODO UpdateZoneFullFollowsMessage
        pawn.lastKnownRegionBase = Coordinate(regionX, regionZ, current.height)
        val xteaService = pawn.world.xteaKeyService!!
        val instance = pawn.world.instanceAllocator.getMap(current)
        val rebuildMessage =
            when {
                instance != null -> {
                    RebuildRegion(
                        current.x shr 3,
                        current.z shr 3,
                        true,
                        object : RebuildRegion.RebuildRegionZoneProvider {
                            override fun provide(
                                zoneX: Int,
                                zoneZ: Int,
                                level: Int,
                            ): RebuildRegionZone? {
                                val coord = InstancedChunkSet.getCoordinates(zoneX, zoneZ, level)
                                val chunk = instance.chunks.values[coord] ?: return null
                                return RebuildRegionZone(
                                    chunk.zoneX,
                                    chunk.zoneZ,
                                    chunk.height,
                                    chunk.rot,
                                    XteaKey.ZERO,
                                )
                            }
                        },
                    )
                }
                else -> RebuildNormal(current.x shr 3, current.z shr 3, -1, xteaService)
            }
        pawn.buildArea =
            BuildArea((current.x ushr 3) - 6, (current.z ushr 3) - 6).apply {
                pawn.playerInfo.updateBuildArea(-1, this)
                pawn.npcInfo.updateBuildArea(-1, this)
                pawn.worldEntityInfo.updateBuildArea(this)
            }
        pawn.write(rebuildMessage)
    }
}

private fun shouldRebuildRegion(
    old: Coordinate,
    new: Tile,
): Boolean {
    val dx = new.x - old.x
    val dz = new.z - old.z

    return dx <= Player.NORMAL_VIEW_DISTANCE || dx >= Chunk.MAX_VIEWPORT - Player.NORMAL_VIEW_DISTANCE - 1 ||
            dz <= Player.NORMAL_VIEW_DISTANCE || dz >= Chunk.MAX_VIEWPORT - Player.NORMAL_VIEW_DISTANCE - 1
}

fun Npc.npcPreSynchronizationTask() {
    val pawn = this
    pawn.movementQueue.cycle()
}

fun Npc.npcPostSynchronizationTask() {
    val pawn = this
    val oldTile = pawn.lastTile
    val moved = oldTile == null || !oldTile.sameAs(pawn.tile)

    if (moved) {
        pawn.lastTile = Tile(pawn.tile)
    }
    pawn.moved = false
    pawn.steps = null
}

/**
 * Updates the coords for all players within the rsprot library. This is run after processing to properly account for
 * displacement effects [dspear, etc]
 */
fun Player.playerCoordCycleTask() {
    this.playerInfo.updateCoord(this.tile.height, this.tile.x, this.tile.z)
    this.npcInfo.updateCoord(-1, this.tile.height, this.tile.x, this.tile.z)
    this.worldEntityInfo.updateCoord(-1, this.tile.height, this.tile.x, this.tile.z)
}
