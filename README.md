# ❖ taskForge Enterprise AI Platform

The **taskForge Enterprise AI Platform** is a full-stack corporate resource, project allocation, and daily attendance platform built with **Java 17, Spring Boot 3.2.5**, persistent **SQL H2 Database with JPA**, and a modern **Dark Glassmorphism HTML5/CSS3/JavaScript (React)** frontend.

---

## 🌟 Key Platform Features

### 🔒 1. Mandatory Role Authentication Gateway
- Secure persona-based login switcher (`CEO`, `Manager`, `Team Lead`, `Employee`).
- Ensures role isolation across all control centers and executive dashboards.

### 👑 2. Executive CEO Control Center & Click-to-Inspect Modals
- **🚀 Running Projects Block**: Click to inspect active projects, stages (*Level 2: Active Development*), completion %, remaining timelines, client names (*NPCI*, *Apollo Hospitals*, *Delhivery*), and budgets.
- **📅 Upcoming Projects Block**: Click to inspect pipeline launches (*EduSpark*, *Zomato Autonomous AI Drone Fleet*), target launch dates, and required tech stacks.
- **💰 Portfolio Budget Block**: Click for **Budget Distribution & Financial Utilisation Analysis** with visual spend progress bars for each project and domain.
- **🟢 Onsite Office Attendance Block**: Click to inspect all **15 Onsite Employees** with Name, Designation, Email, Phone Number (`+91 98765 000xx`), Office Location, Avatar, and direct **✉️ Email** & **📞 Call** buttons.
- **🔵 Work From Home (WFH) Block**: Click to inspect all **8 WFH Employees** with Remote Location, Name, Designation, Email, Phone, and direct Contact buttons.
- **🟠 On Leave Block**: Click to inspect all **2 On Leave Employees** with Leave Type, Return Timeline, Name, Designation, Email, Phone, and Contact details.
- **Total Roster Block**: Click to inspect the complete **25-Employee Corporate Directory**.

### 💼 3. Engineering Manager Operations & 🤖 AI Team Recommender
- Managed projects breakdown with stage level tracking.
- **Pending Join Request Applications Queue**: One-click **Approve ✓** and **Reject** controls.
- **Smart AI Team Builder**:
  - Input project title, required tech stack chips (e.g. *Java, Spring Boot, React, Python, PyTorch*), and team size.
  - Computes candidate match scores, skills affinity %, performance rating, **Current Assigned Project**, **Expected Availability Date**, and availability status.
  - One-Click **Auto-Assemble & Deploy Team** directly into the SQL Database.

### ⚡ 4. Team Lead Execution Dashboard
- Assigned project details, sprint progress velocity metrics, and team member attendance status.

### 👩‍💻 5. Employee Hub & Attendance Logger
- Complete personal profile card with skill tags and performance ratings (4.6/5.0).
- **Interactive Attendance Logger**: Toggle daily work mode between **🟢 Onsite Office**, **🔵 WFH**, and **🟠 On Leave**.
- **Request to Join Project**: Application launcher for joining enterprise AI projects.

### 📹 6. Built-in Enterprise Video Room & Email System
- HD 4-participant video conferencing call UI with Mute Mic (🎤), Camera Toggle (📷), and Screen Sharing (💻).
- Internal email communications drawer with Inbox, Sent Box, and Compose Email tabs.
- Floating **✨ AI Copilot Assistant** for real-time workforce Q&A.

---

## 🛠️ Tech Stack & Architecture

- **Backend**: Java 17, Spring Boot 3.2.5 (Spring Web, Spring Data JPA, H2 Database)
- **Database**: Persistent SQL Database (`./data/taskforgedb.mv.db`) with Hibernate ORM and idempotent SQL seeding (`data.sql`).
  - H2 Console available at: `http://localhost:8080/h2-console`
- **Frontend**: HTML5, Vanilla CSS3 (Custom Glassmorphism Design System), JavaScript ES6+ Async Fetch API.

---

## 🚀 Deployment & Execution Guide

### Option 1: Local Run with Maven
```bash
# Clone repository
git clone https://github.com/company/taskforge-enterprise-app.git
cd taskforge-enterprise-app

# Run application using Spring Boot Maven Plugin
mvn spring-boot:run
```
Access application in browser at: **`http://localhost:8080`**

---

### Option 2: Build Executable Production JAR
```bash
# Build production executable JAR (skipping unit tests)
mvn clean package -DskipTests

# Run the generated JAR
java -jar target/taskforge-1.0.0-SNAPSHOT.jar
```

---

### Option 3: Docker Deployment

#### 1. Build Docker Image
```bash
docker build -t taskforge-enterprise-platform:latest .
```

#### 2. Run Container
```bash
docker run -d \
  --name taskforge_app \
  -p 8080:8080 \
  -v $(pwd)/data:/app/data \
  taskforge-enterprise-platform:latest
```

---

### Option 4: Docker Compose Orchestration (Recommended for Production)
```bash
# Start container with automatic volume persistence & healthchecks
docker-compose up -d --build

# View container logs
docker-compose logs -f

# Stop service
docker-compose down
```

---

### Option 5: Cloud Deployment (AWS / GCP Cloud Run / Render / Railway)

1. **Google Cloud Run**:
   ```bash
   gcloud builds submit --tag gcr.io/YOUR_PROJECT_ID/taskforge-app
   gcloud run deploy taskforge-app --image gcr.io/YOUR_PROJECT_ID/taskforge-app --platform managed --port 8080
   ```
2. **AWS Elastic Beanstalk / App Runner**:
   - Push the built Docker container image or upload `target/taskforge-1.0.0-SNAPSHOT.jar` to AWS Beanstalk (Java 17 platform).
3. **Render Deployment (Recommended)**:

   #### Method A: Render Blueprint (Automatic 1-Click Setup)
   1. Push this repository to **GitHub** or **GitLab**.
   2. Log in to [Render Dashboard](https://dashboard.render.com/).
   3. Click **New +** -> **Blueprint**.
   4. Connect your repository. Render will automatically detect `render.yaml` and configure the Web Service with Docker runtime, health checks, and environment variables.
   5. Click **Apply**. Render will build the Docker container and deploy your live Spring Boot backend.

   #### Method B: Manual Web Service Setup
   1. On Render Dashboard, click **New +** -> **Web Service**.
   2. Select **Build and deploy from a Git repository** and connect your repository.
   3. Set Environment to **Docker**.
   4. Set Dockerfile Path to `./Dockerfile`.
   5. Add Environment Variables under **Advanced**:
      - `SPRING_PROFILES_ACTIVE` = `prod`
      - `PORT` = `8080`
      - `SPRING_JPA_HIBERNATE_DDL_AUTO` = `update`
   6. Set Health Check Path to `/api/dashboard/ceo-stats`.
   7. Click **Create Web Service**.

---

## 📡 REST API Endpoint Reference

| Endpoint | Method | Description |
| :--- | :--- | :--- |
| `GET /api/dashboard/ceo-stats` | GET | CEO stats summary & 25-employee attendance counts |
| `GET /api/dashboard/manager-stats/{id}` | GET | Manager teams handled and pending request counts |
| `GET /api/employees/status/{status}` | GET | Filter employees by status (`ONSITE`, `WORK_FROM_HOME`, `ON_LEAVE`) |
| `GET /api/projects` | GET | List all active and upcoming projects with client metadata |
| `POST /api/projects` | POST | Create and launch a new enterprise project |
| `POST /api/ai/recommend-team` | POST | Compute AI candidate allocations with current projects & availability dates |
| `POST /api/join-requests` | POST | Submit employee project join request |
| `PUT /api/join-requests/{id}/status` | PUT | Approve or reject join request |
| `POST /api/attendance/update-status` | POST | Update employee attendance mode |

---

## 📄 License

Enterprise Commercial License - All Rights Reserved.
