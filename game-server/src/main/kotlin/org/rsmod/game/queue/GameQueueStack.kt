package org.rsmod.game.queue

import kotlinx.coroutines.withContext
import org.rsmod.game.coroutines.complete.GameCoroutineSimpleCompletion
import org.rsmod.game.coroutines102.GameCoroutineContextElement
import java.util.*
import kotlin.coroutines.startCoroutine

private const val MAX_ACTIVE_QUEUES = 2

class GameQueueStack(
    private var currQueue: GameQueue? = null,
    private var currPriority: QueueType = QueueType.Weak,
    private val pendQueue: LinkedList<GameQueueBlock> = LinkedList()
) {

    val size: Int
        get() = pendQueue.size + (if (currQueue != null) 1 else 0)

    val idle: Boolean
        get() = currQueue == null

    internal fun queue(type: QueueType, block: suspend () -> Unit) {
        if (!overtakeQueues(type)) {
            return
        }
        if (size >= MAX_ACTIVE_QUEUES) {
            pendQueue.removeLast()
        }
        val queueBlock = GameQueueBlock(block)
        pendQueue.add(queueBlock)
    }

    internal fun clear() {
        currQueue = null
        currPriority = QueueType.Weak
        pendQueue.clear()
    }

    fun processCurrent() {
        val queue = currQueue ?: return
        queue.task.tryResume()
        if (queue.task.isIdle) {
            discardCurrent()
        }
    }

    suspend fun pollPending() {
        if (currQueue != null) return
        val ctx = pendQueue.poll() ?: return
        val task = GameCoroutineContextElement()
        val block = suspend { withContext(task) { ctx.block() } }
        block.startCoroutine(GameCoroutineSimpleCompletion)
        currQueue = GameQueue(task)
    }

    fun <T : Any> submitEvent(value: T) {
        val queue = currQueue ?: return
        queue.task.submit(value)
    }

    fun discardCurrent() {
        currQueue = null
        /* only reset priority if no other queue is pending */
        if (pendQueue.isEmpty()) {
            currPriority = QueueType.Weak
        }
    }

    private fun overtakeQueues(priority: QueueType): Boolean {
        if (priority == currPriority) {
            return true
        }
        if (!priority.overtake(currPriority)) {
            return false
        }
        if (priority != currPriority) {
            clear()
            currPriority = priority
        }
        return true
    }

    private fun QueueType.overtake(other: QueueType): Boolean = when (this) {
        QueueType.Normal -> other == QueueType.Weak
        QueueType.Strong -> true
        else -> false
    }
}
