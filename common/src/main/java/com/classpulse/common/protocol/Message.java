package com.classpulse.common.protocol;

/**
 * Represents a protocol message sent over the network.
 *
 * <p>Messages are intended to be serialized as newline-delimited JSON
 * (one JSON object per line, terminated by {@code '\n'}).
 *
 * @param type      the type of message
 * @param requestId a client- or server-generated ID to correlate requests and responses
 * @param payload   the JSON-encoded or plain-text payload for this message
 */
public record Message(
        MessageType type,
        String requestId,
        String payload
) {
}
