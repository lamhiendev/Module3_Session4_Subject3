package com.github.hienlamdev.subject1.repository;

import com.github.hienlamdev.subject1.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
