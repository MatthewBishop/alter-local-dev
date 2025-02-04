package org.alter.api

import dev.openrune.cache.CacheManager

object CommonClientScripts {

    /**
     * Represents a client-side script, the script ID is looked up using the provided identifier.
     * Identifiers like 'closebutton_leave' can be found in the cs2-scripts repository on GitHub
     * (https://github.com/Joshua-F/cs2-scripts?tab=readme-ov-file), within entries like '28 [clientscript,closebutton_leave]'.
     * Here, 'closebutton_leave' specifically corresponds to a script managing a close button's leave event.
     *
     * @property identifier a unique identifier for the script; used for fetching script ID if `id` is -1
     * @author Mark7625
     */
    fun getClientScript(identifier: String): Int {
        return CacheManager.findScriptId(identifier)
    }

    val FOCUS_TAB = getClientScript("toplevel_sidebutton_switch")
    val WORLD_MAP_TILE = getClientScript("worldmap_transmitdata")
    val COMABT_LEVEL_SUMMARY = getClientScript("summary_sidepanel_combat_level_transmit")
    val SET_TEXT_ALIGN = getClientScript("if_settextalign")
    val CHATBOX_RESET_BACKGROUND = getClientScript("toplevel_chatbox_resetbackground")
    val SET_OPTIONS = getClientScript("objbox_setbuttons")
    val GE_SEARCH_ITEMS = getClientScript("meslayer_mode14")
    val INTERFACE_MENU = getClientScript("menu")
    val CHATBOX_MULTI = getClientScript("chatbox_multi_init")
    val SHOP_INIT = getClientScript("shop_main_init")
    val MAIN_MODAL_BACKGROUND = getClientScript("toplevel_mainmodal_background")
    val MAIN_MODAL_OPEN = getClientScript("toplevel_mainmodal_open")
    val INTERFACE_INV_INIT = getClientScript("interface_inv_init")
    val SKILL_MULTI_SETUP = getClientScript("skillmulti_setup")
    val INTRO_MUSIC_RESTORE = getClientScript("league_3_intro_music_restore")
    val GE_OFFER_SET_DESC = getClientScript("ge_offers_setdesc")
    val LOOTING_BAG_SETUP = getClientScript("wilderness_lootingbag_setup")
}