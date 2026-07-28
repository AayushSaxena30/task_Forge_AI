// API Client for Spring Boot Backend
const API_BASE = '/api';

const API = {
    // Dashboard Stats
    async getCeoStats() {
        const res = await fetch(`${API_BASE}/dashboard/ceo-stats`);
        return await res.json();
    },

    async getManagerStats(managerId) {
        const res = await fetch(`${API_BASE}/dashboard/manager-stats/${managerId}`);
        return await res.json();
    },

    async getLeadStats(leadId) {
        const res = await fetch(`${API_BASE}/dashboard/lead-stats/${leadId}`);
        return await res.json();
    },

    async getEmployeeProfile(employeeId) {
        const res = await fetch(`${API_BASE}/dashboard/employee-profile/${employeeId}`);
        return await res.json();
    },

    // Employees
    async getEmployees() {
        const res = await fetch(`${API_BASE}/employees`);
        return await res.json();
    },

    async getEmployeesByStatus(status) {
        const res = await fetch(`${API_BASE}/employees/status/${status}`);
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

    async createProject(payload) {
        const res = await fetch(`${API_BASE}/projects`, {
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

    // AI Team Builder & Copilot
    async getAiTeamRecommendation(payload) {
        const res = await fetch(`${API_BASE}/ai/recommend-team`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        return await res.json();
    },

    async askAiCopilot(query) {
        const res = await fetch(`${API_BASE}/ai/copilot-chat`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ query })
        });
        return await res.json();
    },

    // Join Requests
    async getJoinRequests() {
        const res = await fetch(`${API_BASE}/join-requests`);
        return await res.json();
    },

    async createJoinRequest(payload) {
        const res = await fetch(`${API_BASE}/join-requests`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        return await res.json();
    },

    async updateJoinRequestStatus(id, status) {
        const res = await fetch(`${API_BASE}/join-requests/${id}/status`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ status })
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

    // Attendance
    async updateAttendanceStatus(employeeId, status) {
        const res = await fetch(`${API_BASE}/attendance/update-status`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ employeeId, status })
        });
        return await res.json();
    },

    // Communications
    async getInboxEmails(employeeId) {
        const res = await fetch(`${API_BASE}/comm/emails/inbox/${employeeId}`);
        return await res.json();
    },

    async getSentEmails(employeeId) {
        const res = await fetch(`${API_BASE}/comm/emails/sent/${employeeId}`);
        return await res.json();
    },

    async sendEmail(payload) {
        const res = await fetch(`${API_BASE}/comm/emails/send`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        });
        return await res.json();
    },

    // Report Exports
    exportReport(path, filename) {
        const link = document.createElement('a');
        link.href = `${API_BASE}/export/${path}`;
        link.download = filename;
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
    }
};
