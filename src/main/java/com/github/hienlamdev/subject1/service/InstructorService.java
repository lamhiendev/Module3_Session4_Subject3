package com.github.hienlamdev.subject1.service;

import com.github.hienlamdev.subject1.dto.response.InstructorCreateRequest;
import com.github.hienlamdev.subject1.model.Instructor;
import com.github.hienlamdev.subject1.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Scanner;

@Service
public class InstructorService {
    private final InstructorRepository instructorRepository;
    @Autowired
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }
    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    public Instructor getInstructorById(Long id) {
        return instructorRepository.findById(id).orElseThrow(() -> new RuntimeException("Instructor with id not exist"));
    }

    public Instructor createInstructor(InstructorCreateRequest req) {
        Instructor newInstructor = new Instructor();
        newInstructor.setName(req.getName());
        newInstructor.setEmail(req.getEmail());
        return instructorRepository.save(newInstructor);
    }

    public Instructor updateInstructor(InstructorCreateRequest req, Long id) {
        Instructor instructor = instructorRepository.findById(id).orElseThrow(() -> new RuntimeException("Instructor with id not exist"));
        instructor.setName(req.getName());
        instructor.setEmail(req.getEmail());
        return instructorRepository.save(instructor);
    }

    public Instructor deleteInstructorById(Long id) {
        Instructor instructor = instructorRepository.findById(id).orElseThrow(() -> new RuntimeException("Instructor with id not exist"));
        instructorRepository.deleteById(id);
        return instructor;
    }
}
