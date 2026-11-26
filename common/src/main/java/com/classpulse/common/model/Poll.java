package com.classpulse.common.model;

import java.util.List;

/**
 * Represents a multiple-choice poll created by a lecturer.
 *
 * @param pollId        unique identifier for the poll
 * @param classroomCode code of the classroom this poll belongs to
 * @param question      the poll question text
 * @param options       list of answer choices
 */
public record Poll(
        String pollId,
        String classroomCode,
        String question,
        List<String> options
) {
}
