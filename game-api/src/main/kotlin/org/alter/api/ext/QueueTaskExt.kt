package org.alter.api.ext

import dev.openrune.cache.CacheManager.getNpc
import net.rsprot.protocol.game.incoming.resumed.ResumePObjDialog
import net.rsprot.protocol.game.incoming.resumed.ResumePauseButton
import org.alter.api.CommonClientScripts
import org.alter.api.CommonClientScripts.getClientScript
import org.alter.game.model.attr.INTERACTING_NPC_ATTR
import org.alter.game.model.entity.Player
import org.alter.game.model.queue.QueueTask
import org.alter.rscm.RSCM.getRSCM
import org.rsmod.game.coroutines102.pause
import org.rsmod.game.coroutines102.stop

/**
 * The child id of the chat box in the gameframe interface. This can change
 * with revision.
 */
const val CHATBOX_CHILD = 565

/**
 * The id for the appearance interface.
 */
const val APPEARANCE_INTERFACE_ID = 679

/**
 * The default action that will occur when interrupting or finishing a dialog.
 */
private fun closeDialog(player: Player): QueueTask.() -> Unit =
    {
        player.closeComponent(parent = 162, child = CHATBOX_CHILD)
    }

/**
 * Invoked when input dialog queues are interrupted.
 */
private fun closeInput(player: Player): QueueTask.() -> Unit = {
        player.closeInputDialog()
    }


private fun closeAppearance(player: Player): QueueTask.() -> Unit = {
    player.closeInterface(APPEARANCE_INTERFACE_ID)
}

/**
 * Prompts the player with options.
 *
 * @return
 * The id of the option chosen. The id can range from [1] inclusive to [options.size] inclusive.
 */
// suspend fun QueueTask.options(vararg options: String, title: String = "Select an Option", next: String = "Next Page", back: String = "Back", optionIndex: Int = 0): Int {
suspend fun QueueTask.options(
    player: Player,
    vararg options: String,
    title: String = "Select an Option",
    fullSize: Boolean = true
): Int {
    /**
     *
    player.sendTempVarbit(5983, 1)
     */
    player.sendTempVarbit(10670, if (fullSize) 1 else 0)
    player.runClientScript(CommonClientScripts.CHATBOX_RESET_BACKGROUND)
    player.openInterface(parent = 162, child = CHATBOX_CHILD, interfaceId = 219)
    player.runClientScript(CommonClientScripts.CHATBOX_MULTI, title, options.joinToString("|"))
    player.setInterfaceEvents(interfaceId = 219, component = 1, from = 1, to = options.size, setting = 1)
//    terminateAction = closeDialog(player)
//    waitReturnValue()
//    terminateAction!!(this)
//    return (requestReturnValue as? ResumePauseButton)?.sub ?: -1
    val input = pause(ContinueDialogue::class)
    if (input.component.interfaceId != dialogueBox.id) {
        stop()
    }
    closeDialog(player)
    return input.slot
}

/**
 * Prompts the player with an input dialog where they can only enter an integer.
 *
 * @return
 * The integer input.
 */
suspend fun QueueTask.inputInt(
    player: Player,
    description: String = "Enter amount"
): Int {
    player.runClientScript(getClientScript("meslayer_mode7"), description)

    val input = pause(IntChatInput::class)
    return input.amount
//    terminateAction = closeInput(player)
//    waitReturnValue()
//    terminateAction!!(this)
//
//    return requestReturnValue as? Int ?: -1
}

/**
 * Prompts the player with a chatbox interface that allows them to search
 * for an item.
 *
 * @return
 * The selected item's id.
 */
suspend fun QueueTask.searchItemInput(
    player: Player,
    message: String
): Int {
    player.runClientScript(CommonClientScripts.GE_SEARCH_ITEMS, message, 1, -1)

    val input = pause(ResumePObjDialog::class)
    return input.obj
//    terminateAction = closeInput(player)
//    waitReturnValue()
//
//    return requestReturnValue as? Int ?: -1
}

/**
 * Prompts the player with a chatbox interface that allows them to search
 * for an item.
 * Difference from [QueueTask.searchItemInput] It let's you choose untradeable items too.
 *
 * @return
 * The selected item's id.
 */
suspend fun QueueTask.searchItemInputT(
    player: Player,
    message: String
): Int {
    player.runClientScript(CommonClientScripts.GE_SEARCH_ITEMS, message, 0, -1)
    val input = pause(ResumePObjDialog::class)
    return input.obj

//    terminateAction = closeInput(player)
//    waitReturnValue()
//
//    return requestReturnValue as? Int ?: -1
}

/**
 * Sends a normal message dialog.
 *
 * @message
 * The message to render on the dialog box.
 *
 * @lineSpacing
 * The spacing, in pixels, in between each line that will be rendered on the
 * dialog box.
 */
suspend fun QueueTask.messageBox(
    player: Player,

    message: String,
    lineSpacing: Int = 31,
    continues: Boolean = false,
) {
    player.openInterface(parent = 162, child = CHATBOX_CHILD, interfaceId = 229)
    player.setComponentText(interfaceId = 229, component = 1, text = message)
    player.runClientScript(CommonClientScripts.SET_TEXT_ALIGN, 1, 1, lineSpacing, 15007745)
    player.setInterfaceEvents(interfaceId = 229, component = 2, range = -1..-1, setting = 1)

    if (continues) {
        player.setComponentText(interfaceId = 229, component = 2, text = "")
        return
    }
    player.setComponentText(interfaceId = 229, component = 2, text = "Click here to continue")

//    terminateAction = closeDialog(player)
//    waitReturnValue()
//    terminateAction!!(this)
    val input = pause(ResumePauseButton::class)
//    if (input.component.interfaceId != dialogueBox.id) {
//        stop()
//    }
    closeDialog(player)
}

/**
 * Send a dialog with an npc's head model.
 *
 * @param message
 * The message to render on the dialog box.
 *
 * @npc
 * The npc id which represents the npc that will be drawn on the dialog box.
 * If set to -1, the npc id will be set to the player's interacting npc. If the
 * player is not interacting with an npc, a [RuntimeException] will be thrown.
 *
 * @animation
 * The animation id of the npc's head model.
 *
 * @title
 * The title of the dialog, if left as null, the npc's name will be used.
 */
suspend fun QueueTask.chatNpc(
    player: Player,
    message: String,
    npc: Int = -1,
    animation: Int = 588,
    title: String? = null,
) {
    val npcId =
        if (npc != -1) {
            npc
        } else {
            player.attr[INTERACTING_NPC_ATTR]?.get()?.getTransform(
                player,
            ) ?: throw RuntimeException("Npc id must be manually set as the player is not interacting with an npc.")
        }
    val dialogTitle = title ?: getNpc(npcId).name

    player.runClientScript(CommonClientScripts.CHATBOX_RESET_BACKGROUND)
    player.openInterface(parent = 162, child = CHATBOX_CHILD, interfaceId = 231)
    player.setComponentNpcHead(interfaceId = 231, component = 2, npc = npcId)
    player.setComponentAnim(interfaceId = 231, component = 2, anim = animation)
    player.setComponentText(interfaceId = 231, component = 4, text = dialogTitle)
    player.setComponentText(interfaceId = 231, component = 6, text = message)
    player.runClientScript(CommonClientScripts.SET_TEXT_ALIGN, 1, 1, 16, 15138822)
    player.setInterfaceEvents(interfaceId = 231, component = 4, from = -1, to = -1, setting = 1)
    player.setComponentText(interfaceId = 231, component = 5, text = "Click here to continue")

//    terminateAction = closeDialog(player)
//    waitReturnValue()
//    terminateAction!!(this)
    val input = pause(ResumePauseButton::class)
//    if (input.component.interfaceId != dialogueBox.id) {
//        stop()
//    }
    closeDialog(player)
}

/**
 * Send a dialog with your player's head model.
 *
 * @param message
 * The message to render on the dialog box.
 */

suspend fun QueueTask.chatPlayer(
    player: Player,
    message: String,
    animation: Int = 588,
    title: String? = null,
) {
    val dialogTitle = title ?: player.username

    player.runClientScript(CommonClientScripts.CHATBOX_RESET_BACKGROUND)
    player.openInterface(parent = 162, child = CHATBOX_CHILD, interfaceId = 217)
    player.setComponentPlayerHead(interfaceId = 217, component = 2)
    player.setComponentAnim(interfaceId = 217, component = 2, anim = animation)
    player.setComponentText(interfaceId = 217, component = 4, text = dialogTitle)
    player.setComponentText(interfaceId = 217, component = 6, text = message)
    player.runClientScript(CommonClientScripts.SET_TEXT_ALIGN, 1, 1, 16, 14221316)
    player.setInterfaceEvents(interfaceId = 217, component = 3, from = -1, to = -1, setting = 1)
    player.setComponentText(interfaceId = 217, component = 5, text = "Click here to continue")

//    terminateAction = closeDialog(player)
//    waitReturnValue()
//    terminateAction!!(this)
    val input = pause(ResumePauseButton::class)
//    if (input.component.interfaceId != dialogueBox.id) {
//        stop()
//    }
    closeDialog(player)
}

/**
 * Sends a single item dialog.
 *
 * @param message
 * The message to render on the dialog box.
 *
 * @param item
 * The id of the item to show on the dialog.
 *
 * @param amountOrZoom
 * The amount or zoom of the item to show on the dialog.
 *
 * @param options
 * Item dialog boxes can have multiple options be shown instead of the default
 * 'Click here to continue'.
 */
suspend fun QueueTask.itemMessageBox(
    player: Player,
    message: String,
    item: String,
    amountOrZoom: Int = 1,
    vararg options: String = arrayOf("Click here to continue"),
) {
    player.openInterface(parent = 162, child = CHATBOX_CHILD, interfaceId = 193)
    player.setInterfaceEvents(interfaceId = 193, component = 0, range = 0..1, setting = 1)
    player.setComponentItem(interfaceId = 193, component = 1, item = getRSCM(item), amountOrZoom = amountOrZoom)
    player.setComponentText(interfaceId = 193, component = 2, text = message)
    player.runClientScript(CommonClientScripts.SET_OPTIONS, *options)

//    terminateAction = closeDialog(player)
//    waitReturnValue()
//    terminateAction!!(this)
    val input = pause(ResumePauseButton::class)
//    if (input.component.interfaceId != dialogueBox.id) {
//        stop()
//    }
    closeDialog(player)
}

suspend fun QueueTask.doubleItemMessageBox(
    player: Player,
    message: String,
    item1: Int,
    item2: Int,
    amount1: Int = 1,
    amount2: Int = 1,
) {
    player.setComponentItem(interfaceId = 11, component = 1, item = item1, amountOrZoom = amount1)
    player.setComponentText(interfaceId = 11, component = 2, text = message)
    player.setComponentItem(interfaceId = 11, component = 3, item = item2, amountOrZoom = amount2)
    player.setComponentText(interfaceId = 11, component = 4, text = "Click here to continue")
    player.setInterfaceEvents(interfaceId = 11, component = 4, range = -1..-1, setting = 1)
    player.openInterface(parent = 162, child = CHATBOX_CHILD, interfaceId = 11)

//    terminateAction = closeDialog(player)
//    waitReturnValue()
//    terminateAction!!(this)
    val input = pause(ResumePauseButton::class)
//    if (input.component.interfaceId != dialogueBox.id) {
//        stop()
//    }
    closeDialog(player)
}

suspend fun QueueTask.destroyItem(
    player: Player,
    title: String = "Are you sure you want to destroy this item?",
    note: String,
    item: Int,
    amount: Int,
): Boolean {
    player.runClientScript(CommonClientScripts.CHATBOX_RESET_BACKGROUND)
    player.openInterface(parent = 162, child = CHATBOX_CHILD, interfaceId = 584)
    player.runClientScript(getClientScript("confirmdestroy_init"), item, amount, 0, title, note)
    player.setInterfaceEvents(interfaceId = 584, component = 0, range = 0..1, setting = 1)


//    terminateAction = closeDialog(player)
//    waitReturnValue()
//    terminateAction!!(this)
//
//    val msg = requestReturnValue as? ResumePauseButton
//    return msg?.sub == 1
    val input = pause(ResumePauseButton::class)
//    if (input.component.interfaceId != dialogueBox.id) {
//        stop()
//    }
    closeDialog(player)
    return input.sub == 1
}

