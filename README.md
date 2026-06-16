# 🏥 Hospital Management System

A console-based Hospital Management System built using Java. This project helps manage patients, doctors, and appointments efficiently through a menu-driven interface.

## 📌 Features

### 👤 Patient Management
- Add new patients
- View patient by ID
- View all patients
- Search patient by name
- Search patient by blood group
- Update patient information
- Delete patient records

### 👨‍⚕️ Doctor Management
- Add new doctors
- View doctor by ID
- View all doctors
- Search doctor by name
- Search doctors by specialization
- View available doctors
- Update doctor information
- Delete doctor records

### 📅 Appointment Management
- Schedule appointments
- View appointment by ID
- View all appointments
- View appointments by patient
- View appointments by doctor
- View appointments by date
- View appointments by status
- Update appointment status
- Add doctor notes/diagnosis
- Cancel appointments

### 📊 Dashboard
- Total number of patients
- Total number of doctors
- Available doctors
- Total appointments
- Scheduled appointments
- Completed appointments
- Cancelled appointments
- Today's appointments summary

---

## 🛠️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Collections Framework
- LocalDate & LocalTime API
- Layered Architecture
    - Model
    - Repository
    - Service
    - Utility

---

## 📂 Project Structure

```
hospital
│
├── model
│   ├── Patient
│   ├── Doctor
│   └── Appointment
│
├── repository
│   ├── PatientRepository
│   ├── DoctorRepository
│   └── AppointmentRepository
│
├── service
│   ├── PatientService
│   ├── DoctorService
│   └── AppointmentService
│
├── util
│   ├── ConsoleUtils
│   └── DataSeeder
│
└── HospitalManagementSystem.java
```

---

## 🚀 How to Run

### 1. Clone the repository

```bash
git clone https://github.com/your-username/Hospital-Management-System.git
```

### 2. Navigate to the project directory

```bash
cd Hospital-Management-System
```

### 3. Compile the project

```bash
javac HospitalManagementSystem.java
```

### 4. Run the application

```bash
java HospitalManagementSystem
```

---

## 🧩 Concepts Used

- Encapsulation
- Abstraction
- Inheritance
- Polymorphism
- Exception Handling
- Collections
- Optional Class
- Enums
- Separation of Concerns
- Layered Design

---

## Sample Menu

```
══ MAIN MENU ══

1. Patient Management
2. Doctor Management
3. Appointment Management
4. Dashboard / Statistics
0. Exit
```

---

## Future Enhancements

- Database integration using MySQL
- JDBC implementation
- Spring Boot REST APIs
- User Authentication and Authorization
- GUI using JavaFX
- Export reports to PDF
- File-based data persistence

---

## Author

**Harshit Mishra**

Second-Year B.Tech CSE Student | Aspiring Java Developer

---

⭐ If you found this project useful, consider giving it a star!
