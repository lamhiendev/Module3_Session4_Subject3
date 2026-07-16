package com.github.hienlamdev.subject1.repository;

import com.github.hienlamdev.subject1.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}
