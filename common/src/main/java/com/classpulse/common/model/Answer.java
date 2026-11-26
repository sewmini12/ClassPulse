package com.classpulse.common.model;

/**
 * Represents a student's answer submission to a poll.
 *
 * @param pollId         ID of the poll being answered
 * @param studentId      ID of the student submitting the answer
 * @param selectedOption index or label of the chosen option
 */
public record Answer(
        String pollId,
        String studentId,
        String selectedOption
) {
}
