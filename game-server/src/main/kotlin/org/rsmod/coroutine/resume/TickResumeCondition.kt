package org.rsmod.coroutine.resume

/**
 * Added from older rsmod. Ticks was made public
 */
public class TickResumeCondition(var ticks: Int) : ResumeCondition<Unit> {

    override fun resume(): Boolean =  --ticks == 0

    override fun value(): Unit = Unit

}