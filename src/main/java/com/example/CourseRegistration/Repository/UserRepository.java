package com.example.CourseRegistration.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CourseRegistration.Model.UserModel;

/**
 * Repository for managing user login operations.
 */
@Repository
public interface UserRepository extends JpaRepository<UserModel, String> {

    /**
     * Find a user by username and password for login validation.
     */
    UserModel findByUserNameAndPassWord(String userName, String passWord);
}
