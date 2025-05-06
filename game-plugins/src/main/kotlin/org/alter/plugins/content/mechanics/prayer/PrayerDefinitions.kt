package org.alter.plugins.content.mechanics.prayer

import dev.openrune.cache.CacheManager

object PrayerDefinitions {
  private val defs: Map<Prayer, PrayerDef> = PrayerD.values.associateWith { p ->
    val params = CacheManager.getItem(p.item).params!!
    PrayerDef(
      item = p.item,
      varbit = params.get(65533) as Int,
      defenceLevel = params.get(65534) as Int,
      drainEffect = params.get(65535) as Int,
      name            = params.get(1752).toString(),
      child           = (params.get(1751) as Int) and 0xFFFF,
      quickPrayerSlot = params.get(630) as Int,
      level           = params.get(1753) as Int,
      sound           = params.get(1755) as Int
    )
  }

  operator fun get(p: Prayer): PrayerDef = defs[p]!!
}