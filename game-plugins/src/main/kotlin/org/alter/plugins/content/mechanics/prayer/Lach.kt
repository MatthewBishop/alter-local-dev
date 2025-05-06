package org.alter.plugins.content.mechanics.prayer

import dev.openrune.cache.CacheManager
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
import java.nio.file.Paths

object Lach {

    @JvmStatic
    fun main(args: Array<String>) {
        val filestore = Paths.get("data", "cache")
        CacheManager.init(filestore, 228)
        load()
        //key=prayerid, value=itemid
//        load()
    }

    lateinit var prayerListNew: List<Prayer>

    private fun load() {
        PrayerPacker.pack()
        val enum = CacheManager.getEnum(4956)
        val values = enum.values as Int2ObjectOpenHashMap<Int>
        val prayers = mutableMapOf<Int, Prayer>()
        val prayerList = mutableListOf<Prayer>()
        for (entry in values.entries) {
            val pd = prayerDef(entry.value)
            prayers.put(entry.key, pd)
            prayerList.add(pd)
        }
        prayerListNew = prayerList
        println(prayers)
        println(prayers.size)
    }

    private fun prayerDef(item: Int): Prayer {
        val params = CacheManager.getItem(item).params!!
        return Prayer(
            item = item,
            varbit = params.get(65533) as Int,
            defenceLevel = params.get(65534) as Int,
            drainEffect = params.get(65535) as Int,
            named = params.get(1752).toString(),
            child = (params.get(1751) as Int) and 0xFFFF,
            quickPrayerSlot = params.get(630) as Int,
            level = params.get(1753) as Int,
            sound = params.get(1755) as Int
        )
    }
}