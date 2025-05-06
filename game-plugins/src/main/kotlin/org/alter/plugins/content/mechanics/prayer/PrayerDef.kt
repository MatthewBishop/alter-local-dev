package org.alter.plugins.content.mechanics.prayer

data class PrayerDef(
  val name: String,
  val child: Int,
  val quickPrayerSlot: Int,
  val level: Int,
  val sound: Int
)
