package com.github.hienlamdev.subject1.service;

import com.github.hienlamdev.subject1.model.StudentEnrollment;
import com.github.hienlamdev.subject1.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    @Autowired
    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<StudentEnrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public StudentEnrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id);
    }

    public StudentEnrollment createEnrollment(StudentEnrollment studentEnrollment) {
        enrollmentRepository.create(studentEnrollment);
        return studentEnrollment;
    }

    public StudentEnrollment updateEnrollment(Long id, StudentEnrollment studentEnrollment) {
        enrollmentRepository.update(id, studentEnrollment);
        return enrollmentRepository.findById(id);
    }

    public StudentEnrollment deleteEnrollmentById(Long id) {
        StudentEnrollment deleted = enrollmentRepository.findById(id);
        if (deleted != null) {
            enrollmentRepository.deleteById(id);
        }
        return deleted;
    }
}
