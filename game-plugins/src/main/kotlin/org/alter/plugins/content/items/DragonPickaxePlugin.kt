package org.alter.plugins.content.items

import org.alter.api.*
import org.alter.game.*
import org.alter.game.model.*
import org.alter.game.plugin.*
import org.alter.plugins.content.combat.specialattack.SpecialAttacks

/**
 *  @author <a href="https://github.com/CloudS3c">Cl0ud</a>
 *  @author <a href="https://www.rune-server.ee/members/376238-cloudsec/">Cl0ud</a>
 */
class DragonPickaxePlugin(
    r: PluginRepository,
    world: World,
    server: Server
) : KotlinPlugin(r, world, server) {
        
    init {
        SpecialAttacks.register("item.dragon_pickaxe", 100, true) {
            player.getSkills().alterCurrentLevel(Skills.MINING, +3, 120)
            player.forceChat("Smashing!")
            player.animate(7138)
        }
    }
}
