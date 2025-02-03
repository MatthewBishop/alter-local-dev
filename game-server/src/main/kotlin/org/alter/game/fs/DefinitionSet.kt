package org.alter.game.fs

import dev.openrune.cache.*
import dev.openrune.cache.filestore.decodeMap
import dev.openrune.cache.filestore.loadLocations
import dev.openrune.cache.filestore.map.SimpleMapDefinition
import io.github.oshai.kotlinlogging.KotlinLogging
import org.alter.game.model.Tile
import org.alter.game.model.World
import org.alter.game.model.entity.StaticObject
import org.alter.game.model.region.ChunkCoords
import org.alter.game.model.region.ChunkSet
import org.alter.game.service.xtea.XteaKeyService
import org.rsmod.routefinder.flag.CollisionFlag
import java.io.IOException

/**
 * A [DefinitionSet] is responsible for loading any relevant metadata found in
 * the game resources.
 *
 * @author Tom <rspsmods@gmail.com>
 */
class DefinitionSet {
    private var xteaService: XteaKeyService? = null

    fun loadRegions(
        world: World,
        chunks: ChunkSet,
        regions: IntArray,
    ) {
        val start = System.currentTimeMillis()

        var loaded = 0
        regions.forEach { region ->
            if (chunks.activeRegions.add(region)) {
                if (createRegion(world, region)) {
                    loaded++
                }
            }
        }
        logger.info { "Loaded $loaded regions in ${System.currentTimeMillis() - start}ms" }
    }

    /**
     * Creates an 8x8 [gg.rsmod.game.model.region.Chunk] region.
     */
    fun createRegion(
        world: World,
        id: Int,
    ): Boolean {
        if (xteaService == null) {
            xteaService = world.getService(XteaKeyService::class.java)
        }

        val x = id shr 8
        val y = id and 0xFF

        val mapData = CacheManager.cache.data(MAPS, "m${x}_$y") ?: return false

        val baseX: Int = id shr 8 and 255 shl 6
        val baseZ: Int = id and 255 shl 6

        val mapDef = decodeMap(mapData)

        /*
         * Apply the blocked tiles to the collision detection.
         */
        for (height in 0 until 4) {
            for (lx in 0 until 64) {
                for (ly in 0 until 64) {
                    // As an optimization, we use the `SimpleMapDefinition.BRIDGE` flag to
                    // make sure we don't add collision for tiles such as, and primarily,
                    // bridges. If for some reason we'd like to remove the custom `BRIDGE`
                    // flag, we have to use the `rule` function for `flags` here, so that
                    // the above tile flags are taken into account when applicable.
                    val flags = mapDef[lx, ly, height].toInt()
                    if (flags == 0) {
                        continue
                    }
                    val absX = baseX + lx
                    val absZ = baseZ + ly
                    if (height == 0 && (flags and SimpleMapDefinition.BRIDGE) != 0) {
                        continue
                    }
                    if ((flags and SimpleMapDefinition.BLOCK_MAP_SQUARE) != 0) {
                        val coords = ChunkCoords.fromTile((absX shr 3) - 6, (absZ shr 3) - 6)
                        world.chunks.get(coords, createIfNeeded = true)!! // TODO is this needed?
                        // TODO add blocked here
                        world.collision.add(absX, absZ, height, CollisionFlag.BLOCK_WALK)
                    }
                    if ((flags and SimpleMapDefinition.REMOVE_ROOFS) != 0) {
                        world.collision.add(absX, absZ, height, CollisionFlag.ROOF)
                    }
                    if ((flags and SimpleMapDefinition.COLOURED) != 0) {
                        world.collision.allocateIfAbsent(absX, absZ, height)
                    }
                }
            }
        }

        /**
         * EDIT: turns out i was wrong. the assumption made here didn't pan out as expected. the bandos godwars room door ended up having different flags to before.
         *
         * instead, i just use
         * world.collisionFlags.applyUpdate(update)
         *
         * like in the other places, and that works
         *
         */
        if (xteaService == null) {
            /*
             * If we don't have an [XteaKeyService], then we assume we don't
             * need to decrypt the files through xteas. This means the objects
             * from each region has to be decrypted a different way.
             *
             * If this is the case, you need to use [gg.rsmod.game.model.region.Chunk.addEntity]
             * to add the object to the world for collision detection.
             */
            return true
        }

        val keys = xteaService?.get(id) ?: XteaKeyService.EMPTY_KEYS
        try {
            val landData = CacheManager.cache.data(MAPS, "l${x}_$y", keys) ?: return false
            loadLocations(landData) { loc ->
                val tileFlags = mapDef[loc.localX, loc.localY, loc.height].toInt()
                val tileAboveFlags =
                    if (loc.height >= Tile.TOTAL_HEIGHT_LEVELS - 1) {
                        tileFlags
                    } else {
                        mapDef[loc.localX, loc.localY, loc.height + 1].toInt()
                    }
                val resolvedTileFlags =
                    if ((tileAboveFlags and SimpleMapDefinition.LINK_BELOW) != 0) {
                        tileAboveFlags
                    } else {
                        tileFlags
                    }
                // Take into account that any tile that has this bit flag will cause locs below
                // it to "visually" go one level down.
                val visualLevel =
                    if ((resolvedTileFlags and SimpleMapDefinition.LINK_BELOW) != 0) {
                        loc.height - 1
                    } else {
                        loc.height
                    }
                if (visualLevel < 0) {
                    return@loadLocations
                }

                val adjustedTile =
                    Tile(
                        baseX + loc.localX,
                        baseZ + loc.localY,
                        visualLevel,
                    )
                val obj = StaticObject(loc.id, loc.type, loc.orientation, adjustedTile)
                world.chunks.getOrCreate(adjustedTile).addEntity(world, obj, adjustedTile)
            }
            return true
        } catch (e: IOException) {
            logger.error { "${"Could not decrypt map region {}."} $id" }
            return false
        }
    }

    companion object {
        private val logger = KotlinLogging.logger {}
    }
}
