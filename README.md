# Worker Management System (WMS)

![Java](https://shields.io)
![Spring Boot](https://shields.io)
![Spring Security](https://shields.io)
![MySQL](https://shields.io)
![Thymeleaf](https://shields.io)

A full-stack **Workforce & Payroll Management System** engineered with **Java, Spring Boot, Spring Security, Spring Data JPA (Hibernate), MySQL, and Thymeleaf**. Built to digitize job role definitions, worker onboarding, daily shift attendance tracking, and automated monthly wage calculations.

---

## Core Modules & Features

- **Authentication & Admin Security (`Spring Security`)**
  - Custom login portal with **BCrypt** password hashing and **CSRF** protection across all state-changing forms.
  - Admin Profile & Security page (`/profile`) supporting live account inspection and self-service password updates.
- **Real-Time Workforce Dashboard (`/dashboard`)**
  - Live KPI cards tracking total/active headcount, active job designations, daily attendance percentage, and pending leave/unassigned alerts.
  - Dynamic designation breakdown table and recent worker registrations feed.
- **Designations & Roles Management (`/designations`)**
  - Full CRUD operations for job roles, shift durations, and daily wage rates (`₹`) with **Jakarta Bean Validation (`@Valid`)** and duplicate code checks.
- **Workers Directory (`/workers`)**
  - Complete worker lifecycle management linked via `@ManyToOne` relational mapping to job designations, shifts, and assigned work sites.
- **Daily Operations & Attendance (`/operations`)**
  - Date-filtered attendance sheet supporting `Present`, `Half-Day`, `On Leave`, and `Absent` statuses with automatic check-in timestamps.
- **Automated Payroll & Reports (`/payroll-reports`)**
  - Calculates cumulative monthly net payable wages (`Full Days × Daily Rate + 0.5 × Half-Days × Daily Rate`) for any selected month with print-ready reports.

---

## System Architecture

```text
com.roy.workermanagement
├── config        # Spring Security configuration & password encoder
├── controller    # Spring MVC controllers (@GetMapping / @PostMapping)
├── dto           # Data Transfer Objects with Jakarta Validation (@NotBlank, @Pattern)
├── exception     # Global exception handling
├── model         # JPA Entities (Users, Designation, Worker, Attendance)
├── repository    # Spring Data JPA repositories
└── service       # Business logic interfaces & implementations
```

---

## Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java, Spring Boot, Spring MVC, Spring Security, Spring Data JPA (Hibernate) |
| **Frontend** | Thymeleaf, HTML5, CSS3, Bootstrap 5, Bootstrap Icons |
| **Database** | MySQL |
| **Build & VCS** | Maven, Git, GitHub |

---

## Local Setup & Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd -worker-management-system
   ```

2. **Configure MySQL Password via Environment Variable:**
   ```bash
   # Windows Command Prompt
   set DB_PASSWORD=your_mysql_password
   ```

3. **Run the application:**
   ```bash
   mvnw.cmd spring-boot:run
   ```

4. **Open in Browser:**
   Navigate to `http://localhost:8080/login`

---

## Developer

**Tina Roy**  
B.Tech in Electronics & Communication Engineering (2026) | Asansol Engineering College  
- **GitHub:** [://github.com](https://://github.com)  
- **LinkedIn:** [://linkedin.com](https://www.://linkedin.com)
