package com.github.hienlamdev.subject1.repository;

import com.github.hienlamdev.subject1.model.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment,Long> {
}
