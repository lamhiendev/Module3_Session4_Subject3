package com.github.hienlamdev.subject1.repository;

import com.github.hienlamdev.subject1.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors = new ArrayList<>();


    public List<Instructor> findAll() {
        return instructors;
    }

    public Instructor findById(Long id) {
        for (Instructor instructor : instructors) {
            if (instructor.getId().equals(id)) {
                return instructor;
            }
        }
        throw new IllegalArgumentException("Instructor not found with id: " + id);
    }

    public void create(Instructor instructor) {
        instructors.add(instructor);
    }

    public void update(Long id, Instructor instructor) {
        for (Instructor inst : instructors) {
            if (inst.getId().equals(id)) {
                inst.setName(instructor.getName());
                inst.setEmail(instructor.getEmail());
                return;
            }
        }
    }

    public void deleteById(Long id) {
        instructors.removeIf(inst -> inst.getId().equals(id));
    }
}
