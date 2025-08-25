package com.example.CourseRegistration.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.CourseRegistration.Model.CourseData;
import com.example.CourseRegistration.Model.CourseRegistration;
import com.example.CourseRegistration.Model.UserModel;
import com.example.CourseRegistration.Repository.CourseRepository;
import com.example.CourseRegistration.Repository.RegistrationRepository;
import com.example.CourseRegistration.Repository.UserRepository;
@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepo;

    @Autowired
    private RegistrationRepository regRepo;

    @Autowired
    private UserRepository userRepo;

    /**
     * Fetch all available courses.
     */
    public List<CourseData> getAvailableCourses() {
        return courseRepo.findAll();
    }

    /**
     * Fetch all enrolled students.
     */
    public List<CourseRegistration> getEnrolledCourses() {
        return regRepo.findAll();
    }

    /**
     * Register a new student.
     */
    public void registerStudent(int id, String name, String mailId, String courseName) {
        CourseRegistration registration = new CourseRegistration(id, name, mailId, courseName);
        regRepo.save(registration);
    }

    /**
     * Authenticate user with username and password.
     */
    public String login(String userName, String passWord) {
        UserModel user = userRepo.findByUserNameAndPassWord(userName, passWord);
        return (user != null) ? "logged in" : "Incorrect details";
    }

    /**
     * Update existing student details.
     */
    public String updateStudent(CourseRegistration student) {
        if (regRepo.existsById(student.getId())) {
            regRepo.save(student);
            return "Student updated successfully.";
        } else {
            return "Student not found.";
        }
    }

    /**
     * Delete a student by ID.
     */
    public String deleteStudent(int id) {
        if (regRepo.existsById(id)) {
            regRepo.deleteById(id);
            return "Student deleted successfully.";
        } else {
            return "Student ID not found.";
        }
    }
    public List<CourseRegistration> getFeedbacks() {
        return regRepo.findByFeedbackIsNotNull();
    }

	public String signup(UserModel user) {
		if(!userRepo.existsById(user.getUserName())) {
			userRepo.save(user);
			return "signup done";
		}
		
	return "user already exsist";}
}
