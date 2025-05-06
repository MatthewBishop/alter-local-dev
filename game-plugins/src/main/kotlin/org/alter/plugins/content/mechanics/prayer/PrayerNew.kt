package org.alter.plugins.content.mechanics.prayer

import dev.openrune.cache.CacheManager
import java.nio.file.Paths

object PrayerNew {
    @JvmStatic
    fun main(args: Array<String>) {
        val filestore = Paths.get("data", "cache")
        CacheManager.init(filestore, 228)
        //Notes: Prayer.level is always 1753
        //Notes: 630 is the prayerid. this is always the same as quickPrayerSlot except for Smite, which is 17 in cache but 26 in the enum.
        //However this enum collides with the piety. checking rsmod1 this used to be 17 but was changed to 26 in alter.
        //the change was on commit 5cfd9f590ebfe9d5de61724f33f9ca70ba069ce0 and on this commit he set both the component and quick pray to same thing.

        //1755 is the  sound id. The values within the cache differ for rigour, augury, preserve.
        //alter had them using 3825 rather than 2685, 2670, 2679. 3825 is the piety sound.
        //1752 is the name
        //1751 is the component. The child is always equal to the component id from the combined id in the cache
        val bits = CacheManager.getVarbits().filter { it.value.varp == 83 }.values.toList()
        bits.forEach {
            println(it)
        }

        for (prayer in Prayer.values) {
            println(prayer)
            val item = CacheManager.getItem(prayer.item)
            val params = item.params!!
            println(params)
            val prayerId: Int = params.get(630) as Int
            println(prayerId)

            val bit = CacheManager.getVarbit(prayer.varbit)
            println(bit)
            println()
            if(prayerId != bit.startBit)
                println("MISS")
            else
                println("HIT")
        }
        println()
        Prayer.collisions.entries.forEach {
            println(it)
        }
    }
}