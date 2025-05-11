package org.alter.game.message

import org.alter.game.message.encoder.*
import org.alter.game.message.impl.*
import org.alter.game.service.GameService
import java.nio.file.Path

fun GameService.register(packets: Path) {
    messageStructures.load(packets.toFile())
    messageEncoders.init()
    messageEncoders.put(RebuildLoginEncoder(), RebuildLoginMessage::class.java)
    messageEncoders.put(RebuildNormalEncoder(), RebuildNormalMessage::class.java)
    messageEncoders.put(RebuildRegionEncoder(), RebuildRegionMessage::class.java)
    messageEncoders.put(UpdateInvFullEncoder(), UpdateInvFullMessage::class.java)
    messageEncoders.put(UpdateInvPartialEncoder(), UpdateInvPartialMessage::class.java)
    messageDecoders.init(messageStructures)
    messageHandlers.init()
}