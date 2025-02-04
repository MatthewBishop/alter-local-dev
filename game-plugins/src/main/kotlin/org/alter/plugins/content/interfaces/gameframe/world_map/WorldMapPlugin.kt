package org.alter.plugins.content.interfaces.gameframe.world_map

import org.alter.api.InterfaceDestination
import org.alter.api.ext.*
import org.alter.game.Server
import org.alter.game.model.Tile
import org.alter.game.model.World
import org.alter.game.model.attr.AttributeKey
import org.alter.game.model.timer.TimerKey
import org.alter.game.plugin.KotlinPlugin
import org.alter.game.plugin.PluginRepository

class WorldMapPlugin(
    r: PluginRepository,
    world: World,
    server: Server
) : KotlinPlugin(r, world, server) {

    val UPDATE_TIMER = TimerKey()
    val LAST_TILE = AttributeKey<Tile>()

    init {
        onButton(interfaceId = 160, component = 53) {
            if (!player.lock.canInterfaceInteract()) {
                return@onButton
            }

            if (!player.isInterfaceVisible(595)) {
                /**
                 * @TODO All options were now swapped from 2 to 1's
                 */
                val opt = player.getInteractingOption()
                player.sendWorldMapTile()
                player.playSound(2266, 100)

                if (opt != 1) {
                    player.openInterface(interfaceId = 595, dest = InterfaceDestination.WORLD_MAP, fullscreen = false)
                    player.setInterfaceEvents(
                        interfaceId = 595,
                        component = 21,
                        range = 0..4,
                        setting = InterfaceEvent.ClickOp1
                    )
                } else {
                    //  160:53 -> opt 3 for FullScreen
                    player.queue {
                        player.animate(5354)
                        wait(1)
                        player.message("Fullscreen minimap was temporarily disabled.")
                        player.animate(7551)
                    }
                }
                player.timers[UPDATE_TIMER] = 1
            } else {
                player.closeInterface(595)
            }
        }

        /**
         * Esc key / 'x' closes.
         */
        onButton(interfaceId = 595, 4, 38) {
            player.closeInterface(595)
            player.openOverlayInterface(player.interfaces.displayMode)
            player.attr.remove(LAST_TILE)
            player.timers.remove(UPDATE_TIMER)
        }

        onTimer(UPDATE_TIMER) {
            if (player.isInterfaceVisible(595)) {
                /*
                 * Only send the world when the last tile recorded is not the same as
                 * the current one being stood on, so we're not needlessly sending the
                 * script every cycle.
                 */
                val lastTile = player.attr[LAST_TILE]
                if (lastTile == null || !lastTile.sameAs(player.tile)) {
                    player.sendWorldMapTile()
                    player.attr[LAST_TILE] = player.tile
                }

                player.timers[UPDATE_TIMER] = 1
            }
        }
    }
}
