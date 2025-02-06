package org.rsmod.game.coroutines102

import org.rsmod.coroutine.resume.DeferredResumeCondition
import org.rsmod.coroutine.resume.PredicateResumeCondition
import org.rsmod.coroutine.resume.TickResumeCondition
import org.rsmod.coroutine.suspension.GameCoroutineSuspension
import kotlin.coroutines.AbstractCoroutineContextElement
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.cancellation.CancellationException
import kotlin.coroutines.resume
import kotlin.reflect.KClass

public class GameCoroutineContextElement : AbstractCoroutineContextElement(CoroutineContextKey) {

    private var suspension: GameCoroutineSuspension<Any>? = null

    public val isSuspended: Boolean
        get() = suspension != null

    public val isIdle: Boolean
        get() = suspension == null

    public fun advance() {
        val coroutine = suspension ?: return
        val resume = coroutine.resume()
        if (resume && this.suspension === coroutine) {
            this.suspension = null
        }
    }

    public fun cancel(): Nothing {
        suspension = null
        throw CancellationException()
    }

    @Suppress("UNCHECKED_CAST")
    public fun pause(ticks: Int, continuation: Continuation<Unit>) {
        val state = TickResumeCondition(ticks)
        suspension = GameCoroutineSuspension(continuation, state) as GameCoroutineSuspension<Any>
    }

    @Suppress("UNCHECKED_CAST")
    public fun pause(condition: () -> Boolean, continuation: Continuation<Unit>) {
        val state = PredicateResumeCondition(condition)
        suspension = GameCoroutineSuspension(continuation, state) as GameCoroutineSuspension<Any>
    }

    @Suppress("UNCHECKED_CAST")
    public fun <T : Any> pause(type: KClass<T>, continuation: Continuation<T>) {
        val state = DeferredResumeCondition(type)
        suspension = GameCoroutineSuspension(continuation, state) as GameCoroutineSuspension<Any>
    }

    @Suppress("UNCHECKED_CAST")
    public fun resumeWith(value: Any) {
        val coroutine = suspension ?: error("${toString()} is not suspended.")
        val state = coroutine.condition
        if (state !is DeferredResumeCondition || state.type != value::class) {
            return
        }
        state.set(value)
        advance()
    }

    private fun <T> GameCoroutineSuspension<T>.resume(): Boolean {
        val deferred = condition.value()
        if (condition.resume() && deferred != null) {
            continuation.resume(deferred)
            return true
        }
        return false
    }

    override fun toString(): String = "GameCoroutineContextElement"

    internal companion object {

        internal object CoroutineContextKey : CoroutineContext.Key<GameCoroutineContextElement>

    }

    fun state() = suspension?.condition
}
