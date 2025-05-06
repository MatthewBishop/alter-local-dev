package org.alter.plugins.content.mechanics.prayer

import dev.openrune.cache.CacheManager

// 3) A singleton to load all of them at startup:
object PrayerDefinitions {
  private val defs: Map<Prayer, PrayerDef> = Prayer.entries.associateWith { p ->
    val params = CacheManager.getItem(p.item).params!!
    PrayerDef(
      name            = params.get(1752).toString(),
      child           = (params.get(1751) as Int) and 0xFFFF,
      quickPrayerSlot = params.get(630) as Int,
      level           = params.get(1753) as Int,
      sound           = params.get(1755) as Int
    )
  }

  operator fun get(p: Prayer): PrayerDef = defs[p]!!
}
