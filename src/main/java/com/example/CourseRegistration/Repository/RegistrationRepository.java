package com.example.CourseRegistration.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CourseRegistration.Model.CourseRegistration;

/**
 * Repository for managing CourseRegistration entities.
 */
@Repository
public interface RegistrationRepository extends JpaRepository<CourseRegistration, Integer> {
    // Inherits basic CRUD operations from JpaRepository
	List<CourseRegistration> findByFeedbackIsNotNull();
}
