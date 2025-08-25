package com.example.CourseRegistration.Controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.CourseRegistration.Model.CourseData;
import com.example.CourseRegistration.Model.CourseRegistration;
import com.example.CourseRegistration.Model.UserModel;
import com.example.CourseRegistration.Service.CourseService;
@RestController
@CrossOrigin(origins = "*")
public class Controller {

    @Autowired
    private CourseService service;

    /**
     * Get list of available courses.
     */
    @GetMapping("/courses")
    public List<CourseData> getAvailableCourses() {
        return service.getAvailableCourses();
    }

    /**
     * Get list of enrolled students with their courses.
     */
    @GetMapping("/courses/enrolled")
    public List<CourseRegistration> getEnrolledCourses() {
        return service.getEnrolledCourses();
    }

    /**
     * Register a new student for a course.
     */
    @PostMapping("/student/register")
    public String registerStudent(
            @RequestParam("id") int id,
            @RequestParam("name") String name,
            @RequestParam("mailId") String mailId,
            @RequestParam("courseName") String courseName) {
        
        service.registerStudent(id, name, mailId, courseName);
        return "Your enrollment is done for " + courseName;
    }

    /**
     * Login user with username and password.
     */
    @PostMapping("/login")
    public String login(@RequestBody UserModel user) {
        return service.login(user.getUserName(), user.getPassWord());
    }
    
    @PostMapping("/signup")
    public String signup(@RequestBody UserModel user) {
        return service.signup(user);
    }

    /**
     * Update student course details.
     */
    @PutMapping("/student/update")
    public String updateStudent(@RequestBody CourseRegistration student) {
        return service.updateStudent(student);
    }

    /**
     * Delete student course enrollment.
     */
    @DeleteMapping("/student/delete")
    public String deleteStudent(@RequestParam int id) {
        return service.deleteStudent(id);
    }
    @GetMapping("/feedbacks")
    public List<CourseRegistration> getFeedbacks() {
        return service.getFeedbacks();  // call service method
    }
}
