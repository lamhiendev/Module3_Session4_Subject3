package com.github.hienlamdev.subject1.controller;

import com.github.hienlamdev.subject1.dto.response.ApiResponse;
import com.github.hienlamdev.subject1.model.StudentEnrollment;
import com.github.hienlamdev.subject1.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;
    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentEnrollment>>> getAllEnrollments() {
        List<StudentEnrollment> studentEnrollments = enrollmentService.getAllEnrollments();
        ApiResponse<List<StudentEnrollment>> response = new ApiResponse<>(true, "Enrollments retrieved successfully", studentEnrollments);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentEnrollment>> getEnrollmentById(@PathVariable Long id) {
        StudentEnrollment studentEnrollment = enrollmentService.getEnrollmentById(id);
        ApiResponse<StudentEnrollment> response = new ApiResponse<>(true, "Enrollment retrieved successfully", studentEnrollment);
        return ResponseEntity.ok(response);
    }
    @PostMapping
    public ResponseEntity<ApiResponse<StudentEnrollment>> createEnrollment(@RequestBody StudentEnrollment studentEnrollment) {
        enrollmentService.createEnrollment(studentEnrollment);
        ApiResponse<StudentEnrollment> response = new ApiResponse<>(true, "Enrollment created successfully", studentEnrollment);
        return ResponseEntity.status(201).body(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentEnrollment>> updateEnrollment(@PathVariable Long id, @RequestBody StudentEnrollment studentEnrollment) {
        StudentEnrollment studentEnrollment_updated = enrollmentService.updateEnrollment(id, studentEnrollment);
        if(studentEnrollment_updated == null){
            return ResponseEntity.notFound().build();
        }
        ApiResponse<StudentEnrollment> response = new ApiResponse<>(true, "Enrollment updated successfully", studentEnrollment_updated);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEnrollment(@PathVariable Long id) {
        StudentEnrollment deleted = enrollmentService.deleteEnrollmentById(id);
        if (deleted == null) {
            return ResponseEntity.notFound().build();
        }
        ApiResponse<Void> response = new ApiResponse<>(true, "Enrollment deleted successfully", null);
        return ResponseEntity.ok(response);
    }
}
