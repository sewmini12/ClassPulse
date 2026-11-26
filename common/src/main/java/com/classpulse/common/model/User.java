package com.classpulse.common.model;

/**
 * Represents a user (lecturer or student) in ClassPulse.
 *
 * @param userId   unique identifier for the user
 * @param username display name of the user
 * @param role     role of the user (e.g., "LECTURER" or "STUDENT")
 */
public record User(
        String userId,
        String username,
        String role
) {
}
