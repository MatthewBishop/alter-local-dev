package org.rsmod.game.queue

import kotlinx.coroutines.withContext
import org.alter.game.model.entity.Npc
import org.alter.game.model.entity.Player
import org.rsmod.game.coroutines.GameCoroutineContextElement
import org.rsmod.game.coroutines.GameCoroutineContinuation
import org.rsmod.game.coroutines.state.GameCoroutineTimedState
import kotlin.coroutines.startCoroutine

/**
 * @author Kris | 11/04/2022
 */
sealed interface QueueStack {
    val idle: Boolean
    fun hasScript(label: QueueLabel): Boolean
    fun count(label: QueueLabel): Int
    fun cycle()
    fun remove(label: QueueLabel): Boolean
}

class QueueScript(val type: QueueType, val label: QueueLabel?, val block: GameQueueBlock, var delay: Int)

class PlayerQueueStack(private val player: Player) : QueueStack {
    private val pendingScripts = ArrayDeque<QueueScript>()
    private val scripts = ArrayDeque<QueueScript>()
    private val weakScripts = ArrayDeque<QueueScript>()

    override val idle: Boolean get() = pendingScripts.isEmpty() && scripts.isEmpty() && weakScripts.isEmpty()
    override fun hasScript(label: QueueLabel): Boolean =
        pendingScripts.any { it.label == label } || scripts.any { it.label == label } || weakScripts.any { it.label == label }

    override fun count(label: QueueLabel): Int =
        pendingScripts.count { it.label == label } + scripts.count { it.label == label } + weakScripts.count { it.label == label }

    fun queue(type: QueueType, delay: Int, label: QueueLabel? = null, block: suspend () -> Unit) {
        pendingScripts.addLast(QueueScript(type, label, GameQueueBlock(block), delay))
    }

    override fun cycle() {
        removeAllExpiredScripts()
        movePendingScripts()
        processInitialScripts()
        weakScripts.forEach { it.delay-- }
        weakScripts.removeProcessedScripts()
    }

    private fun processInitialScripts() {
        if (scripts.isEmpty()) return
        val hasStrongScript = scripts.any { it.type == QueueType.Strong }
        if (hasStrongScript) player.closeInterface()
        scripts.forEach { it.delay-- }
        while (scripts.isNotEmpty()) {
            val count = scripts.removeProcessedScripts()
            removeAllExpiredScripts()
            if (pendingScripts.isNotEmpty() && pendingScripts.any { it.type == QueueType.Strong }) player.closeInterface()
            if (count <= 0) break
        }
    }

    /**
     * Must do removal only at specific times in the process cycle to avoid concurrent modifications on any of the collections.
     * Any script marked with a delay of [Int.MIN_VALUE] is deemed as expired and should not be processed, nor should it count for any
     * conditions after the expiration.
     */
    private fun removeAllExpiredScripts() {
        if (pendingScripts.isNotEmpty()) pendingScripts.removeAll { it.delay == Int.MIN_VALUE }
        if (weakScripts.isNotEmpty()) weakScripts.removeAll { it.delay == Int.MIN_VALUE }
        if (scripts.isNotEmpty()) scripts.removeAll { it.delay == Int.MIN_VALUE }
    }

    private fun ArrayDeque<QueueScript>.removeProcessedScripts(): Int {
        val currentCount = size
        removeAll { script ->
            if (script.delay == Int.MIN_VALUE) return@removeAll true
            if (script.type == QueueType.Strong) player.closeInterface()
            if (!script.canProcess()) return@removeAll false
            val task = GameCoroutineContextElement()
            val block = suspend { withContext(task) { script.block.block() } }
            if (!task.runScript(block)) return@removeAll true
            if (!task.isIdle) task.continueSuspension(script)
            return@removeAll true
        }
        return size - currentCount
    }

    private fun GameCoroutineContextElement.continueSuspension(script: QueueScript) {
        val isPaused = state() is GameCoroutineTimedState
        if (!isPaused) player.setSuspendedScript(this)
        else requeueSuspendedScript(script)
    }

    private fun GameCoroutineContextElement.requeueSuspendedScript(script: QueueScript) {
        val state = state() as? GameCoroutineTimedState
        val delay = state?.ticks ?: 0
        state?.ticks = 1
        queue(script.type, delay, script.label) {
            if (!continueScript()) return@queue
            if (idle) return@queue
            continueSuspension(script)
        }
    }

    private fun GameCoroutineContextElement.continueScript(): Boolean {
        return try {
            cycle()
            true
        } catch (e: Exception) {
            player.logException(e)
            false
        }
    }

    private fun GameCoroutineContextElement.runScript(block: suspend () -> Unit): Boolean {
        return try {
            block.startCoroutine(GameCoroutineContinuation)
            true
        } catch (e: Exception) {
            player.logException(e)
            false
        }
    }

    private fun QueueScript.canProcess(): Boolean =
        (type == QueueType.Soft || (!player.delayed() && !player.interfaces.containsModal())) && delay <= 0

    private fun movePendingScripts() {
        if (pendingScripts.isEmpty()) return
        pendingScripts.forEach { script ->
            if (script.type == QueueType.Weak) weakScripts.addLast(script) else scripts.addLast(script)
        }
        pendingScripts.clear()
    }

    fun clearWeak() {
        if (pendingScripts.isNotEmpty()) pendingScripts.removeAll { it.type == QueueType.Weak }
        if (weakScripts.isNotEmpty()) weakScripts.clear()
    }

    override fun remove(label: QueueLabel): Boolean {
        val count = pendingScripts.removeAndCount(label) + scripts.removeAndCount(label) + weakScripts.removeAndCount(label)
        return count > 0
    }

    private fun ArrayDeque<QueueScript>.removeAndCount(label: QueueLabel): Int {
        return count {
            if (it.label != label) return@count false
            it.delay = Int.MIN_VALUE
            return@count true
        }
    }
}

class NpcQueueStack(private val npc: Npc) : QueueStack {
    private val pendingScripts = ArrayDeque<QueueScript>()
    private val scripts = ArrayDeque<QueueScript>()

    override val idle: Boolean get() = pendingScripts.isEmpty() && scripts.isEmpty()
    override fun hasScript(label: QueueLabel): Boolean = pendingScripts.any { it.label == label } || scripts.any { it.label == label }
    override fun count(label: QueueLabel): Int = pendingScripts.count { it.label == label } + scripts.count { it.label == label }

    fun queue(delay: Int, label: QueueLabel? = null, block: suspend () -> Unit) {
        pendingScripts.addLast(QueueScript(QueueType.Normal, label, GameQueueBlock(block), delay))
    }

    override fun cycle() {
        removeAllExpiredScripts()
        movePendingScripts()
        processInitialScripts()
    }

    private fun processInitialScripts() {
        if (scripts.isEmpty()) return
        scripts.forEach { it.delay-- }
        scripts.removeProcessedScripts()
    }

    /**
     * Must do removal only at specific times in the process cycle to avoid concurrent modifications on any of the collections.
     * Any script marked with a delay of [Int.MIN_VALUE] is deemed as expired and should not be processed, nor should it count for any
     * conditions after the expiration.
     */
    private fun removeAllExpiredScripts() {
        if (pendingScripts.isNotEmpty()) pendingScripts.removeAll { it.delay == Int.MIN_VALUE }
        if (scripts.isNotEmpty()) scripts.removeAll { it.delay == Int.MIN_VALUE }
    }

    private fun ArrayDeque<QueueScript>.removeProcessedScripts() {
        val size = size
        var processPending = false
        removeAllIndexed { index, script ->
            val remove = script.process()
            if (pendingScripts.isNotEmpty() && index != size.dec()) {
                processPending = true
            }
            return@removeAllIndexed remove
        }
        /* If any script prior to the last script in [scripts] queues another script, all the pending queues are processed this same tick. */
        if (processPending) {
            pendingScripts.forEach { it.delay-- }
            pendingScripts.removeAllIndexed { _, script ->
                script.process()
            }
            scripts.addAll(pendingScripts)
            pendingScripts.clear()
        }
    }

    private fun QueueScript.process(): Boolean {
        if (delay == Int.MIN_VALUE) return true
        if (!canProcess()) return false
        val task = GameCoroutineContextElement()
        val block = suspend { withContext(task) { block.block() } }
        if (!task.runScript(block)) return true
        if (!task.isIdle) task.continueSuspension(this)
        return true
    }

    private inline fun <T> ArrayDeque<T>.removeAllIndexed(predicate: (index: Int, element: T) -> Boolean) {
        val iterator = listIterator()
        var index = 0
        while (iterator.hasNext()) {
            if (!iterator.hasNext()) break
            val next = iterator.next()
            if (predicate(index, next)) {
                iterator.remove()
            }
            index++
        }
    }

    private fun GameCoroutineContextElement.continueSuspension(script: QueueScript) {
        val isPaused = state() is GameCoroutineTimedState
        if (!isPaused) npc.setSuspendedScript(this)
        requeueSuspendedScript(script)
    }

    private fun GameCoroutineContextElement.requeueSuspendedScript(script: QueueScript) {
        val state = state() as? GameCoroutineTimedState
        val delay = state?.ticks ?: 0
        state?.ticks = 1
        queue(delay, script.label) {
            if (!continueScript()) return@queue
            if (idle) return@queue
            continueSuspension(script)
        }
    }

    private fun GameCoroutineContextElement.continueScript(): Boolean {
        return try {
            cycle()
            true
        } catch (e: Exception) {
            npc.logException(e)
            false
        }
    }

    private fun GameCoroutineContextElement.runScript(block: suspend () -> Unit): Boolean {
        return try {
            block.startCoroutine(GameCoroutineContinuation)
            true
        } catch (e: Exception) {
            npc.logException(e)
            false
        }
    }

    private fun QueueScript.canProcess(): Boolean = !npc.delayed() && delay <= 0

    private fun movePendingScripts() {
        if (pendingScripts.isEmpty()) return
        scripts.addAll(pendingScripts)
        pendingScripts.clear()
    }

    override fun remove(label: QueueLabel): Boolean {
        val count = pendingScripts.removeAndCount(label) + scripts.removeAndCount(label)
        return count > 0
    }

    private fun ArrayDeque<QueueScript>.removeAndCount(label: QueueLabel): Int {
        return count {
            if (it.label != label) return@count false
            it.delay = Int.MIN_VALUE
            return@count true
        }
    }
}
