package com.classpulse.common.model;

/**
 * Represents a virtual classroom created by a lecturer.
 *
 * @param classroomCode unique code students use to join the classroom
 * @param title         name or topic of the classroom
 * @param lecturerId    ID of the lecturer who created the classroom
 */
public record Classroom(
        String classroomCode,
        String title,
        String lecturerId
) {
}
