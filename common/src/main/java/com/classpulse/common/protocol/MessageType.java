package com.classpulse.common.protocol;

/**
 * Defines all message types exchanged between the ClassPulse client and server.
 */
public enum MessageType {
    LOGIN,
    CREATE_CLASSROOM,
    JOIN_CLASSROOM,
    JOIN_SUCCESS,
    CREATE_POLL,
    NEW_POLL,
    SUBMIT_ANSWER,
    POLL_RESULTS,
    ANNOUNCEMENT,
    LEAVE_CLASSROOM,
    ERROR
}
