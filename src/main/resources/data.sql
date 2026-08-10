-- SQL Data Seeding Script with INSERT IGNORE INTO for idempotent initialization

-- Insert/Merge Expanded Corporate Talent Roster (25 Employees) with Phone Numbers, Current Projects, Availability Dates & Attendance Status
INSERT IGNORE INTO employees (id, name, email, role, department, designation, skills, bandwidth, rating, location, phone_number, current_project_id, current_project_title, available_from, attendance_status, avatar_url, created_at) VALUES
(1, 'Aarav Sharma', 'aarav.sharma@company.in', 'CEO', 'Executive', 'Chief Executive Officer', 'Enterprise Strategy, Leadership, FinTech, Scaling', 100, 4.9, 'Lucknow, UP', '+91 98765 00001', 1, 'BharatPay Neo Banking App', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Aarav', CURRENT_TIMESTAMP),
(2, 'Priya Nair', 'priya.nair@company.in', 'MANAGER', 'Engineering', 'Engineering Manager', 'Agile, System Architecture, Java, Spring Boot, AWS', 80, 4.8, 'Lucknow, UP', '+91 98765 00002', 1, 'BharatPay Neo Banking App', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Priya', CURRENT_TIMESTAMP),
(3, 'Rohan Verma', 'rohan.verma@company.in', 'TEAM_LEAD', 'Engineering', 'Full Stack Tech Lead', 'Java, Spring Boot, React, Node.js, Docker, Kubernetes', 75, 4.7, 'Lucknow, UP', '+91 98765 00003', 1, 'BharatPay Neo Banking App', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Rohan', CURRENT_TIMESTAMP),
(4, 'Ananya Iyer', 'ananya.iyer@company.in', 'TEAM_LEAD', 'Mobile & UI/UX', 'Mobile Tech Lead', 'React Native, Flutter, iOS, Android, Figma, UI/UX Design', 85, 4.9, 'Lucknow, UP', '+91 98765 00004', 3, 'LogiFleet India Real-Time Tracking', 'In 2 Weeks', 'WORK_FROM_HOME', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Ananya', CURRENT_TIMESTAMP),
(5, 'Siddharth Mehta', 'siddharth.mehta@company.in', 'TEAM_LEAD', 'AI & Data Science', 'AI Research Lead', 'Python, PyTorch, TensorFlow, NLP, Computer Vision, MLOps', 70, 4.8, 'Lucknow, UP', '+91 98765 00005', 2, 'SwasthYA AI Telehealth Platform', 'In 3 Weeks', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Siddharth', CURRENT_TIMESTAMP),
(6, 'Kavya Patel', 'kavya.patel@company.in', 'EMPLOYEE', 'Engineering', 'Senior Frontend Engineer', 'React Native, React, TypeScript, Redux, TailwindCSS', 90, 4.6, 'Lucknow, UP', '+91 98765 00006', 1, 'BharatPay Neo Banking App', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Kavya', CURRENT_TIMESTAMP),
(7, 'Arjun Deshmukh', 'arjun.deshmukh@company.in', 'EMPLOYEE', 'Engineering', 'Backend Java Developer', 'Java, Spring Boot, PostgreSQL, Microservices, Redis', 85, 4.7, 'Lucknow, UP', '+91 98765 00007', 1, 'BharatPay Neo Banking App', 'Immediate', 'WORK_FROM_HOME', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Arjun', CURRENT_TIMESTAMP),
(8, 'Sneha Kulkarni', 'sneha.kulkarni@company.in', 'EMPLOYEE', 'Mobile & UI/UX', 'Product Designer', 'Figma, User Research, Mobile UI, Design Systems, Animation', 95, 4.9, 'Lucknow, UP', '+91 98765 00008', 1, 'BharatPay Neo Banking App', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Sneha', CURRENT_TIMESTAMP),
(9, 'Amitav Roy', 'amitav.roy@company.in', 'EMPLOYEE', 'AI & Data Science', 'Machine Learning Engineer', 'Python, PyTorch, Fast API, LLMs, Vector DBs, LangChain', 60, 4.8, 'Lucknow, UP', '+91 98765 00009', 2, 'SwasthYA AI Telehealth Platform', 'In 1 Month', 'ON_LEAVE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Amitav', CURRENT_TIMESTAMP),
(10, 'Ishita Verma', 'ishita.verma@company.in', 'EMPLOYEE', 'Engineering', 'DevOps & Cloud Engineer', 'AWS, Terraform, CI/CD, Kubernetes, Monitoring, Security', 80, 4.7, 'Lucknow, UP', '+91 98765 00010', 3, 'LogiFleet India Real-Time Tracking', 'Immediate', 'WORK_FROM_HOME', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Ishita', CURRENT_TIMESTAMP),
(11, 'Rajesh Malhotra', 'rajesh.malhotra@company.in', 'EMPLOYEE', 'Engineering', 'QA Automation Engineer', 'Selenium, Cypress, JUnit, Postman API Testing, Performance', 90, 4.5, 'Lucknow, UP', '+91 98765 00011', 4, 'EduSpark Smart Classroom', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Rajesh', CURRENT_TIMESTAMP),
(12, 'Vikram Singhania', 'vikram.singhania@company.in', 'EMPLOYEE', 'Engineering', 'Principal Cloud Architect', 'AWS, Azure, Microservices, Spring Cloud, Kafka, Java', 85, 4.9, 'Lucknow, UP', '+91 98765 00012', 5, 'Zomato Express Autonomous Logistics AI', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Vikram', CURRENT_TIMESTAMP),
(13, 'Neha Kapoor', 'neha.kapoor@company.in', 'EMPLOYEE', 'Mobile & UI/UX', 'Senior iOS Developer', 'Swift, Swift UI, iOS SDK, CoreML, React Native', 75, 4.8, 'Lucknow, UP', '+91 98765 00013', 1, 'BharatPay Neo Banking App', 'In 2 Weeks', 'WORK_FROM_HOME', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Neha', CURRENT_TIMESTAMP),
(14, 'Aditya Saxena', 'aditya.saxena@company.in', 'EMPLOYEE', 'Engineering', 'Full Stack Developer', 'Java, Spring Boot, React, Node.js, GraphQL, MongoDB', 90, 4.7, 'Lucknow, UP', '+91 98765 00014', 4, 'EduSpark Smart Classroom', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Aditya', CURRENT_TIMESTAMP),
(15, 'Divya Pillai', 'divya.pillai@company.in', 'EMPLOYEE', 'AI & Data Science', 'Data Scientist & NLP Specialist', 'Python, SpaCy, BERT, PyTorch, SQL, Scikit-learn', 80, 4.8, 'Lucknow, UP', '+91 98765 00015', 2, 'SwasthYA AI Telehealth Platform', 'Immediate', 'WORK_FROM_HOME', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Divya', CURRENT_TIMESTAMP),
(16, 'Manish Choudhury', 'manish.choudhury@company.in', 'EMPLOYEE', 'Engineering', 'Site Reliability Engineer (SRE)', 'Kubernetes, Prometheus, Grafana, Terraform, Python, Go', 95, 4.6, 'Lucknow, UP', '+91 98765 00016', 3, 'LogiFleet India Real-Time Tracking', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Manish', CURRENT_TIMESTAMP),
(17, 'Pooja Agarwal', 'pooja.agarwal@company.in', 'EMPLOYEE', 'Engineering', 'Database Administrator (DBA)', 'PostgreSQL, MySQL, Oracle, DB Tuning, Redis, CockroachDB', 85, 4.7, 'Lucknow, UP', '+91 98765 00017', 1, 'BharatPay Neo Banking App', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Pooja', CURRENT_TIMESTAMP),
(18, 'Karan Joshi', 'karan.joshi@company.in', 'EMPLOYEE', 'Engineering', 'Cyber Security Lead', 'OWASP, Penetration Testing, OAuth2, Cryptography, Spring Security', 70, 4.9, 'Lucknow, UP', '+91 98765 00018', 1, 'BharatPay Neo Banking App', 'In 1 Month', 'ON_LEAVE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Karan', CURRENT_TIMESTAMP),
(19, 'Ritu Sen', 'ritu.sen@company.in', 'EMPLOYEE', 'Mobile & UI/UX', 'UI/UX Researcher', 'Figma, User Journey Mapping, Wireframing, Usability Testing', 90, 4.8, 'Lucknow, UP', '+91 98765 00019', 4, 'EduSpark Smart Classroom', 'Immediate', 'WORK_FROM_HOME', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Ritu', CURRENT_TIMESTAMP),
(20, 'Gaurav Bhatia', 'gaurav.bhatia@company.in', 'EMPLOYEE', 'Engineering', 'Embedded Systems & IoT Engineer', 'C++, ROS2, Embedded Linux, Raspberry Pi, AWS IoT', 80, 4.7, 'Lucknow, UP', '+91 98765 00020', 5, 'Zomato Express Autonomous Logistics AI', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Gaurav', CURRENT_TIMESTAMP),
(21, 'Shalini Menon', 'shalini.menon@company.in', 'EMPLOYEE', 'Engineering', 'Backend Microservices Engineer', 'Java, Spring Boot, Spring Cloud, Kafka, Docker', 85, 4.6, 'Lucknow, UP', '+91 98765 00021', 1, 'BharatPay Neo Banking App', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Shalini', CURRENT_TIMESTAMP),
(22, 'Tarun Banerjee', 'tarun.banerjee@company.in', 'EMPLOYEE', 'Engineering', 'Android Kotlin Specialist', 'Kotlin, Android Jetpack, MVVM, Coroutines, React Native', 90, 4.8, 'Lucknow, UP', '+91 98765 00022', 3, 'LogiFleet India Real-Time Tracking', 'Immediate', 'WORK_FROM_HOME', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Tarun', CURRENT_TIMESTAMP),
(23, 'Swati Rao', 'swati.rao@company.in', 'EMPLOYEE', 'AI & Data Science', 'Computer Vision Engineer', 'OpenCV, PyTorch, YOLOv8, TensorRT, Python', 75, 4.9, 'Lucknow, UP', '+91 98765 00023', 5, 'Zomato Express Autonomous Logistics AI', 'In 2 Weeks', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Swati', CURRENT_TIMESTAMP),
(24, 'Nikhil Kulkarni', 'nikhil.kulkarni@company.in', 'EMPLOYEE', 'Engineering', 'Performance QA Engineer', 'JMeter, Gatling, k6, Load Testing, Java, Spring Boot', 95, 4.7, 'Lucknow, UP', '+91 98765 00024', 2, 'SwasthYA AI Telehealth Platform', 'Immediate', 'ONSITE', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Nikhil', CURRENT_TIMESTAMP),
(25, 'Meera Deshpande', 'meera.deshpande@company.in', 'EMPLOYEE', 'Engineering', 'Frontend React Developer', 'React, Next.js, Redux Toolkit, TailwindCSS, TypeScript', 90, 4.8, 'Lucknow, UP', '+91 98765 00025', 4, 'EduSpark Smart Classroom', 'Immediate', 'WORK_FROM_HOME', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Meera', CURRENT_TIMESTAMP);

-- Insert/Merge Active & Upcoming Enterprise Projects with Client Names, Client Descriptions, Completion %, and Days Remaining
INSERT IGNORE INTO projects (id, title, description, domain, budget_in_rupees, spent_in_rupees, status, tech_stack, manager_id, manager_name, team_lead_id, team_lead_name, cover_image_url, project_level, is_upcoming, client_name, client_description, completion_percentage, days_remaining, deadline, created_at) VALUES
(1, 'BharatPay Neo Banking App', 'Next-gen enterprise UPI and merchant credit settlement mobile application.', 'FinTech', 8500000.0, 3200000.0, 'ON_TRACK', 'React Native, Java, Spring Boot, PostgreSQL, AWS', 2, 'Priya Nair', 3, 'Rohan Verma', 'https://images.unsplash.com/photo-1559526324-4b87b5e36e44?auto=format&fit=crop&w=800&q=80', 'Level 2: Active Development', false, 'NPCI - National Payments Corporation of India', 'India premier umbrella organization for operating retail payments and settlement systems across 1.4 billion citizens.', 68, 120, DATE_ADD(CURRENT_DATE(), INTERVAL 4 MONTH), CURRENT_TIMESTAMP),
(2, 'SwasthYA AI Telehealth Platform', 'AI-powered clinical triage, patient diagnostics and doctor tele-consultation mobile app.', 'HealthTech', 4500000.0, 2100000.0, 'ON_TRACK', 'Flutter, Python, PyTorch, Fast API, MongoDB', 2, 'Priya Nair', 5, 'Siddharth Mehta', 'https://images.unsplash.com/photo-1576091160399-112ba8d25d1d?auto=format&fit=crop&w=800&q=80', 'Level 3: Testing & QA', false, 'Apollo Hospitals Enterprise Health', 'Asia-Pacific largest integrated healthcare conglomerate operating 73 hospitals and 5000+ digital clinics.', 82, 45, DATE_ADD(CURRENT_DATE(), INTERVAL 2 MONTH), CURRENT_TIMESTAMP),
(3, 'LogiFleet India Real-Time Tracking', 'Pan-India supply chain vehicle tracking & automated route optimization suite.', 'Logistics', 3200000.0, 2900000.0, 'AT_RISK', 'React Native, Node.js, Redis, Google Maps API', 2, 'Priya Nair', 4, 'Ananya Iyer', 'https://images.unsplash.com/photo-1586528116311-ad8dd3c8310d?auto=format&fit=crop&w=800&q=80', 'Level 2: Active Development', false, 'Delhivery Logistics India Ltd', 'India largest fully integrated logistics and supply chain services provider operating across 18,500 pin codes.', 45, 30, DATE_ADD(CURRENT_DATE(), INTERVAL 1 MONTH), CURRENT_TIMESTAMP),
(4, 'EduSpark Smart Classroom', 'Interactive mobile learning & AI homework grader for K-12 education.', 'EdTech', 2800000.0, 1100000.0, 'ON_TRACK', 'React, Spring Boot, MySQL, WebSockets', 2, 'Priya Nair', 3, 'Rohan Verma', 'https://images.unsplash.com/photo-1509062522246-3755977927d7?auto=format&fit=crop&w=800&q=80', 'Level 1: Inception & Architecture', true, 'BYJU - Think & Learn Pvt Ltd', 'Leading ed-tech company providing personalized learning programs for school students across India and international markets.', 20, 180, DATE_ADD(CURRENT_DATE(), INTERVAL 6 MONTH), CURRENT_TIMESTAMP),
(5, 'Zomato Express Autonomous Logistics AI', 'AI drone delivery navigation & route planning platform.', 'Logistics & AI', 9500000.0, 0.0, 'ON_TRACK', 'Python, PyTorch, C++, ROS2, AWS IoT', 2, 'Priya Nair', 5, 'Siddharth Mehta', 'https://images.unsplash.com/photo-1508614589041-895b88991e3e?auto=format&fit=crop&w=800&q=80', 'Level 1: Inception & Architecture', true, 'Zomato Ltd India', 'India leading hyper-local food ordering, quick-commerce, and restaurant delivery technology platform.', 10, 240, DATE_ADD(CURRENT_DATE(), INTERVAL 8 MONTH), CURRENT_TIMESTAMP);

-- Insert/Merge Project Members
INSERT IGNORE INTO project_members (id, project_id, employee_id, role_in_project, assigned_at) VALUES
(1, 1, 3, 'Tech Lead', CURRENT_TIMESTAMP),
(2, 1, 6, 'Senior Frontend Engineer', CURRENT_TIMESTAMP),
(3, 1, 7, 'Backend Developer', CURRENT_TIMESTAMP),
(4, 1, 8, 'Product Designer', CURRENT_TIMESTAMP),
(5, 1, 13, 'Senior iOS Developer', CURRENT_TIMESTAMP),
(6, 1, 17, 'Database Administrator', CURRENT_TIMESTAMP),
(7, 1, 18, 'Cyber Security Lead', CURRENT_TIMESTAMP),
(8, 1, 21, 'Backend Microservices Engineer', CURRENT_TIMESTAMP),
(9, 2, 5, 'AI Research Lead', CURRENT_TIMESTAMP),
(10, 2, 9, 'ML Engineer', CURRENT_TIMESTAMP),
(11, 2, 15, 'NLP Specialist', CURRENT_TIMESTAMP),
(12, 2, 24, 'Performance QA Engineer', CURRENT_TIMESTAMP),
(13, 3, 4, 'Mobile Tech Lead', CURRENT_TIMESTAMP),
(14, 3, 10, 'DevOps Lead', CURRENT_TIMESTAMP),
(15, 3, 16, 'SRE Engineer', CURRENT_TIMESTAMP),
(16, 3, 22, 'Android Specialist', CURRENT_TIMESTAMP),
(17, 4, 11, 'QA Automation Engineer', CURRENT_TIMESTAMP),
(18, 4, 14, 'Full Stack Developer', CURRENT_TIMESTAMP),
(19, 4, 19, 'UI/UX Researcher', CURRENT_TIMESTAMP),
(20, 4, 25, 'Frontend React Developer', CURRENT_TIMESTAMP),
(21, 5, 12, 'Principal Cloud Architect', CURRENT_TIMESTAMP),
(22, 5, 20, 'IoT Engineer', CURRENT_TIMESTAMP),
(23, 5, 23, 'Computer Vision Engineer', CURRENT_TIMESTAMP);

-- Insert/Merge Initial Daily Tasks
INSERT IGNORE INTO tasks (id, title, description, project_id, project_title, assignee_id, assignee_name, priority, status, estimated_hours, spent_hours, due_date, created_at) VALUES
(1, 'Integrate UPI AutoPay Gateway', 'Implement NPCI compliant UPI recurring payment SDK in React Native app.', 1, 'BharatPay Neo Banking App', 6, 'Kavya Patel', 'HIGH', 'IN_PROGRESS', 8.0, 4.5, CURRENT_DATE(), CURRENT_TIMESTAMP),
(2, 'Spring Boot OAuth2 Security Layer', 'Configure Spring Security 6 with JWT token refresh and biometric auth API.', 1, 'BharatPay Neo Banking App', 7, 'Arjun Deshmukh', 'HIGH', 'COMPLETED', 6.0, 6.0, CURRENT_DATE(), CURRENT_TIMESTAMP),
(3, 'Figma Mobile UI System V2', 'Redesign transaction flow with dark mode support and micro-interactions.', 1, 'BharatPay Neo Banking App', 8, 'Sneha Kulkarni', 'MEDIUM', 'UNDER_REVIEW', 10.0, 8.0, CURRENT_DATE(), CURRENT_TIMESTAMP),
(4, 'Optimize Medical NLP Model', 'Fine-tune BioBERT for symptom extraction with lower inference latency.', 2, 'SwasthYA AI Telehealth Platform', 9, 'Amitav Roy', 'HIGH', 'IN_PROGRESS', 12.0, 5.0, CURRENT_DATE(), CURRENT_TIMESTAMP),
(5, 'Deploy Kubernetes Monitoring', 'Set up Prometheus & Grafana alerts for server CPU & Memory spikes.', 3, 'LogiFleet India Real-Time Tracking', 10, 'Ishita Verma', 'MEDIUM', 'TO_DO', 5.0, 0.0, DATE_ADD(CURRENT_DATE(), INTERVAL 1 DAY), CURRENT_TIMESTAMP);

-- Insert/Merge Today Attendance Logs for 25 Employees
INSERT IGNORE INTO attendance_records (id, employee_id, employee_name, work_date, clock_in_time, clock_out_time, location, status, hours_worked) VALUES
(1, 6, 'Kavya Patel', CURRENT_DATE(), '09:15:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.5),
(2, 7, 'Arjun Deshmukh', CURRENT_DATE(), '09:00:00', NULL, 'Lucknow Tech Park, UP', 'WORK_FROM_HOME', 5.0),
(3, 8, 'Sneha Kulkarni', CURRENT_DATE(), '09:30:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.2),
(4, 9, 'Amitav Roy', CURRENT_DATE(), '00:00:00', NULL, 'On Leave', 'ON_LEAVE', 0.0),
(5, 10, 'Ishita Verma', CURRENT_DATE(), '09:45:00', NULL, 'Lucknow Tech Park, UP', 'WORK_FROM_HOME', 4.0),
(6, 12, 'Vikram Singhania', CURRENT_DATE(), '09:10:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.8),
(7, 13, 'Neha Kapoor', CURRENT_DATE(), '09:20:00', NULL, 'Lucknow Tech Park, UP', 'WORK_FROM_HOME', 4.3),
(8, 14, 'Aditya Saxena', CURRENT_DATE(), '08:50:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 5.1),
(9, 15, 'Divya Pillai', CURRENT_DATE(), '09:05:00', NULL, 'Lucknow Tech Park, UP', 'WORK_FROM_HOME', 4.6),
(10, 16, 'Manish Choudhury', CURRENT_DATE(), '09:00:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.7),
(11, 17, 'Pooja Agarwal', CURRENT_DATE(), '09:30:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.1),
(12, 18, 'Karan Joshi', CURRENT_DATE(), '00:00:00', NULL, 'On Leave', 'ON_LEAVE', 0.0),
(13, 19, 'Ritu Sen', CURRENT_DATE(), '09:15:00', NULL, 'Lucknow Tech Park, UP', 'WORK_FROM_HOME', 4.4),
(14, 20, 'Gaurav Bhatia', CURRENT_DATE(), '09:00:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.9),
(15, 21, 'Shalini Menon', CURRENT_DATE(), '09:10:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.5),
(16, 22, 'Tarun Banerjee', CURRENT_DATE(), '09:25:00', NULL, 'Lucknow Tech Park, UP', 'WORK_FROM_HOME', 4.2),
(17, 23, 'Swati Rao', CURRENT_DATE(), '09:00:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.8),
(18, 24, 'Nikhil Kulkarni', CURRENT_DATE(), '09:15:00', NULL, 'Lucknow Tech Park, UP', 'ONSITE', 4.5),
(19, 25, 'Meera Deshpande', CURRENT_DATE(), '09:30:00', NULL, 'Lucknow Tech Park, UP', 'WORK_FROM_HOME', 4.1);

-- Insert/Merge Initial Sample Join Requests
INSERT IGNORE INTO project_join_requests (id, project_id, project_title, employee_id, employee_name, employee_designation, message, status, requested_at) VALUES
(1, 2, 'SwasthYA AI Telehealth Platform', 6, 'Kavya Patel', 'Senior Frontend Engineer', 'I would love to contribute my React & UI expertise to the mobile telehealth frontend module.', 'PENDING', CURRENT_TIMESTAMP),
(2, 3, 'LogiFleet India Real-Time Tracking', 7, 'Arjun Deshmukh', 'Backend Java Developer', 'Interested in building high-throughput Redis caching for real-time location tracking.', 'PENDING', CURRENT_TIMESTAMP),
(3, 5, 'Zomato Express Autonomous Logistics AI', 14, 'Aditya Saxena', 'Full Stack Developer', 'Eager to build real-time tele-operation dashboard for autonomous drone fleet.', 'PENDING', CURRENT_TIMESTAMP);

-- Insert/Merge Sample Email Messages
INSERT IGNORE INTO email_messages (id, sender_id, sender_name, sender_email, receiver_id, receiver_name, receiver_email, subject, body, is_read, sent_at) VALUES
(1, 1, 'Aarav Sharma (CEO)', 'aarav.sharma@company.in', 2, 'Priya Nair (Manager)', 'priya.nair@company.in', 'Q3 Project Portfolio Review & AI Allocations', 'Hi Priya, Please review the Q3 budget allocations for BharatPay Neo Banking and SwasthYA Telehealth. Use the AI Team Recommender for the upcoming Autonomous Logistics project.', false, CURRENT_TIMESTAMP),
(2, 2, 'Priya Nair (Manager)', 'priya.nair@company.in', 6, 'Kavya Patel (Employee)', 'kavya.patel@company.in', 'Great progress on UPI AutoPay Gateway', 'Hi Kavya, Outstanding work on the React Native AutoPay SDK integration. The CEO was very impressed with the sprint demo.', true, CURRENT_TIMESTAMP);

-- Insert/Merge Sample Notifications
INSERT IGNORE INTO notifications (id, employee_id, title, message, type, is_read, created_at) VALUES
(1, 6, 'Project Assignment Updated', 'You have been assigned to BharatPay Neo Banking App sprint 4.', 'PROJECT_ASSIGN', false, CURRENT_TIMESTAMP),
(2, 6, 'Video Standup Invitation', 'Engineering Manager Priya Nair invited you to the Daily Sync.', 'VIDEO_INVITE', false, CURRENT_TIMESTAMP);
