package com.example.student_db_management_system.shared;

import java.io.Serializable;

public class AssignCourseRequest implements Serializable {
    private final String teacherId;
    private final String courseId;

    public AssignCourseRequest(String teacherId, String courseId) {
        this.teacherId = teacherId;
        this.courseId = courseId;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public String getCourseId() {
        return courseId;
    }
}
