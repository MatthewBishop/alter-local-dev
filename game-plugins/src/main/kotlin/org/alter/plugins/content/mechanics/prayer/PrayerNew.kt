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
        //However this enum collides with the piety
        for (prayer in Prayer.values) {
            println(prayer)
            val item = CacheManager.getItem(prayer.item)
            val params = item.params!!
            println(params)
            val qp = params.get(630)
            println(qp)
            println(prayer.quickPrayerSlot)
            if(qp != prayer.quickPrayerSlot)
                println("MISS")
            else
                println("HIT")
        }
    }
}