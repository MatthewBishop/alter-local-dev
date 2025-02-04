package org.alter.api

/**
 * @author Tom <rspsmods@gmail.com>
 */
sealed class PrayerIcon(val id: Int) {
    data object NONE : PrayerIcon(id = -1)
    data object PROTECT_FROM_MELEE : PrayerIcon(id = 0)
    data object PROTECT_FROM_MISSILES : PrayerIcon(id = 1)
    data object PROTECT_FROM_MAGIC : PrayerIcon(id = 2)
    data object RETRIBUTION : PrayerIcon(id = 3)
    data object SMITE : PrayerIcon(id = 4)
    data object REDEMPTION : PrayerIcon(id = 5)
}
