package org.alter.plugins.content.mechanics.prayer.data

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