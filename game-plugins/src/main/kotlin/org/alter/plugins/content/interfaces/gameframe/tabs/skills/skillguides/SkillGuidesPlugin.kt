package org.alter.plugins.content.interfaces.gameframe.tabs.skills.skillguides

import org.alter.api.*
import org.alter.api.CommonClientScripts
import org.alter.api.CommonClientScripts.getClientScript
import org.alter.api.ext.*
import org.alter.game.*
import org.alter.game.model.*
import org.alter.game.plugin.*
import org.alter.plugins.content.interfaces.skillguides.SkillGuide

class SkillGuidesPlugin(
    r: PluginRepository,
    world: World,
    server: Server
) : KotlinPlugin(r, world, server) {
        
    init {

        onLogin {
            player.setVarbit(15321, 1)
        }

        SkillGuide.values().forEach { (child, bit) ->
            onButton(320, child) {
                if (!player.lock.canInterfaceInteract()) {
                    return@onButton
                }
                if (player.getVarbit(15321) == 0) {
                    player.setVarbit(4372, 0)
                    player.setVarbit(4371, bit)
                    player.setInterfaceEvents(interfaceId = 214, component = 25, from = -1, to = -1, setting = 0)
                    player.setInterfaceUnderlay(color = -1, transparency = -1)
                    player.openInterface(interfaceId = 214, dest = InterfaceDestination.MAIN_SCREEN)
                } else {
                    player.runClientScript(CommonClientScripts.MAIN_MODAL_OPEN, -1, -3)
                    player.openInterface(interfaceId = 860, dest = InterfaceDestination.MAIN_SCREEN, isModal = true)
                    player.runClientScript(getClientScript("skill_guide_v2_init"), bit, 0)
                    player.setInterfaceEvents(interfaceId = 860, component = 7, 0..200, InterfaceEvent.ClickOp1)
                }
            }
        }
        onButton(860, 4) {
            player.closeInterface(InterfaceDestination.MAIN_SCREEN)
        }

        for (section in 11..24) {
            onButton(214, section) {
                player.setVarbit(4372, section - 11)
            }
        }
    }
}
