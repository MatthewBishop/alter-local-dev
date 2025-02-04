package org.alter.api

/**
 * @author Tom <rspsmods@gmail.com>
 */
sealed class GameframeTab(val id: Int) {
    data object ATTACK : GameframeTab(id = 0)
    data object SKILLS : GameframeTab(id = 1)
    data object QUEST : GameframeTab(id = 2)
    data object INVENTORY : GameframeTab(id = 3)
    data object EQUIPMENT : GameframeTab(id = 4)
    data object PRAYER : GameframeTab(id = 5)
    data object MAGIC : GameframeTab(id = 6)
    data object CLAN_CHAT : GameframeTab(id = 7)
    data object FRIENDS : GameframeTab(id = 8)
    data object IGNORES : GameframeTab(id = 9)
    data object LOG_OUT : GameframeTab(id = 10)
    data object SETTINGS : GameframeTab(id = 11)
    data object EMOTES : GameframeTab(id = 12)
    data object MUSIC : GameframeTab(id = 13)
}
