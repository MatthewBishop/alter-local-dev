package org.rsmod.game.coroutines102.state

import org.rsmod.game.coroutines.resume.ResumeCondition

internal class GameCoroutineTimedState(var ticks: Int) : ResumeCondition<Unit> {

    override fun resumeOrNull(): Unit? {
        if (--ticks == 0) return Unit
        return null
    }
}
