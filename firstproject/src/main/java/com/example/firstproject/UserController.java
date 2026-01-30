package com.example.firstproject;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// @Controller
@RestController
@CrossOrigin(origins = "http://localhost:3000") // Allows requests from React frontend
public class UserController {
   @Autowired
   UserRepository ur; // Repository for User management

   @PostMapping("/register")
   // String m(String uname,String email,String psw,Model x)
   String m(@RequestBody Users nu) throws InterruptedException {
      try {
         String nuname = nu.getUsername();
         Users eu = this.ur.findByUsername(nuname);
         if (eu == null) {
            this.ur.save(nu); // Saves new user to database
            return "registration done";
         }
         return "invalid username";
      } catch (Exception e) {
         e.printStackTrace();
         return "error: " + e.getMessage();
      }
   }

   @GetMapping("/log")
   String m3() {
      return "login";
   }

   // Modified Login Endpoint
   // Returns the full Users object (JSON) instead of a String message
   // This allows the frontend to access the user's Role (Student/Faculty)
   @PostMapping("/login")
   Users m4(@RequestBody Users u) throws InterruptedException {
      String uname = u.getUsername();
      Users eu = this.ur.findByUsername(uname);
      if (eu != null && eu.getPassword().equals(u.getPassword())) {
         return eu; // Login Success: Return User details
      }
      return null; // Login Failed
   }

   @PostMapping("/update")
   String m5(@RequestBody UpdatePasswordRequest u) {
      String uname = u.getUsername();
      Users eu = this.ur.findByUsername(uname);
      if (eu != null && eu.getPassword().equals(u.getOldPassword())) {
         eu.setPassword(u.getNewPassword());
         this.ur.save(eu);
         return "updated successfully";
      }
      return "invalid credentials";
   }

   @PostMapping("/delete")
   String m6(@RequestBody Users u) {
      String uname = u.getUsername();
      Users eu = this.ur.findByUsername(uname);
      if (eu != null && eu.getUsername().equals(u.getUsername())) {
         this.ur.delete(eu);
         return "deleted";
      }
      return "invalid credentials";
   }

   // @GetMapping("/vdetails")
   @GetMapping("/view")
   Users m7(@RequestParam String data) {
      Users u = this.ur.findByUsername(data);
      return u;
   }

   @GetMapping("/viewAll")
   List<Users> m8() {
      List<Users> all = this.ur.findAll();
      return all;
   }

   @GetMapping("/h")
   String m1() {
      return "home";
   }

   // --- MARKS MANAGEMENT ENDPOINTS ---

   @Autowired
   MarksRepository mr; // Inject MarksRepository

   // API to add marks (Used by Faculty)
   @PostMapping("/addMarks")
   String addMarks(@RequestBody Marks m) {
      this.mr.save(m);
      return "marks added";
   }

   // API to view marks for a specific student (Used by Student Dashboard)
   @GetMapping("/viewMarks")
   List<Marks> viewMarks(@RequestParam String username) {
      return this.mr.findByUsername(username);
   }

   // API to view all marks (Used by Faculty for Filtering)
   @GetMapping("/allMarks")
   List<Marks> allMarks() {
      return this.mr.findAll();
   }

   @GetMapping("/a")
   String m2() {
      return "admin";
   }
}
