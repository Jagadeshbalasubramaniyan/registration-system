package com.example.CourseRegistration.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 * Entity representing a student's course registration information.
 */
@Entity
public class CourseRegistration {

    @Id
    private int id;
    private String courseName;
    private String mailId;
    private String name;
    private String feedback;

    // Default constructor
    public CourseRegistration() {}

    // Parameterised constructor
    public CourseRegistration(int id, String courseName, String mailId, String name) {
        this.id = id;
        this.courseName = courseName;
        this.mailId = mailId;
        this.name = name;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getMailId() {
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }
}


