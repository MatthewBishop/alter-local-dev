package dev.openrune.server.prayer

import dev.openrune.cache.CacheManager
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap

object PrayerDefinitions {

    lateinit var values: List<Prayer>
    fun getCollisions(prayer: Prayer): List<Prayer> = collisions[prayer.quickPrayerSlot] ?: emptyList()

    fun isOverhead(prayer: Prayer): Boolean = overhead.contains(prayer)

    fun load() {
        PrayerPacker.pack()
        val enum = CacheManager.getEnum(4956)
        val enumValues = enum.values as Int2ObjectOpenHashMap<Int>
        val prayerList = mutableListOf<Prayer>()
        for (entry in enumValues.entries) {
            prayerList.add(prayerDef(entry.value))
        }
        values = prayerList
        collisions.putAll(loadMappedCollisions(values))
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

    private lateinit var overhead: List<Prayer>
    private val collisions = Int2ObjectOpenHashMap<List<Prayer>>()

    private fun loadMappedCollisions(prayers: Iterable<Prayer>): Map<Int, List<Prayer>> {
        val attack = prayers.filter { it.quickPrayerSlot in CacheManager.getEnum(866).values.keys }
        val strength = prayers.filter { it.quickPrayerSlot in CacheManager.getEnum(867).values.keys }
        val defence = prayers.filter { it.quickPrayerSlot in CacheManager.getEnum(868).values.keys }
        overhead = prayers.filter { it.quickPrayerSlot in CacheManager.getEnum(869).values.keys }

        val collisions = Int2ObjectOpenHashMap<List<Prayer>>()
        for (prayer in prayers) {
            val collision = mutableListOf<Prayer>()
            if (prayer in attack) {
                collision += attack
            }
            if (prayer in strength) {
                collision += strength
            }
            if (prayer in defence) {
                collision += defence
            }
            if (prayer in overhead) {
                collision += overhead
            }
            if (collision.isNotEmpty()) {
                collisions[prayer.quickPrayerSlot] = collision.distinct()
            }
        }
        return collisions
    }
}