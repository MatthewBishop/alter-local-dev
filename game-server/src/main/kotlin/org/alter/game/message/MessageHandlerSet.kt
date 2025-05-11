package org.alter.game.message

import org.alter.game.message.handler.*
import org.alter.game.message.impl.*

/**
 * Stores all the [MessageDecoder]s that are used on the
 * [org.alter.game.service.GameService].
 *
 * @author Tom <rspsmods@gmail.com>
 */
class MessageHandlerSet {

    /**
     * The [MessageHandler]s stored in respect to their [Message] class.
     */
    private val handlers = hashMapOf<Class<out Message>, MessageHandler<out Message>>()

    /**
     * Links [Message]s to their respective [MessageHandler].
     */
    fun init() {
        put(WindowStatusMessage::class.java, WindowStatusHandler())
        put(MapBuildCompleteMessage::class.java, MapBuildCompleteHandler())
        put(IfButtonMessage::class.java, IfButton1Handler())
        put(EventAppletFocusMessage::class.java, EventAppletFocusHandler())
        put(MoveGameClickMessage::class.java, ClickMapHandler())

        put(EventCameraPositionMessage::class.java, EventCameraPositionHandler())
        put(EventMouseIdleMessage::class.java, EventMouseIdleHandler())
        put(EventKeyboardMessage::class.java, EventKeyboardHandler())
        put(EventMouseClickMessage::class.java, EventMouseClickHandler())

        put(DetectModifiedClientMessage::class.java, DetectModifiedClientHandler())
        put(MessagePublicMessage::class.java, MessagePublicHandler())
        put(UpdateAppearanceMessage::class.java, UpdateAppearanceHandler())
        put(ClientCheatMessage::class.java, ClientCheatHandler())
        //put(ClanJoinChatLeaveChatMessage::class.java, ClanJoinChatLeaveChatDecoder(), ClanJoinChatLeaveHandler(), structures)

        put(MoveMinimapClickMessage::class.java, ClickMinimapHandler())
        put(TeleportMessage::class.java, TeleportHandler())
        put(ClickWorldMapMessage::class.java, ClickWorldMapHandler())

        put(CloseModalMessage::class.java, CloseMainComponentHandler())


        put(IfButtonTMessage::class.java, IfButtonTHandler())

        put(IfButtonDMessage::class.java, IfButtonDHandler())
        put(IfModelOp1Message::class.java, IfModelOp1Handler())

        put(ResumePauseButtonMessage::class.java, ResumePauseButtonHandler())
        put(ResumePCountDialogMessage::class.java, ResumePCountDialogHandler())
        put(ResumePObjDialogMessage::class.java, ResumePObjDialogHandler())
        put(ResumePStringDialogMessage::class.java, ResumePStringDialogHandler())
        put(ResumePNameDialogMessage::class.java, ResumePNameDialogHandler())

        put(OpLoc1Message::class.java, OpLoc1Handler())
        put(OpLoc2Message::class.java, OpLoc2Handler())
        put(OpLoc3Message::class.java, OpLoc3Handler())
        put(OpLoc4Message::class.java, OpLoc4Handler())
        put(OpLoc5Message::class.java, OpLoc5Handler())
        put(OpLoc6Message::class.java, OpLoc6Handler())
        put(OpLocTMessage::class.java, OpLocTHandler())
        
        put(OpLocUMessage::class.java, OpLocUHandler())

        put(OpObj1Message::class.java, OpObj1Handler())
        put(OpObj2Message::class.java, OpObj2Handler())
        put(OpObj3Message::class.java, OpObj3Handler())
        put(OpObj4Message::class.java, OpObj4Handler())
        put(OpObj5Message::class.java, OpObj5Handler())
        put(OpObj6Message::class.java, OpObj6Handler())

        put(OpObjUMessage::class.java, OpObjUHandler())
        put(OpObjTMessage::class.java, OpObjTHandler())

        put(OpNpc1Message::class.java, OpNpc1Handler())
        put(OpNpc2Message::class.java, OpNpc2Handler())
        put(OpNpc3Message::class.java, OpNpc3Handler())
        put(OpNpc4Message::class.java, OpNpc4Handler())
        put(OpNpc5Message::class.java, OpNpc5Handler())
        put(OpNpc6Message::class.java, OpNpc6Handler())
        put(OpNpcTMessage::class.java, OpNpcTHandler())
        put(OpNpcUMessage::class.java, OpNpcUHandler())

        put(OpPlayer1Message::class.java, OpPlayer1Handler())
        put(OpPlayer2Message::class.java, OpPlayer2Handler())
        put(OpPlayer3Message::class.java, OpPlayer3Handler())
        put(OpPlayer4Message::class.java, OpPlayer4Handler())
        put(OpPlayer5Message::class.java, OpPlayer5Handler())
        put(OpPlayer6Message::class.java, OpPlayer6Handler())
        put(OpPlayer7Message::class.java, OpPlayer7Handler())
        put(OpPlayer8Message::class.java, OpPlayer8Handler())
        put(OpPlayerTMessage::class.java, OpPlayerTHandler())

        //put(FriendListAddMessage::class.java, FriendListAddDecoder(), FriendListAddHandler(), structures)
        //put(FriendListDeleteMessage::class.java, FriendListDeleteDecoder(), FriendListDeleteHandler(), structures)
        //put(IgnoreListAddMessage::class.java, IgnoreListAddDecoder(), IgnoreListAddHandler(), structures)
        //put(IgnoreListDeleteMessage::class.java, IgnoreListDeleteDecoder(), IgnoreListDeleteHandler(), structures)
        //put(MessagePrivateSenderMessage::class.java, MessagePrivateSenderDecoder(), MessagePrivateSenderHandler(), structures)

    }

    private fun <T : Message> put(messageType: Class<T>, handlerType: MessageHandler<T>) {
        handlers[messageType] = handlerType
    }

    @Suppress("UNCHECKED_CAST")
    fun <T : Message> getHandler(type: Class<out T>): MessageHandler<Message>? {
        return handlers[type] as? MessageHandler<Message>
    }
}