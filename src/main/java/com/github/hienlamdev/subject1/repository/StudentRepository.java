package com.github.hienlamdev.subject1.repository;

import com.github.hienlamdev.subject1.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
