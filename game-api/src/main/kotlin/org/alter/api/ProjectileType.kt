package org.alter.api

/**
 * @author Tom <rspsmods@gmail.com>
 */
sealed class ProjectileType(
    var startHeight: Int,
    val endHeight: Int,
    val delay: Int,
    val angle: Int,
    val steepness: Int,
) {

    data object BOLT : ProjectileType(startHeight = 38, endHeight = 36, delay = 41, angle = 5, steepness = 11)
    data object ARROW : ProjectileType(startHeight = 40, endHeight = 36, delay = 41, angle = 15, steepness = 11)
    data object JAVELIN : ProjectileType(startHeight = 38, endHeight = 36, delay = 42, angle = 1, steepness = 120)
    data object THROWN : ProjectileType(startHeight = 40, endHeight = 36, delay = 32, angle = 15, steepness = 11)
    data object CHINCHOMPA : ProjectileType(startHeight = 40, endHeight = 36, delay = 21, angle = 15, steepness = 11)
    data object MAGIC : ProjectileType(startHeight = 43, endHeight = 31, delay = 51, angle = 16, steepness = 64)

    fun calculateLife(distance: Int): Int =
        when (this) {
            THROWN -> distance * 5
            CHINCHOMPA -> distance * 5
            ARROW, BOLT -> Math.max(10, distance * 5)
            JAVELIN -> (distance * 3) + 2
        /*
         * Handled in [org.alter.plugins.content.combat.Combat.getProjectileLifespan].
         */
            MAGIC -> -1
        }
}
