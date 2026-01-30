package com.example.firstproject;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

// Repository interface for Marks entity
// Extends JpaRepository to provide standard CRUD operations (Save, Find, Delete)
public interface MarksRepository extends JpaRepository<Marks, Integer> {

    // Custom finder method to retrieve all marks for a specific student by username
    List<Marks> findByUsername(String username);
}
