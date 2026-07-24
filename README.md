# ❖ WorkSpace Enterprise Mobile App (India)

A modern, mobile-first enterprise workspace web application built for Indian tech companies. The app provides tailored, role-specific dashboards for **CEO**, **Project Manager**, **Team Lead**, and **Employees**, featuring an **AI Team Recommendation & Builder Engine**, **Daily Attendance Manager**, and **Task Management**.

---

## 🌟 Key Features

### 👑 1. CEO Executive Dashboard
- High-level enterprise KPIs: Active Projects, Total Portfolio Budget (in INR ₹ Crores), Spend Analysis, Workforce Productivity %, and Daily Attendance Rate.
- Live SQL portfolio monitor tracking project health status (**ON TRACK**, **AT RISK**, **DELAYED**).
- Department capacity & headcount metrics (Engineering, AI & Data Science, Mobile & UI/UX, Product).

### 💼 2. Project Manager Dashboard & 🤖 AI Team Builder
- Managed project progress tracking with budget vs actual spend in ₹ Lakhs.
- **Smart AI Team Recommendation Engine**:
  - Input project title, domain, budget, and required tech stack (e.g., `React Native`, `Java`, `Spring Boot`, `Python`, `PyTorch`, `Flutter`, `AWS`, `Figma`).
  - Real-time AI algorithm scores Indian candidate roster based on **skill match**, **available bandwidth %**, **past ratings**, and **location**.
  - One-Click **Auto-Assemble & Deploy Team** directly into the persistent SQL Database.

### ⚡ 3. Team Lead Dashboard
- Active team member roster, sprint completion percentage, blocker & review board.
- Instant task assignment and code review status workflow.

### 👩‍💻 4. Employee Dashboard & Attendance Manager
- **Daily Attendance Manager**:
  - Interactive **Clock In / Clock Out** button with shift stopwatch.
  - Simulated Geofence location check (*Prestige Tech Park, Bengaluru* / *BKC, Mumbai* / *Cyber Towers, Hyderabad*) & Biometric Verification status.
  - Leaves balance & shift history logged into the device's SQL Database.
- **Daily Task Center**:
  - Interactive Task Kanban (`To Do`, `In Progress`, `Under Review`, `Completed`).
  - Priority badges and time log stopwatch.

---

## 🛠️ Tech Stack & Database Architecture

- **Backend**: Java 17, Spring Boot 3.2.5 (Spring Web, Spring Data JPA, Validation)
- **Database**: **Persistent File-Based SQL Database (H2 Disk File)**
  - Database file location: `./data/workspacedb.mv.db`
  - All project creations, team assemblies, attendance clock-ins, and task updates persist permanently on disk.
  - Built-in SQL Console at `http://localhost:8080/h2-console`
- **Frontend**: Clean HTML5, Modern CSS3 (Glassmorphism, mobile frame preview container), Vanilla JavaScript (ES6+ REST Client).
- **Dataset**: Indian tech talent roster (names, designations, Indian cities, and budgets in INR ₹).

---

## 🚀 Quick Start Guide

### Prerequisites
- **Java 17** or higher
- **Maven 3.8+**

### 1. Run Application
Run the following command in the project root directory:

```bash
mvn spring-boot:run
```

Once started, open your web browser at:
👉 **`http://localhost:8080`**

### 2. Access Persistent SQL Console
To run raw SQL queries or inspect tables directly in your browser:
- Open: **`http://localhost:8080/h2-console`**
- JDBC URL: `jdbc:h2:file:./data/workspacedb`
- Username: `sa`
- Password: `password`

---

## 📦 Publishing to GitHub

To launch and publish this repository to your GitHub account:

```bash
# 1. Initialize Git repository
git init

# 2. Add all files
git add .

# 3. Create initial commit
git commit -m "feat: Initial commit of WorkSpace Enterprise Mobile App with Spring Boot, SQL, and AI Team Builder"

# 4. Link to your GitHub repository (replace with your repo URL)
git remote add origin https://github.com/YOUR_USERNAME/WorkSpace-Enterprise-App.git

# 5. Rename branch to main and push
git branch -M main
git push -u origin main
```

---

## 🏢 Sample Indian Talent Dataset Included

- **CEO**: Aarav Sharma (*Chief Executive Officer - Bengaluru*)
- **Manager**: Priya Nair (*Engineering Manager - Bengaluru*)
- **Team Leads**: Rohan Verma (*Full Stack Lead - Hyderabad*), Ananya Iyer (*Mobile Lead - Gurgaon*), Siddharth Mehta (*AI Lead - Pune*)
- **Engineers**: Kavya Patel (*React Native*), Arjun Deshmukh (*Java Backend*), Sneha Kulkarni (*Product Designer*), Amitav Roy (*ML Engineer*), Ishita Verma (*DevOps*), Rajesh Malhotra (*QA*)
