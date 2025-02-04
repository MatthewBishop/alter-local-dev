package org.alter.api

/**
 * @author Tom <rspsmods@gmail.com>
 * https://osrs-docs.com/docs/packets/outgoing/updating/masks/hit/
 */
sealed class HitbarType(val id: Int, val pixelsWide: Int) {
    data object NORMAL : HitbarType(id = 0, pixelsWide = 30)
    data object MEDIUM : HitbarType(id = 5, pixelsWide = 60)
    data object LARGE : HitbarType(id = 1, pixelsWide = 100)
    data object LARGE_1X : HitbarType(id = 2, pixelsWide = 120)
    data object LARGE_2X : HitbarType(id = 3, pixelsWide = 140)
    data object LARGE_3X : HitbarType(id = 3, pixelsWide = 160)
    data object BLUE : HitbarType(id = 7, pixelsWide = 100)
    data object ORANGE : HitbarType(id = 8, pixelsWide = 120)
}
