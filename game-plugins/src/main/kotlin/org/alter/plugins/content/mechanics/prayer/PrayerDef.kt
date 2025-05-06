package org.alter.plugins.content.mechanics.prayer

// 2) A small data‐class for everything you used to pull in init:
data class PrayerDef(
  val name: String,
  val child: Int,
  val quickPrayerSlot: Int,
  val level: Int,
  val sound: Int
)
