package com.example.CourseRegistration.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 * Entity representing course details such as name, trainer, and duration.
 */
@Entity
public class CourseData {

    @Id
    private int courseId;
    private String courseName;
    private String trainerName;
    private String duration;

    // Default constructor
    public CourseData() {}

    // Parameterized constructor
    public CourseData(int courseId, String courseName, String trainerName, String duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.trainerName = trainerName;
        this.duration = duration;
    }

    // Getters and setters
    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }
}
