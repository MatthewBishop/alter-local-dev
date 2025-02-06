package org.rsmod.coroutine.throwable

import kotlin.coroutines.cancellation.CancellationException

public object ScopeCancellationException : CancellationException()//not in rsmod2 currently