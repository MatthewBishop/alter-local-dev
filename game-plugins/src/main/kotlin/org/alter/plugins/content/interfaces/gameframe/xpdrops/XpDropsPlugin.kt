package org.alter.plugins.content.interfaces.gameframe.xpdrops

import org.alter.api.*
import org.alter.api.ext.*
import org.alter.game.*
import org.alter.game.model.*
import org.alter.game.plugin.*
import org.alter.plugins.content.interfaces.xpdrops.XpSettings

class XpDropsPlugin(
    r: PluginRepository,
    world: World,
    server: Server
) : KotlinPlugin(r, world, server) {
        
    init {
        val INTERFACE_ID = 122

        onButton(interfaceId = 160, component = 5) {
            val option = player.getInteractingOption()
            player.playSound(2266)

            when (option) {
                1 -> {
                    player.toggleVarbit(4702)
                    if (player.getVarbit(4702) == 1) {
                        player.openInterface(INTERFACE_ID, InterfaceDestination.XP_COUNTER)
                    } else {
                        player.closeInterface(INTERFACE_ID)
                    }
                }
                2 -> {
                    if (player.lock.canInterfaceInteract()) {
                        XpSettings.open(player)
                    }
                }
            }
        }
    }
}
