package com.example.CourseRegistration.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.CourseRegistration.Model.CourseData;

/**
 * Repository for managing CourseData entities.
 */
@Repository
public interface CourseRepository extends JpaRepository<CourseData, Integer> {
    // No custom methods yet — inherits basic CRUD from JpaRepository
}
