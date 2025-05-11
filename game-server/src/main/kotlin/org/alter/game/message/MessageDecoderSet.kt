package org.alter.game.message

import org.alter.game.message.decoder.*
import org.alter.game.message.impl.*

/**
 * Stores all the [MessageDecoder]s that are used on the
 * [org.alter.game.service.GameService].
 *
 * @author Tom <rspsmods@gmail.com>
 */
class MessageDecoderSet {

    /**
     * The [MessageDecoder]s stored in respect to their opcode.
     */
    private val decoders = arrayOfNulls<MessageDecoder<*>>(256)

    /**
     * Links [Message]s to their respective [MessageDecoder]s and [MessageHandler].
     */
    fun init(structures: MessageStructureSet) {
        put(WindowStatusMessage::class.java, WindowStatusDecoder(), structures)
        put(MapBuildCompleteMessage::class.java, MapBuildCompleteDecoder(), structures)
        put(IfButtonMessage::class.java, IfButton1Decoder(), structures)
        put(EventAppletFocusMessage::class.java, EventAppletFocusDecoder(), structures)
        put(MoveGameClickMessage::class.java, MoveGameClickDecoder(), structures)

        put(EventCameraPositionMessage::class.java, EventCameraPositionDecoder(), structures)
        put(EventMouseIdleMessage::class.java, EventMouseIdleDecoder(), structures)
        put(EventKeyboardMessage::class.java, EventKeyboardDecoder(), structures)
        put(EventMouseClickMessage::class.java, EventMouseClickDecoder(), structures)

        put(DetectModifiedClientMessage::class.java, DetectModifiedClientDecoder(), structures)
        put(MessagePublicMessage::class.java, MessagePublicDecoder(), structures)
        put(UpdateAppearanceMessage::class.java, UpdateAppearanceDecoder(), structures)
        put(ClientCheatMessage::class.java, ClientCheatDecoder(), structures)
        //put(ClanJoinChatLeaveChatMessage::class.java, ClanJoinChatLeaveChatDecoder(), ClanJoinChatLeaveHandler(), structures)

        put(MoveMinimapClickMessage::class.java, MoveMinimapClickDecoder(), structures)
        put(TeleportMessage::class.java, TeleportDecoder(), structures)
        put(ClickWorldMapMessage::class.java, ClickWorldMapDecoder(), structures)

        put(CloseModalMessage::class.java, CloseModalDecoder(), structures)


        put(IfButtonTMessage::class.java, IfButtonTDecoder(), structures)

        put(IfButtonDMessage::class.java, IfButtonDDecoder(), structures)
        put(IfModelOp1Message::class.java, IfModelOp1Decoder(), structures)

        put(ResumePauseButtonMessage::class.java, ResumePauseButtonDecoder(), structures)
        put(ResumePCountDialogMessage::class.java, ResumePCountDialogDecoder(), structures)
        put(ResumePObjDialogMessage::class.java, ResumePObjDialogDecoder(), structures)
        put(ResumePStringDialogMessage::class.java, ResumePStringDialogDecoder(), structures)
        put(ResumePNameDialogMessage::class.java, ResumePNameDialogDecoder(), structures)

        put(OpLoc1Message::class.java, OpLoc1Decoder(), structures)
        put(OpLoc2Message::class.java, OpLoc2Decoder(), structures)
        put(OpLoc3Message::class.java, OpLoc3Decoder(), structures)
        put(OpLoc4Message::class.java, OpLoc4Decoder(), structures)
        put(OpLoc5Message::class.java, OpLoc5Decoder(), structures)
        put(OpLoc6Message::class.java, OpLoc6Decoder(), structures)
        put(OpLocTMessage::class.java, OpLocTDecoder(), structures)
        
        put(OpLocUMessage::class.java, OpLocUDecoder(), structures)

        put(OpObj1Message::class.java, OpObj1Decoder(), structures)
        put(OpObj2Message::class.java, OpObj2Decoder(), structures)
        put(OpObj3Message::class.java, OpObj3Decoder(), structures)
        put(OpObj4Message::class.java, OpObj4Decoder(), structures)
        put(OpObj5Message::class.java, OpObj5Decoder(), structures)
        put(OpObj6Message::class.java, OpObj6Decoder(), structures)

        put(OpObjUMessage::class.java, OpObjUDecoder(), structures)
        put(OpObjTMessage::class.java, OpObjTDecoder(), structures)

        put(OpNpc1Message::class.java, OpNpc1Decoder(), structures)
        put(OpNpc2Message::class.java, OpNpc2Decoder(), structures)
        put(OpNpc3Message::class.java, OpNpc3Decoder(), structures)
        put(OpNpc4Message::class.java, OpNpc4Decoder(), structures)
        put(OpNpc5Message::class.java, OpNpc5Decoder(), structures)
        put(OpNpc6Message::class.java, OpNpc6Decoder(), structures)
        put(OpNpcTMessage::class.java, OpNpcTDecoder(), structures)
        put(OpNpcUMessage::class.java, OpNpcUDecoder(), structures)

        put(OpPlayer1Message::class.java, OpPlayer1Decoder(), structures)
        put(OpPlayer2Message::class.java, OpPlayer2Decoder(), structures)
        put(OpPlayer3Message::class.java, OpPlayer3Decoder(), structures)
        put(OpPlayer4Message::class.java, OpPlayer4Decoder(), structures)
        put(OpPlayer5Message::class.java, OpPlayer5Decoder(), structures)
        put(OpPlayer6Message::class.java, OpPlayer6Decoder(), structures)
        put(OpPlayer7Message::class.java, OpPlayer7Decoder(), structures)
        put(OpPlayer8Message::class.java, OpPlayer8Decoder(), structures)
        put(OpPlayerTMessage::class.java, OpPlayerTDecoder(), structures)

        //put(FriendListAddMessage::class.java, FriendListAddDecoder(), FriendListAddHandler(), structures)
        //put(FriendListDeleteMessage::class.java, FriendListDeleteDecoder(), FriendListDeleteHandler(), structures)
        //put(IgnoreListAddMessage::class.java, IgnoreListAddDecoder(), IgnoreListAddHandler(), structures)
        //put(IgnoreListDeleteMessage::class.java, IgnoreListDeleteDecoder(), IgnoreListDeleteHandler(), structures)
        //put(MessagePrivateSenderMessage::class.java, MessagePrivateSenderDecoder(), MessagePrivateSenderHandler(), structures)

    }

    private fun <T : Message> put(messageType: Class<T>, decoderType: MessageDecoder<T>, structures: MessageStructureSet) {
        val structure = structures.get(messageType) ?: throw RuntimeException("Message structure has not been set in packets file. [message=$messageType]")
        structure.opcodes.forEach { opcode ->
            decoders[opcode] = decoderType
        }
    }

    fun get(opcode: Int): MessageDecoder<*>? {
        return decoders[opcode]
    }
}