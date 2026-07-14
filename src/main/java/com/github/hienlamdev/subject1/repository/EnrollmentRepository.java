package com.github.hienlamdev.subject1.repository;

import com.github.hienlamdev.subject1.model.StudentEnrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {
    private final List<StudentEnrollment> studentEnrollments = new ArrayList<>();


    public List<StudentEnrollment> findAll() {
        return studentEnrollments;
    }

    public StudentEnrollment findById(Long id) {
        for (StudentEnrollment studentEnrollment : studentEnrollments) {
            if (studentEnrollment.getId().equals(id)) {
                return studentEnrollment;
            }
        }
        return null;
    }

    public void create(StudentEnrollment studentEnrollment) {
        studentEnrollments.add(studentEnrollment);
    }

    public void update(Long id, StudentEnrollment studentEnrollment) {
        for (StudentEnrollment e : studentEnrollments) {
            if (e.getId().equals(id)) {
                e.setStudentName(studentEnrollment.getStudentName());
                e.setStudent(studentEnrollment.getStudent());
                e.setCourse(studentEnrollment.getCourse());
                return;
            }
        }
    }

    public void deleteById(Long id) {
        studentEnrollments.removeIf(e -> e.getId().equals(id));
    }
}
