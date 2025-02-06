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

    private var coroutine: GameCoroutineSuspension<Any>? = null

    public val isSuspended: Boolean
        get() = coroutine != null

    public val isIdle: Boolean
        get() = coroutine == null

    public fun tryResume() {
        val coroutine = coroutine ?: return
        val resume = coroutine.resume()
        if (resume && this.coroutine === coroutine) {
            this.coroutine = null
        }
    }

    public fun cancel(): Nothing {
        coroutine = null
        throw CancellationException()
    }

    @Suppress("UNCHECKED_CAST")
    public fun pause(ticks: Int, continuation: Continuation<Unit>) {
        val state = TickResumeCondition(ticks)
        coroutine = GameCoroutineSuspension(continuation, state) as GameCoroutineSuspension<Any>
    }

    @Suppress("UNCHECKED_CAST")
    public fun pause(condition: () -> Boolean, continuation: Continuation<Unit>) {
        val state = PredicateResumeCondition(condition)
        coroutine = GameCoroutineSuspension(continuation, state) as GameCoroutineSuspension<Any>
    }

    @Suppress("UNCHECKED_CAST")
    public fun <T : Any> pause(type: KClass<T>, continuation: Continuation<T>) {
        val state = DeferredResumeCondition(type)
        coroutine = GameCoroutineSuspension(continuation, state) as GameCoroutineSuspension<Any>
    }

    @Suppress("UNCHECKED_CAST")
    public fun submit(value: Any) {
        val coroutine = coroutine as? GameCoroutineSuspension<Any> ?: error("${toString()} is not suspended.")
        val state = coroutine.condition
        if (state !is DeferredResumeCondition || state.type != value::class) {
            return
        }
        state.set(value)
        tryResume()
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

    fun state() = coroutine?.condition
}
