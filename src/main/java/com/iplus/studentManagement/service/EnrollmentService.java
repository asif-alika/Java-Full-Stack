package com.iplus.studentManagement.service;

import com.iplus.studentManagement.entity.Enrollment;
import com.iplus.studentManagement.entity.Student;
import com.iplus.studentManagement.entity.Course;
import com.iplus.studentManagement.repository.EnrollmentRepository;
import com.iplus.studentManagement.repository.StudentRepository;
import com.iplus.studentManagement.repository.CourseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    // Get all enrollments
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    // Get enrollment by ID
    public Optional<Enrollment> getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    // Create enrollment
    public Optional<Enrollment> createEnrollment(Enrollment enrollment) {
        Optional<Student> studentOpt = studentRepository.findById(enrollment.getStudent().getId());
        Optional<Course> courseOpt = courseRepository.findById(enrollment.getCourse().getId());

        if (studentOpt.isEmpty() || courseOpt.isEmpty()) {
            return Optional.empty();
        }

        enrollment.setStudent(studentOpt.get());
        enrollment.setCourse(courseOpt.get());
        return Optional.of(enrollmentRepository.save(enrollment));
    }

    // Update enrollment
    public Optional<Enrollment> updateEnrollment(Long id, Enrollment enrollmentDetails) {
        return enrollmentRepository.findById(id).map(enrollment -> {
            if (enrollmentDetails.getStudent() != null) {
                studentRepository.findById(enrollmentDetails.getStudent().getId())
                        .ifPresent(enrollment::setStudent);
            }
            if (enrollmentDetails.getCourse() != null) {
                courseRepository.findById(enrollmentDetails.getCourse().getId())
                        .ifPresent(enrollment::setCourse);
            }
            enrollment.setGrade(enrollmentDetails.getGrade());
            return enrollmentRepository.save(enrollment);
        });
    }

    // Delete enrollment
    public boolean deleteEnrollment(Long id) {
        return enrollmentRepository.findById(id).map(enrollment -> {
            enrollmentRepository.delete(enrollment);
            return true;
        }).orElse(false);
    }
}
