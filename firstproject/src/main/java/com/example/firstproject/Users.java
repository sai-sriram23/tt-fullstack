package com.example.firstproject;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

// Entity class representing a User in the system
@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id; // Primary Key

    @Column
    String username;

    @Column
    String email;

    @Column
    String password;

    // Added 'role' field to distinguish between Student and Faculty
    // This allows role-based access control (RBAC) in the frontend
    @Column
    String role; // "Student" or "Faculty"

    // Getter for role
    public String getRole() {
        return role;
    }

    // Setter for role
    public void setRole(String role) {
        this.role = role;
    }

    public String getEmail() {
        return this.email;
    }

    public void setUsername(String n) {
        this.username = n;
    }

    public void setEmail(String e) {
        this.email = e;
    }

    public void setPassword(String p) {
        this.password = p;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }
}
