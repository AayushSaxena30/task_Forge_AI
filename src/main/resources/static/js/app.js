// Application State
let currentRole = 'CEO';
let currentUserId = 1; // 1: CEO, 2: Manager (Priya), 3: Lead (Rohan), 6: Employee (Kavya)
let activeAiRecommendation = null;
let isClockedIn = false;

// Personas Map
const PERSONAS = {
    'CEO': { id: 1, name: 'Aarav Sharma', designation: 'Chief Executive Officer', badge: 'CEO', avatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Aarav' },
    'MANAGER': { id: 2, name: 'Priya Nair', designation: 'Engineering Manager', badge: 'MANAGER', avatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Priya' },
    'TEAM_LEAD': { id: 3, name: 'Rohan Verma', designation: 'Full Stack Tech Lead', badge: 'TEAM_LEAD', avatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Rohan' },
    'EMPLOYEE': { id: 6, name: 'Kavya Patel', designation: 'Senior Frontend Engineer', badge: 'EMPLOYEE', avatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Kavya' }
};

// Initialize App
document.addEventListener('DOMContentLoaded', () => {
    loadDashboardData();
    checkTodayAttendance();
});

// Viewport Frame Toggle
function toggleDeviceFrame() {
    const wrapper = document.getElementById('deviceWrapper');
    wrapper.classList.toggle('fullscreen');
    const btn = document.getElementById('frameToggleBtn');
    btn.textContent = wrapper.classList.contains('fullscreen') ? '💻' : '📱';
}

// Role Switcher Handler
function switchRole(roleKey) {
    currentRole = roleKey;
    const persona = PERSONAS[roleKey];
    currentUserId = persona.id;

    // Update Header UI
    document.getElementById('userName').textContent = persona.name;
    document.getElementById('userDesignation').textContent = `${persona.designation} • Bengaluru Tech Park`;
    document.getElementById('userAvatar').src = persona.avatar;
    
    const badgeEl = document.getElementById('userRoleBadge');
    badgeEl.textContent = persona.badge;
    badgeEl.className = `role-badge ${roleKey.toLowerCase()}`;

    // Toggle Dashboard Views
    document.getElementById('viewCeo').style.display = roleKey === 'CEO' ? 'block' : 'none';
    document.getElementById('viewManager').style.display = roleKey === 'MANAGER' ? 'block' : 'none';
    document.getElementById('viewTeamLead').style.display = roleKey === 'TEAM_LEAD' ? 'block' : 'none';
    document.getElementById('viewEmployee').style.display = roleKey === 'EMPLOYEE' ? 'block' : 'none';

    loadDashboardData();
}

// Bottom Navigation Switching
function switchNavTab(tabName) {
    document.querySelectorAll('.nav-item').forEach(el => el.classList.remove('active'));

    if (tabName === 'dashboard' || tabName === 'projects') {
        document.getElementById('navDashboard').classList.add('active');
        if (currentRole === 'CEO') switchRole('CEO');
        else if (currentRole === 'MANAGER') switchRole('MANAGER');
    } else if (tabName === 'tasks') {
        document.getElementById('navTasks').classList.add('active');
        switchRole('EMPLOYEE');
    }
}

// Load Dashboard Data
async function loadDashboardData() {
    try {
        if (currentRole === 'CEO') {
            const stats = await API.getCeoStats();
            document.getElementById('ceoActiveProjects').textContent = stats.activeProjects;
            document.getElementById('ceoTotalBudget').textContent = `₹${(stats.totalBudgetInRupees / 10000000).toFixed(1)} Cr`;
            
            const projects = await API.getProjects();
            renderProjects(projects, 'ceoProjectList');
        } else if (currentRole === 'MANAGER') {
            const projects = await API.getProjectsByManager(currentUserId);
            renderProjects(projects, 'managerProjectList');
        } else if (currentRole === 'TEAM_LEAD') {
            const tasks = await API.getTasksByAssignee(currentUserId);
            renderTasks(tasks, 'teamLeadTaskList');
        } else if (currentRole === 'EMPLOYEE') {
            const tasks = await API.getTasksByAssignee(currentUserId);
            renderTasks(tasks, 'employeeTaskList');
        }
    } catch (e) {
        console.warn('Backend loading warning:', e);
    }
}

// Render Project Cards
function renderProjects(projects, targetElementId) {
    const container = document.getElementById(targetElementId);
    if (!container) return;

    if (!projects || projects.length === 0) {
        container.innerHTML = '<div style="color:var(--text-secondary); font-size:0.8rem; text-align:center; padding:20px;">No projects found in SQL DB.</div>';
        return;
    }

    container.innerHTML = projects.map(p => {
        const percent = Math.min(100, Math.round((p.spentInRupees / p.budgetInRupees) * 100));
        const budgetLakhs = (p.budgetInRupees / 100000).toFixed(0);
        return `
            <div class="project-card">
                <div class="project-card-header">
                    <div>
                        <div class="project-name">${p.title}</div>
                        <div class="project-domain">${p.domain} • Lead: ${p.teamLeadName}</div>
                    </div>
                    <span class="status-tag ${p.status}">${p.status.replace('_', ' ')}</span>
                </div>
                
                <div style="font-size:0.7rem; color:var(--text-muted); display:flex; gap:4px; flex-wrap:wrap;">
                    ${p.techStack ? p.techStack.split(',').map(t => `<span style="background:rgba(255,255,255,0.05); padding:2px 6px; border-radius:4px;">${t.trim()}</span>`).join('') : ''}
                </div>

                <div class="project-progress-bar">
                    <div class="project-progress-fill" style="width: ${percent}%;"></div>
                </div>

                <div class="project-footer">
                    <span>Budget: ₹${budgetLakhs} Lakhs</span>
                    <span>Deadline: ${p.deadline || '2026-11-30'}</span>
                </div>
            </div>
        `;
    }).join('');
}

// Render Tasks Cards
function renderTasks(tasks, targetElementId) {
    const container = document.getElementById(targetElementId);
    if (!container) return;

    if (!tasks || tasks.length === 0) {
        container.innerHTML = '<div style="color:var(--text-secondary); font-size:0.8rem; text-align:center; padding:20px;">No tasks assigned for today.</div>';
        return;
    }

    container.innerHTML = tasks.map(t => `
        <div class="task-card">
            <div class="task-title">${t.title}</div>
            <div class="task-meta">
                <span class="priority-flag ${t.priority}">${t.priority}</span>
                <span style="color:var(--text-secondary);">${t.projectTitle}</span>
            </div>

            <div class="task-actions">
                <button class="btn-task-status ${t.status === 'TO_DO' ? 'active' : ''}" onclick="updateTaskStatus(${t.id}, 'TO_DO')">To Do</button>
                <button class="btn-task-status ${t.status === 'IN_PROGRESS' ? 'active' : ''}" onclick="updateTaskStatus(${t.id}, 'IN_PROGRESS')">In Progress</button>
                <button class="btn-task-status ${t.status === 'UNDER_REVIEW' ? 'active' : ''}" onclick="updateTaskStatus(${t.id}, 'UNDER_REVIEW')">Review</button>
                <button class="btn-task-status ${t.status === 'COMPLETED' ? 'active' : ''}" onclick="updateTaskStatus(${t.id}, 'COMPLETED')">Done ✓</button>
            </div>
        </div>
    `).join('');
}

// Task Status Updater
async function updateTaskStatus(taskId, newStatus) {
    try {
        await API.updateTaskStatus(taskId, newStatus);
        loadDashboardData();
    } catch (e) {
        console.error('Error updating task:', e);
    }
}

// Attendance Clock In / Clock Out
async function checkTodayAttendance() {
    try {
        const att = await API.getTodayAttendance(currentUserId);
        if (att && att.status === 'CLOCKED_IN') {
            isClockedIn = true;
            updateClockBtnUI();
        }
    } catch (e) {}
}

async function handleClockToggle() {
    const btn = document.getElementById('clockBtn');
    if (!isClockedIn) {
        const res = await API.clockIn(currentUserId, 'Prestige Tech Park, Bengaluru');
        isClockedIn = true;
        updateClockBtnUI();
        alert('⏱ Clocked In Successfully!\nLocation: Prestige Tech Park, Bengaluru\nStatus: Saved to SQL DB');
    } else {
        const res = await API.clockOut(currentUserId);
        isClockedIn = false;
        updateClockBtnUI();
        alert('✅ Clocked Out Successfully!\nHours logged in SQL DB: ' + (res.hoursWorked || 8.0) + ' hrs');
    }
}

function updateClockBtnUI() {
    const btn = document.getElementById('clockBtn');
    if (isClockedIn) {
        btn.className = 'clock-btn out';
        btn.innerHTML = '🛑 CLOCK OUT TODAY (SHIFT ACTIVE)';
    } else {
        btn.className = 'clock-btn in';
        btn.innerHTML = '⏱ CLOCK IN TODAY';
    }
}

// AI Modal Controllers
function openAiBuilderModal() {
    document.getElementById('aiModal').classList.add('active');
}

function closeAiBuilderModal() {
    document.getElementById('aiModal').classList.remove('active');
}

function toggleTag(el) {
    el.classList.toggle('selected');
}

async function handleAiRecommend(event) {
    event.preventDefault();

    const title = document.getElementById('aiProjectTitle').value;
    const domain = document.getElementById('aiDomain').value;
    const budget = parseFloat(document.getElementById('aiBudget').value);
    
    const selectedTech = Array.from(document.querySelectorAll('#techStackTags .tag-chip.selected')).map(el => el.textContent.trim());

    const payload = {
        title: title,
        domain: domain,
        budgetInRupees: budget,
        techStack: selectedTech,
        teamSize: 4
    };

    try {
        const recommendation = await API.getAiTeamRecommendation(payload);
        activeAiRecommendation = { payload, recommendation };

        document.getElementById('aiMatchReasoning').textContent = recommendation.matchReasoning;
        
        const candidateList = document.getElementById('candidateList');
        candidateList.innerHTML = recommendation.recommendedTeam.map(c => `
            <div class="candidate-card">
                <div class="candidate-info">
                    <img src="${c.avatarUrl}" class="candidate-avatar" alt="Avatar">
                    <div>
                        <div style="font-size:0.85rem; font-weight:700;">${c.name}</div>
                        <div style="font-size:0.7rem; color:var(--text-secondary);">${c.designation} • ${c.location}</div>
                        <div style="font-size:0.65rem; color:var(--accent-indigo);">Matched Skills: ${c.matchedSkills.join(', ') || 'Core Stack'}</div>
                    </div>
                </div>
                <span class="match-badge">${c.matchScore}% Match</span>
            </div>
        `).join('');

        document.getElementById('aiOutputResults').style.display = 'block';
    } catch (e) {
        alert('Error generating recommendation: ' + e.message);
    }
}

async function confirmAndDeployTeam() {
    if (!activeAiRecommendation) return;

    const { payload, recommendation } = activeAiRecommendation;

    const createPayload = {
        title: payload.title,
        domain: payload.domain,
        budgetInRupees: payload.budgetInRupees,
        techStack: payload.techStack,
        managerId: currentUserId,
        teamLeadId: 3,
        memberEmployeeIds: recommendation.recommendedTeam.map(c => c.id),
        deadline: '2026-12-31'
    };

    try {
        const createdProject = await API.createProjectWithTeam(createPayload);
        alert(`🚀 Success! Project "${createdProject.title}" and AI Team deployed directly into persistent SQL DB!`);
        closeAiBuilderModal();
        loadDashboardData();
    } catch (e) {
        alert('Error deploying team: ' + e.message);
    }
}
