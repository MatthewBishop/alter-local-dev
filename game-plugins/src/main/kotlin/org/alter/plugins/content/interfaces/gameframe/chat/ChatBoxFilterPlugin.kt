package org.alter.plugins.content.interfaces.gameframe.chat

import org.alter.api.*
import org.alter.api.CommonClientScripts
import org.alter.api.ext.*
import org.alter.game.*
import org.alter.game.model.*
import org.alter.game.model.entity.Player
import org.alter.game.model.queue.*
import org.alter.game.plugin.*

/**
 * @author CloudS3c
 */
class ChatBoxFilterPlugin(
    r: PluginRepository,
    world: World,
    server: Server
) : KotlinPlugin(r, world, server) {

    init {

        onLogin {
            player.setVarbit(8119, 1)
        }

        onButton(162, 7) {
            when (player.getInteractingOption()) {
                1 -> {
                    player.toggleVarbit(26)
                }

                2 -> {
                    player.queue { dialog(player, this) }
                }
            }
        }

        listOf(15, 19, 23).forEach {
            onButton(162, it) {
                player.setVarbit(
                    when (it) {
                        15 -> 13674
                        19 -> 928
                        23 -> 929
                        else -> {
                            return@onButton
                        }
                    },
                    when (player.getInteractingOption()) {
                        // Option : Varbit Value
                        4 -> 2
                        3 -> 1
                        2 -> 0
                        else -> {
                            println("[${162} : $it] ${player.getInteractingOption()} Interacting Option is unknown.")
                            return@onButton
                        }
                    },
                )
            }
        }
        listOf(11, 27).forEach {
            onButton(162, it) {
                // Handled @TODO add setting to log these buttons that are being handled but should not do anything.
            }
        }

        onButton(162, 31) {
            player.runClientScript(CommonClientScripts.MAIN_MODAL_OPEN, -1, -1)
            player.openInterface(553, InterfaceDestination.MAIN_SCREEN)
            //TODO This script is no longer used
            //player.runClientScript(1104, 1, 1)
        }
        /**
         * @TODO Needs BUG_REPPORT packet.
         */
        onButton(553, 31) {
            player.message("Unhandled yet, will be fixed later.")
        }
    }

    private suspend fun dialog(player: Player, it: QueueTask) {
        when (
            it.options(
                player, "Filter them." /* Filter or unfilter.*/,
                "Do not filter them.",
                title = "Boss kill-counts are not blocked by the spam filter.",
            )
        ) {
            1 -> {
                it.messageBox(player, "Boss kill-count messages that you receive in future will not be blocked by the spam filter.")
            }
            2 -> {
                it.messageBox(player, "CBA For now... Later.")
            }
        }
    }
}