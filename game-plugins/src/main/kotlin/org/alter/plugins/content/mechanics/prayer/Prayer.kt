package org.alter.plugins.content.mechanics.prayer

import dev.openrune.cache.CacheManager
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap

/**
 * @author Tom <rspsmods@gmail.com>
 */
object PrayerD {

    lateinit var overhead: List<Prayer>
    val values = Lach.prayerListNew
    val collisions = Int2ObjectOpenHashMap<List<Prayer>>()

    operator fun get(prayer: Prayer): List<Prayer> = collisions[prayer.quickPrayerSlot] ?: emptyList()

    init {
        collisions.putAll(loadMappedCollisions(values))
    }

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

data class Prayer(
    val item: Int,
    val varbit: Int,
    val defenceLevel: Int = 1,
    val drainEffect: Int,
    val named: String,
    val child: Int,
    val quickPrayerSlot: Int,
    val level: Int,
    val sound: Int
)

