package org.rsmod.game.coroutines102

import org.rsmod.coroutine.resume.DeferredResumeCondition
import org.rsmod.coroutine.resume.PredicateResumeCondition
import org.rsmod.coroutine.resume.ResumeCondition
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
        val suspension = suspension ?: return
        val condition = suspension.condition
        if (!condition.resume()) {
            return
        }
        // Important to remove the current suspension before the continuation is resumed, as the
        // resumed logic may set a new coroutine suspension point.
        this.suspension = null
        val continuation = suspension.continuation
        continuation.resume(condition.value())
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

    public fun resumeWith(value: Any) {
        val condition = suspension?.condition ?: error("Coroutine is not suspended: $this.")
        if (condition is DeferredResumeCondition && condition.type == value::class) {
            condition.set(value)
            advance()
        }
    }

    override fun toString(): String = "GameCoroutineContextElement"

    internal companion object {

        internal object CoroutineContextKey : CoroutineContext.Key<GameCoroutineContextElement>

    }

    fun state(): ResumeCondition<*>? = suspension?.condition
}
