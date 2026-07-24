// API Client for Spring Boot Backend
const API_BASE = '/api';

const API = {
    // Dashboard Stats
    async getCeoStats() {
        const res = await fetch(`${API_BASE}/dashboard/ceo-stats`);
        return await res.json();
    },

    // Employees
    async getEmployees() {
        const res = await fetch(`${API_BASE}/employees`);
        return await res.json();
    },

    // Projects
    async getProjects() {
        const res = await fetch(`${API_BASE}/projects`);
        return await res.json();
    },

    async getProjectsByManager(managerId) {
        const res = await fetch(`${API_BASE}/projects/manager/${managerId}`);
        return await res.json();
    },

    async getProjectsByTeamLead(teamLeadId) {
        const res = await fetch(`${API_BASE}/projects/team-lead/${teamLeadId}`);
        return await res.json();
    },

    // AI Team Builder Recommendation
    async getAiTeamRecommendation(payload) {
        const res = await fetch(`${API_BASE}/ai/recommend-team`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        return await res.json();
    },

    async createProjectWithTeam(payload) {
        const res = await fetch(`${API_BASE}/projects/create-with-team`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        return await res.json();
    },

    // Tasks
    async getTasksByAssignee(assigneeId) {
        const res = await fetch(`${API_BASE}/tasks/assignee/${assigneeId}`);
        return await res.json();
    },

    async updateTaskStatus(taskId, status) {
        const res = await fetch(`${API_BASE}/tasks/${taskId}/status`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ status })
        });
        return await res.json();
    },

    async logTaskHours(taskId, hours) {
        const res = await fetch(`${API_BASE}/tasks/${taskId}/log-hours`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ hours })
        });
        return await res.json();
    },

    // Attendance
    async clockIn(employeeId, location) {
        const res = await fetch(`${API_BASE}/attendance/clock-in`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ employeeId, location })
        });
        return await res.json();
    },

    async clockOut(employeeId) {
        const res = await fetch(`${API_BASE}/attendance/clock-out`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ employeeId })
        });
        return await res.json();
    },

    async getTodayAttendance(employeeId) {
        const res = await fetch(`${API_BASE}/attendance/today/${employeeId}`);
        if (!res.ok) return null;
        return await res.json();
    }
};
