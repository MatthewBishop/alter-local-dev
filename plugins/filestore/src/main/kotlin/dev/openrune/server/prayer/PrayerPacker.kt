package dev.openrune.server.prayer

import dev.openrune.cache.CacheManager
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap

/**
 * Utility object responsible for injecting prayer-related parameters into
 * the game cache. This prepares each prayer item with its corresponding
 * varbit, defence level requirement, and prayer point drain effect.
 *
 * The following cache parameter IDs are used:
 *  - 65533: Varbit ID controlling the prayer on/off state
 *  - 65534: Minimum Defence level required to enable this prayer
 *  - 65535: Prayer point drain amount
 *
 * @author Advo
 */
object PrayerPacker {

    /**
     * Packs all defined prayers into the cache by updating each item's
     * parameter map with the appropriate IDs and values:
     *
     *  - 65533: Varbit ID controlling the prayer on/off state
     *  - 65534: Minimum Defence level required to enable this prayer (default 1)
     *  - 65535: Prayer point drain amount
     */
    fun pack() {
        prayer(item = 20803, varbit = 4104, drainEffect = 1)
        prayer(item = 20804, varbit = 4105, drainEffect = 1)
        prayer(item = 20805, varbit = 4106, drainEffect = 1)
        prayer(item = 20821, varbit = 4122, drainEffect = 1)
        prayer(item = 20822, varbit = 4123, drainEffect = 1)
        prayer(item = 20806, varbit = 4107, drainEffect = 6)
        prayer(item = 20807, varbit = 4108, drainEffect = 6)
        prayer(item = 20808, varbit = 4109, drainEffect = 6)
        prayer(item = 20809, varbit = 4110, drainEffect = 1)
        prayer(item = 20810, varbit = 4111, drainEffect = 2)
        prayer(item = 20811, varbit = 4112, drainEffect = 2)
        prayer(item = 20823, varbit = 4124, drainEffect = 6)
        prayer(item = 20824, varbit = 4125, drainEffect = 6)
        prayer(item = 20812, varbit = 4113, drainEffect = 12)
        prayer(item = 20813, varbit = 4114, drainEffect = 12)
        prayer(item = 20814, varbit = 4115, drainEffect = 12)
        prayer(item = 20815, varbit = 4116, drainEffect = 12)
        prayer(item = 20816, varbit = 4117, drainEffect = 12)
        prayer(item = 20817, varbit = 4118, drainEffect = 12)
        prayer(item = 20825, varbit = 4126, drainEffect = 12)
        prayer(item = 20826, varbit = 4127, drainEffect = 12)
        prayer(item = 20818, varbit = 4119, drainEffect = 3)
        prayer(item = 20819, varbit = 4120, drainEffect = 6)
        prayer(item = 20820, varbit = 4121, drainEffect = 18)
        prayer(item = 20831, varbit = 5466, drainEffect = 3)
        prayer(item = 20828, varbit = 4128, defenceLevel = 65, drainEffect = 24)
        prayer(item = 20829, varbit = 4129, defenceLevel = 70, drainEffect = 24)
        prayer(item = 20827, varbit = 5464, defenceLevel = 70, drainEffect = 24)
        prayer(item = 20830, varbit = 5465, defenceLevel = 70, drainEffect = 24)
    }

    private fun prayer(
        item: Int,
        varbit: Int,
        defenceLevel: Int = 1,
        drainEffect: Int,
    ) {
        val params = CacheManager.getItem(item).params as Int2ObjectArrayMap<Any>
        params.put(65533, varbit)
        params.put(65534, defenceLevel)
        params.put(65535, drainEffect)
    }
}