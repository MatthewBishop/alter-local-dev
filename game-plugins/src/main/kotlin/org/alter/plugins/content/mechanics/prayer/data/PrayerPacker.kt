package org.alter.plugins.content.mechanics.prayer.data

import dev.openrune.cache.CacheManager
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap

object PrayerPacker {

    fun pack() {
        val values = listOf(
            PrayerData(
                item = 20803,
                varbit = 4104,
                drainEffect = 3,
            ),
            PrayerData(
                item = 20804,
                varbit = 4105,
                drainEffect = 3,
            ),
            PrayerData(
                item = 20805,
                varbit = 4106,
                drainEffect = 3,
            ),
            PrayerData(
                item = 20821,
                varbit = 4122,
                drainEffect = 3,
            ),
            PrayerData(
                item = 20822,
                varbit = 4123,
                drainEffect = 3,
            ),
            PrayerData(
                item = 20806,
                varbit = 4107,
                drainEffect = 6,
            ),
            PrayerData(
                item = 20807,
                varbit = 4108,
                drainEffect = 6,
            ),
            PrayerData(
                item = 20808,
                varbit = 4109,
                drainEffect = 6,
            ),
            PrayerData(
                item = 20809,
                varbit = 4110,
                drainEffect = 1,
            ),
            PrayerData(
                item = 20810,
                varbit = 4111,
                drainEffect = 2,
            ),
            PrayerData(
                item = 20811,
                varbit = 4112,
                drainEffect = 2,
            ),
            PrayerData(
                item = 20823,
                varbit = 4124,
                drainEffect = 6,
            ),
            PrayerData(
                item = 20824,
                varbit = 4125,
                drainEffect = 6,
            ),
            PrayerData(
                item = 20812,
                varbit = 4113,
                drainEffect = 12,
            ),
            PrayerData(
                item = 20813,
                varbit = 4114,
                drainEffect = 12,
            ),
            PrayerData(
                item = 20814,
                varbit = 4115,
                drainEffect = 12,
            ),
            PrayerData(
                item = 20815,
                varbit = 4116,
                drainEffect = 12,
            ),
            PrayerData(
                item = 20816,
                varbit = 4117,
                drainEffect = 12,
            ),
            PrayerData(
                item = 20817,
                varbit = 4118,
                drainEffect = 12,
            ),
            PrayerData(
                item = 20825,
                varbit = 4126,
                drainEffect = 12,
            ),
            PrayerData(
                item = 20826,
                varbit = 4127,
                drainEffect = 12,
            ),
            PrayerData(
                item = 20818,
                varbit = 4119,
                drainEffect = 3,
            ),
            PrayerData(
                item = 20819,
                varbit = 4120,
                drainEffect = 6,
            ),
            PrayerData(
                item = 20820,
                varbit = 4121,
                drainEffect = 18,
            ),
            PrayerData(
                item = 20831,
                varbit = 5466,
                drainEffect = 3,
            ),
            PrayerData(
                item = 20828,
                varbit = 4128,
                defenceLevel = 65,
                drainEffect = 24,
            ),
            PrayerData(
                item = 20829,
                varbit = 4129,
                defenceLevel = 70,
                drainEffect = 24,
            ),
            PrayerData(
                item = 20827,
                varbit = 5464,
                defenceLevel = 70,
                drainEffect = 24,
            ),
            PrayerData(
                item = 20830,
                varbit = 5465,
                defenceLevel = 70,
                drainEffect = 24,
            )
        )

        for (prayer in values) {
            val item = prayer.item
            val params = CacheManager.getItem(item).params as Int2ObjectArrayMap<Any>
            params.put(65533, prayer.varbit)
            params.put(65534, prayer.defenceLevel)
            params.put(65535, prayer.drainEffect)
        }
    }

    class PrayerData(
        val item: Int,
        val varbit: Int,
        val defenceLevel: Int = 1,
        val drainEffect: Int,
    )
}