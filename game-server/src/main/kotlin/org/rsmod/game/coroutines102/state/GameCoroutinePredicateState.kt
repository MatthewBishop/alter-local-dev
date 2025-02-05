package org.rsmod.game.coroutines102.state

import org.rsmod.game.coroutines.resume.ResumeCondition

internal class GameCoroutinePredicateState(private var condition: () -> Boolean) : ResumeCondition<Unit> {

    override fun resumeOrNull(): Unit? {
        if (condition.invoke()) return Unit
        return null
    }
}
