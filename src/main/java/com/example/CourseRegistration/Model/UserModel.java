package com.example.CourseRegistration.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

/**
 * Entity representing user login credentials.
 */
@Entity
public class UserModel {

    @Id
    private String userName;
    private String passWord;

    // Default constructor
    public UserModel() {}

    // Parameterized constructor
    public UserModel(String userName, String passWord) {
        this.userName = userName;
        this.passWord = passWord;
    }

    // Getters and setters
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }
}
