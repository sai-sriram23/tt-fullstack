# Student Marks Management System

## Project Overview
This project is a full-stack web application designed to manage student academic records. It features a role-based system where:
- **Faculty** can enter marks for students and view/filter student records.
- **Students** can view their own marks, CGPA, and pass/fail status.

The application ensures security by restricting access based on user roles (Student vs. Faculty).

## Technology Stack
- **Frontend**: React.js (JavaScript, JSX), Axios, React Router validation.
- **Backend**: Spring Boot (Java), Spring Data JPA, Hibernate.
- **Database**: MySQL (configured in `application.properties`).

## Workflow

### 1. Registration
- Users access the application at `http://localhost:3000`.
- New users click **Register**.
- They provide Username, Email, Password, and select a **Role** (Student or Faculty).
- Upon success, they are redirected to the Home page.

### 2. Login
- Users click **Login** from the Home page.
- They enter their credentials.
- The system authenticates the user and checks their **Role**.
    - If **Student**, redirected to `Student Dashboard`.
    - If **Faculty**, redirected to `Faculty Dashboard`.
- Session data (`username`, `role`) is stored in `localStorage`.

### 3. Faculty Dashboard
- **Access**: Only accessible by users with 'Faculty' role.
- **Functionality**:
    - **Add Marks**: Enter Student Username, Branch, Section, Subject, and Marks.
    - **View Records**: See a list of all student marks.
    - **Filter**: Filter records by Branch, Section, Subject, Status (Pass/Fail), or Name.
    - **Logout**: Clears session and redirects to Home.

### 4. Student Dashboard
- **Access**: Only accessible by users with 'Student' role.
- **Functionality**:
    - **View Marks**: The system automatically fetches marks for the logged-in student.
    - **CGPA Calculation**: Automatically calculates CGPA based on obtained marks.
    - **Pass/Fail Status**: Shows status for each subject and an overall result.
    - **Logout**: Clears session and redirects to Home.

## Code Structure

### Backend (`firstproject`)
- **`Users.java`**: Entity class for user credentials and role.
- **`Marks.java`**: Entity class for storing academic marks.
- **`UserController.java`**: REST Controller handling:
    - Auth: `/register`, `/login`
    - Marks: `/addMarks`, `/viewMarks`, `/allMarks`
- **`MarksRepository.java`**: Interface for database operations on Marks.

### Frontend (`something`)
- **`DashBoard.jsx`**: Landing page with Login/Register options.
- **`Register.jsx`**: Registration form with Role selection.
- **`Login.jsx`**: Login form with Role-based redirection.
- **`FacultyDashboard.jsx`**: Interface for Faculty to manage marks.
- **`StudentDashboard.jsx`**: Interface for Students to view results.
- **`App.js`**: React Router configuration.

## Setup Instructions
1. **Backend**:
    - Open `firstproject` in your IDE.
    - Run `FirstprojectApplication.java`.
    - Ensure MySQL database is running and configured.
2. **Frontend**:
    - Open `something` in VS Code.
    - Run `npm start`.
3. **Access**: Open browser to `http://localhost:3000`.
