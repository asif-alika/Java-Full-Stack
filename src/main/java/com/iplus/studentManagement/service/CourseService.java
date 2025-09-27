package com.iplus.studentManagement.service;

import com.iplus.studentManagement.entity.Course;
import com.iplus.studentManagement.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Get all courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get course by ID
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    // Create course
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    // Update course
    public Optional<Course> updateCourse(Long id, Course courseDetails) {
        return courseRepository.findById(id).map(course -> {
            course.setCoursename(courseDetails.getCoursename());
            course.setDescription(courseDetails.getDescription());
            return courseRepository.save(course);
        });
    }

    // Delete course
    public boolean deleteCourse(Long id) {
        return courseRepository.findById(id).map(course -> {
            courseRepository.delete(course);
            return true;
        }).orElse(false);
    }
}
