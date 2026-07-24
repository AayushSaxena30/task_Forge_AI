-- SQL Data Seeding Script for Workspace Enterprise App
-- Insert Indian Corporate Talent Roster
INSERT INTO employees (name, email, role, department, designation, skills, bandwidth, rating, location, avatar_url, created_at) VALUES
('Aarav Sharma', 'aarav.sharma@company.in', 'CEO', 'Executive', 'Chief Executive Officer', 'Enterprise Strategy, Leadership, FinTech, Scaling', 100, 4.9, 'Bengaluru, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Aarav', CURRENT_TIMESTAMP),
('Priya Nair', 'priya.nair@company.in', 'MANAGER', 'Engineering', 'Engineering Manager', 'Agile, System Architecture, Java, Spring Boot, AWS', 80, 4.8, 'Bengaluru, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Priya', CURRENT_TIMESTAMP),
('Rohan Verma', 'rohan.verma@company.in', 'TEAM_LEAD', 'Engineering', 'Full Stack Tech Lead', 'Java, Spring Boot, React, Node.js, Docker, Kubernetes', 75, 4.7, 'Hyderabad, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Rohan', CURRENT_TIMESTAMP),
('Ananya Iyer', 'ananya.iyer@company.in', 'TEAM_LEAD', 'Mobile & UI/UX', 'Mobile Tech Lead', 'React Native, Flutter, iOS, Android, Figma, UI/UX Design', 85, 4.9, 'Gurgaon, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Ananya', CURRENT_TIMESTAMP),
('Siddharth Mehta', 'siddharth.mehta@company.in', 'TEAM_LEAD', 'AI & Data Science', 'AI Research Lead', 'Python, PyTorch, TensorFlow, NLP, Computer Vision, MLOps', 70, 4.8, 'Pune, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Siddharth', CURRENT_TIMESTAMP),
('Kavya Patel', 'kavya.patel@company.in', 'EMPLOYEE', 'Engineering', 'Senior Frontend Engineer', 'React Native, React, TypeScript, Redux, TailwindCSS', 90, 4.6, 'Bengaluru, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Kavya', CURRENT_TIMESTAMP),
('Arjun Deshmukh', 'arjun.deshmukh@company.in', 'EMPLOYEE', 'Engineering', 'Backend Java Developer', 'Java, Spring Boot, PostgreSQL, Microservices, Redis', 85, 4.7, 'Mumbai, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Arjun', CURRENT_TIMESTAMP),
('Sneha Kulkarni', 'sneha.kulkarni@company.in', 'EMPLOYEE', 'Mobile & UI/UX', 'Product Designer', 'Figma, User Research, Mobile UI, Design Systems, Animation', 95, 4.9, 'Bengaluru, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Sneha', CURRENT_TIMESTAMP),
('Amitav Roy', 'amitav.roy@company.in', 'EMPLOYEE', 'AI & Data Science', 'Machine Learning Engineer', 'Python, PyTorch, Fast API, LLMs, Vector DBs, LangChain', 60, 4.8, 'Hyderabad, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Amitav', CURRENT_TIMESTAMP),
('Ishita Verma', 'ishita.verma@company.in', 'EMPLOYEE', 'Engineering', 'DevOps & Cloud Engineer', 'AWS, Terraform, CI/CD, Kubernetes, Monitoring, Security', 80, 4.7, 'Gurgaon, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Ishita', CURRENT_TIMESTAMP),
('Rajesh Malhotra', 'rajesh.malhotra@company.in', 'EMPLOYEE', 'Engineering', 'QA Automation Engineer', 'Selenium, Cypress, JUnit, Postman API Testing, Performance', 90, 4.5, 'Pune, India', 'https://api.dicebear.com/7.x/avataaars/svg?seed=Rajesh', CURRENT_TIMESTAMP);

-- Insert Active Enterprise Projects (Budget in INR ₹)
INSERT INTO projects (title, description, domain, budget_in_rupees, spent_in_rupees, status, tech_stack, manager_id, manager_name, team_lead_id, team_lead_name, deadline, created_at) VALUES
('BharatPay Neo Banking App', 'Next-gen enterprise UPI and merchant credit settlement mobile application.', 'FinTech', 8500000.0, 3200000.0, 'ON_TRACK', 'React Native, Java, Spring Boot, PostgreSQL, AWS', 2, 'Priya Nair', 3, 'Rohan Verma', DATEADD('MONTH', 4, CURRENT_DATE), CURRENT_TIMESTAMP),
('SwasthYA AI Telehealth Platform', 'AI-powered clinical triage, patient diagnostics and doctor tele-consultation mobile app.', 'HealthTech', 4500000.0, 2100000.0, 'ON_TRACK', 'Flutter, Python, PyTorch, Fast API, MongoDB', 2, 'Priya Nair', 5, 'Siddharth Mehta', DATEADD('MONTH', 2, CURRENT_DATE), CURRENT_TIMESTAMP),
('LogiFleet India Real-Time Tracking', 'Pan-India supply chain vehicle tracking & automated route optimization suite.', 'Logistics', 3200000.0, 2900000.0, 'AT_RISK', 'React Native, Node.js, Redis, Google Maps API', 2, 'Priya Nair', 4, 'Ananya Iyer', DATEADD('MONTH', 1, CURRENT_DATE), CURRENT_TIMESTAMP),
('EduSpark Smart Classroom', 'Interactive mobile learning & AI homework grader for K-12 education.', 'EdTech', 2800000.0, 1100000.0, 'ON_TRACK', 'React, Spring Boot, MySQL, WebSockets', 2, 'Priya Nair', 3, 'Rohan Verma', DATEADD('MONTH', 5, CURRENT_DATE), CURRENT_TIMESTAMP);

-- Insert Project Members
INSERT INTO project_members (project_id, employee_id, role_in_project, assigned_at) VALUES
(1, 3, 'Tech Lead', CURRENT_TIMESTAMP),
(1, 6, 'Senior Frontend Engineer', CURRENT_TIMESTAMP),
(1, 7, 'Backend Developer', CURRENT_TIMESTAMP),
(1, 8, 'Product Designer', CURRENT_TIMESTAMP),
(2, 5, 'AI Research Lead', CURRENT_TIMESTAMP),
(2, 9, 'ML Engineer', CURRENT_TIMESTAMP),
(3, 4, 'Mobile Tech Lead', CURRENT_TIMESTAMP),
(3, 10, 'DevOps Lead', CURRENT_TIMESTAMP);

-- Insert Initial Daily Tasks
INSERT INTO tasks (title, description, project_id, project_title, assignee_id, assignee_name, priority, status, estimated_hours, spent_hours, due_date, created_at) VALUES
('Integrate UPI AutoPay Gateway', 'Implement NPCI compliant UPI recurring payment SDK in React Native app.', 1, 'BharatPay Neo Banking App', 6, 'Kavya Patel', 'HIGH', 'IN_PROGRESS', 8.0, 4.5, CURRENT_DATE, CURRENT_TIMESTAMP),
('Spring Boot OAuth2 Security Layer', 'Configure Spring Security 6 with JWT token refresh and biometric auth API.', 1, 'BharatPay Neo Banking App', 7, 'Arjun Deshmukh', 'HIGH', 'COMPLETED', 6.0, 6.0, CURRENT_DATE, CURRENT_TIMESTAMP),
('Figma Mobile UI System V2', 'Redesign transaction flow with dark mode support and micro-interactions.', 1, 'BharatPay Neo Banking App', 8, 'Sneha Kulkarni', 'MEDIUM', 'UNDER_REVIEW', 10.0, 8.0, CURRENT_DATE, CURRENT_TIMESTAMP),
('Optimize Medical NLP Model', 'Fine-tune BioBERT for symptom extraction with lower inference latency.', 2, 'SwasthYA AI Telehealth Platform', 9, 'Amitav Roy', 'HIGH', 'IN_PROGRESS', 12.0, 5.0, CURRENT_DATE, CURRENT_TIMESTAMP),
('Deploy Kubernetes Monitoring', 'Set up Prometheus & Grafana alerts for server CPU & Memory spikes.', 3, 'LogiFleet India Real-Time Tracking', 10, 'Ishita Verma', 'MEDIUM', 'TO_DO', 5.0, 0.0, DATEADD('DAY', 1, CURRENT_DATE), CURRENT_TIMESTAMP);

-- Insert Today Attendance Logs
INSERT INTO attendance_records (employee_id, employee_name, work_date, clock_in_time, clock_out_time, location, status, hours_worked) VALUES
(6, 'Kavya Patel', CURRENT_DATE, '09:15:00', NULL, 'Prestige Tech Park, Bengaluru', 'CLOCKED_IN', 3.5),
(7, 'Arjun Deshmukh', CURRENT_DATE, '09:00:00', NULL, 'BKC Tech Center, Mumbai', 'CLOCKED_IN', 3.7),
(8, 'Sneha Kulkarni', CURRENT_DATE, '09:30:00', NULL, 'Prestige Tech Park, Bengaluru', 'CLOCKED_IN', 3.2),
(9, 'Amitav Roy', CURRENT_DATE, '09:10:00', NULL, 'Cyber Towers, Hyderabad', 'CLOCKED_IN', 3.6),
(10, 'Ishita Verma', CURRENT_DATE, '09:45:00', NULL, 'DLF CyberCity, Gurgaon', 'CLOCKED_IN', 3.0);
