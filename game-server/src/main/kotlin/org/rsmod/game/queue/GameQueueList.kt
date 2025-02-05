package org.rsmod.game.queue

import kotlinx.coroutines.withContext
import org.rsmod.game.coroutines.complete.GameCoroutineSimpleCompletion
import org.rsmod.game.coroutines102.GameCoroutineContextElement
import java.util.*
import kotlin.coroutines.startCoroutine

class GameQueueList internal constructor(
    private val queues: MutableList<GameQueue> = mutableListOf(),
    private val pending: Queue<GameQueueBlock> = LinkedList()
) : List<GameQueue> by queues {

    internal fun queue(block: suspend () -> Unit) {
        val queueBlock = GameQueueBlock(block)
        pending.add(queueBlock)
    }

    internal fun cycle() {
        cycleQueues()
        addPending()
    }

    private fun cycleQueues() {
        queues.forEach { it.task.tryResume() }
        queues.removeIf { it.task.isIdle }
    }

    private fun addPending() {
        while (pending.isNotEmpty()) {
            val ctx = pending.poll() ?: break
            val task = GameCoroutineContextElement()
            val block = suspend { withContext(task) { ctx.block() } }
            val queue = GameQueue(task)
            block.startCoroutine(GameCoroutineSimpleCompletion)
            if (!queue.task.isIdle) {
                queues.add(queue)
            }
        }
    }
}
