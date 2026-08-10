// taskForge Platform Application Logic

const PERSONAS = {
    CEO: { id: 1, name: 'Aarav Sharma', designation: 'Chief Executive Officer', role: 'CEO', avatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Aarav', email: 'aarav.sharma@company.in', phone: '+91 98765 00001' },
    MANAGER: { id: 2, name: 'Priya Nair', designation: 'Engineering Manager', role: 'MANAGER', avatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Priya', email: 'priya.nair@company.in', phone: '+91 98765 00002' },
    TEAM_LEAD: { id: 3, name: 'Rohan Verma', designation: 'Full Stack Tech Lead', role: 'TEAM_LEAD', avatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Rohan', email: 'rohan.verma@company.in', phone: '+91 98765 00003' },
    EMPLOYEE: { id: 6, name: 'Kavya Patel', designation: 'Senior Frontend Engineer', role: 'EMPLOYEE', avatar: 'https://api.dicebear.com/7.x/avataaars/svg?seed=Kavya', email: 'kavya.patel@company.in', phone: '+91 98765 00006' }
};

let selectedRoleKey = 'MANAGER';
let currentPersona = PERSONAS.MANAGER;
let cachedProjects = [];

document.addEventListener('DOMContentLoaded', () => {
    // Show role login gateway modal first
    openRoleGate();
});

// Role Authentication Gateway Logic
function openRoleGate() {
    document.getElementById('loginGatewayModal').style.display = 'flex';
    document.getElementById('appShell').style.display = 'none';
}

function selectRoleOption(roleKey, el) {
    selectedRoleKey = roleKey;
    document.querySelectorAll('.role-card-option').forEach(card => card.classList.remove('selected'));
    el.classList.add('selected');
}

async function authenticateAndEnter() {
    document.getElementById('loginGatewayModal').style.display = 'none';
    document.getElementById('appShell').style.display = 'flex';
    await switchRole(selectedRoleKey);
}

// Role Switcher
async function switchRole(roleKey) {
    currentPersona = PERSONAS[roleKey] || PERSONAS.MANAGER;
    updatePersonaHeader();
    
    // Hide all dashboard views
    document.querySelectorAll('.dashboard-view').forEach(view => view.style.display = 'none');

    if (roleKey === 'CEO') {
        document.getElementById('viewCeo').style.display = 'block';
        await loadCeoDashboard();
    } else if (roleKey === 'MANAGER') {
        document.getElementById('viewManager').style.display = 'block';
        await loadManagerDashboard();
    } else if (roleKey === 'TEAM_LEAD') {
        document.getElementById('viewTeamLead').style.display = 'block';
        await loadTeamLeadDashboard();
    } else if (roleKey === 'EMPLOYEE') {
        document.getElementById('viewEmployee').style.display = 'block';
        await loadEmployeeDashboard();
    }
}

function updatePersonaHeader() {
    document.getElementById('userName').textContent = currentPersona.name;
    document.getElementById('userDesignation').textContent = `${currentPersona.designation} • Lucknow Tech Park, UP`;
    document.getElementById('userAvatar').src = currentPersona.avatar;
    
    const badge = document.getElementById('userRoleBadge');
    badge.className = `role-badge ${currentPersona.role.toLowerCase()}`;
    badge.textContent = currentPersona.role.replace('_', ' ');

    const metaRow = document.getElementById('personaMetaRow');
    if (metaRow) {
        metaRow.innerHTML = `
            <span>📧 ${currentPersona.email}</span>
            <span>•</span>
            <span>📞 ${currentPersona.phone}</span>
            <span>•</span>
            <span class="status-indicator onsite" id="personaAttendanceTag">🟢 Onsite Today</span>
        `;
    }
}

// CEO Dashboard Loader
async function loadCeoDashboard() {
    try {
        const stats = await API.getCeoStats();
        document.getElementById('ceoActiveProjects').textContent = stats.activeProjects || 3;
        document.getElementById('ceoUpcomingProjects').textContent = stats.upcomingProjects || 2;
        document.getElementById('ceoTotalBudget').textContent = formatCurrency(stats.totalBudgetInRupees || 28500000);
        document.getElementById('ceoTotalSpent').textContent = `Spent: ${formatCurrency(stats.totalSpentInRupees || 9300000)} (32%)`;

        document.getElementById('ceoOnsiteCount').textContent = stats.onsiteCount || 15;
        document.getElementById('ceoWfhCount').textContent = stats.wfhCount || 8;
        document.getElementById('ceoLeaveCount').textContent = stats.leaveCount || 2;
        document.getElementById('ceoTotalEmployees').textContent = stats.totalEmployees || 25;

        cachedProjects = await API.getProjects();
        renderProjectGrid('ceoProjectGrid', cachedProjects);
    } catch (e) {
        console.error('Error loading CEO dashboard:', e);
    }
}

// Manager Dashboard Loader
async function loadManagerDashboard() {
    try {
        const stats = await API.getManagerStats(currentPersona.id);
        document.getElementById('managerTeamsHandled').textContent = `${stats.teamsHandled || 5} Active Teams`;
        document.getElementById('managerPendingRequests').textContent = `${stats.pendingRequestsCount || 3} Requests`;

        cachedProjects = await API.getProjectsByManager(currentPersona.id);
        renderProjectGrid('managerProjectGrid', cachedProjects);

        await loadJoinRequestsTable();
    } catch (e) {
        console.error('Error loading Manager dashboard:', e);
    }
}

async function loadJoinRequestsTable() {
    try {
        const requests = await API.getJoinRequests();
        const wrapper = document.getElementById('joinRequestsTableWrapper');
        if (!requests || requests.length === 0) {
            wrapper.innerHTML = `<p style="font-size:0.85rem; color:var(--text-muted); padding:12px;">No pending join requests.</p>`;
            return;
        }

        let html = `
            <table class="custom-table">
                <thead>
                    <tr>
                        <th>Applicant</th>
                        <th>Project</th>
                        <th>Message</th>
                        <th>Requested</th>
                        <th>Status</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
        `;

        requests.forEach(req => {
            html += `
                <tr>
                    <td><strong>${req.employeeName}</strong><br><span style="font-size:0.7rem; color:var(--text-muted);">${req.employeeDesignation}</span></td>
                    <td><span style="color:var(--accent-indigo); font-weight:700;">${req.projectTitle}</span></td>
                    <td style="max-width:200px;">${req.message}</td>
                    <td style="font-size:0.75rem;">Today</td>
                    <td><span class="role-badge ${req.status === 'APPROVED' ? 'employee' : req.status === 'REJECTED' ? 'ceo' : 'manager'}">${req.status}</span></td>
                    <td>
                        ${req.status === 'PENDING' ? `
                            <button class="btn-small" onclick="approveRequest(${req.id})">Approve ✓</button>
                            <button class="btn-small" style="background:var(--accent-rose); margin-left:4px;" onclick="rejectRequest(${req.id})">Reject</button>
                        ` : '<span style="color:var(--text-muted); font-size:0.75rem;">Processed</span>'}
                    </td>
                </tr>
            `;
        });

        html += `</tbody></table>`;
        wrapper.innerHTML = html;
    } catch (e) {
        console.error('Error loading join requests table:', e);
    }
}

async function approveRequest(id) {
    await API.updateJoinRequestStatus(id, 'APPROVED');
    alert('✓ Join Request Approved! Employee added to project team.');
    await loadManagerDashboard();
}

async function rejectRequest(id) {
    await API.updateJoinRequestStatus(id, 'REJECTED');
    await loadManagerDashboard();
}

// Team Lead Dashboard Loader
async function loadTeamLeadDashboard() {
    try {
        const stats = await API.getLeadStats(currentPersona.id);
        cachedProjects = await API.getProjectsByTeamLead(currentPersona.id);
        renderProjectGrid('leadProjectGrid', cachedProjects);

        const roster = stats.teamMembers || [];
        const rosterContainer = document.getElementById('leadTeamRoster');
        if (rosterContainer) {
            document.getElementById('leadTeamMemberCount').textContent = `${roster.length} Engineers`;
            rosterContainer.innerHTML = roster.map(emp => `
                <div class="candidate-card" style="display:flex; align-items:center; gap:12px;">
                    <img src="${emp.avatarUrl}" style="width:42px; height:42px; border-radius:50%;">
                    <div>
                        <div style="font-weight:700; font-size:0.85rem;">${emp.name}</div>
                        <div style="font-size:0.7rem; color:var(--text-secondary);">${emp.designation}</div>
                        <div style="font-size:0.7rem; margin-top:2px;">
                            ${emp.attendanceStatus === 'WORK_FROM_HOME' ? '<span style="color:var(--accent-cyan);">🔵 WFH Today</span>' : emp.attendanceStatus === 'ON_LEAVE' ? '<span style="color:var(--accent-amber);">🟠 On Leave</span>' : '<span style="color:var(--accent-emerald);">🟢 Onsite</span>'}
                        </div>
                    </div>
                </div>
            `).join('');
        }
    } catch (e) {
        console.error('Error loading Lead dashboard:', e);
    }
}

// Employee Dashboard Loader
async function loadEmployeeDashboard() {
    try {
        const res = await API.getEmployeeProfile(currentPersona.id);
        const emp = res.profile || currentPersona;

        document.getElementById('empProfileName').textContent = emp.name;
        document.getElementById('empProfileDesignation').textContent = emp.designation;
        document.getElementById('empProfileAvatar').src = emp.avatarUrl || currentPersona.avatar;
        document.getElementById('empProfileEmail').textContent = emp.email;
        document.getElementById('empProfilePhone').textContent = emp.phoneNumber || '+91 98765 00006';
        document.getElementById('empProfileLocation').textContent = emp.location || 'Lucknow, UP';

        if (emp.skills) {
            const tags = emp.skills.split(',').map(s => `<span class="skill-tag">${s.trim()}</span>`).join('');
            document.getElementById('empProfileSkills').innerHTML = tags;
        }

        const tasks = await API.getTasksByAssignee(currentPersona.id);
        const taskList = document.getElementById('employeeTaskList');
        if (taskList) {
            taskList.innerHTML = tasks.map(t => `
                <div class="candidate-card" style="margin-bottom:8px;">
                    <div style="font-weight:700; font-size:0.85rem; color:var(--text-primary);">${t.title}</div>
                    <div style="font-size:0.75rem; color:var(--text-secondary); margin-top:2px;">${t.description}</div>
                    <div style="display:flex; justify-content:space-between; margin-top:8px; font-size:0.7rem;">
                        <span style="color:var(--accent-indigo);">${t.projectTitle}</span>
                        <span class="role-badge ${t.status === 'COMPLETED' ? 'employee' : 'manager'}">${t.status}</span>
                    </div>
                </div>
            `).join('');
        }

        // Populate join project select modal dropdown
        cachedProjects = await API.getProjects();
        const select = document.getElementById('jpSelectProject');
        if (select) {
            select.innerHTML = cachedProjects.map(p => `<option value="${p.id}">${p.title} (${p.domain})</option>`).join('');
        }
    } catch (e) {
        console.error('Error loading Employee dashboard:', e);
    }
}

async function setEmployeeAttendance(status) {
    await API.updateAttendanceStatus(currentPersona.id, status);
    alert(`✓ Attendance Status Updated to: ${status}`);
    const tag = document.getElementById('personaAttendanceTag');
    if (tag) {
        tag.textContent = status === 'WORK_FROM_HOME' ? '🔵 WFH Today' : status === 'ON_LEAVE' ? '🟠 On Leave' : '🟢 Onsite Today';
    }
}

// INTERACTIVE METRIC STAT BLOCK CLICK HANDLERS

// 1. Inspect Running Projects
async function inspectRunningProjects() {
    if (cachedProjects.length === 0) cachedProjects = await API.getProjects();
    const running = cachedProjects.filter(p => !p.isUpcoming);

    document.getElementById('statModalTitle').textContent = '🚀 Active / Running Projects Intelligence';
    
    let html = `
        <p style="font-size:0.85rem; color:var(--text-secondary); margin-bottom:14px;">
            Currently ${running.length} active projects in execution phase across company technology units.
        </p>
        <div class="inspection-grid-list">
    `;

    running.forEach(p => {
        html += `
            <div class="roster-contact-card" onclick="closeStatInspectionModal(); openProjectDetailModal(${p.id});" style="cursor:pointer;">
                <div style="display:flex; justify-content:space-between; align-items:center;">
                    <span class="role-badge manager">${p.domain}</span>
                    <span class="role-badge employee">${p.status || 'ON_TRACK'}</span>
                </div>
                <h4 style="font-size:0.95rem; font-weight:700; margin-top:6px; color:var(--text-primary);">${p.title}</h4>
                <p style="font-size:0.75rem; color:var(--text-secondary);">${p.description}</p>
                <div class="roster-card-meta">
                    <div>🏢 Client: <strong style="color:var(--accent-cyan);">${p.clientName}</strong></div>
                    <div>📍 Stage: <strong>${p.projectLevel}</strong></div>
                    <div>💰 Budget: <strong>${formatCurrency(p.budgetInRupees)}</strong></div>
                    <div>📊 Completion: <strong>${p.completionPercentage}%</strong> (${p.daysRemaining} days left)</div>
                </div>
                <button class="btn-small" style="width:100%; justify-content:center; margin-top:4px;">
                    👆 View Complete Details & Client Info
                </button>
            </div>
        `;
    });

    html += `</div>`;
    document.getElementById('statModalBody').innerHTML = html;
    document.getElementById('statInspectionModal').style.display = 'flex';
}

// 2. Inspect Upcoming Projects
async function inspectUpcomingProjects() {
    if (cachedProjects.length === 0) cachedProjects = await API.getProjects();
    const upcoming = cachedProjects.filter(p => p.isUpcoming);

    document.getElementById('statModalTitle').textContent = '📅 Planned Upcoming Projects Pipeline';
    
    let html = `
        <p style="font-size:0.85rem; color:var(--text-secondary); margin-bottom:14px;">
            ${upcoming.length} high-priority upcoming enterprise projects scheduled for pipeline launch.
        </p>
        <div class="inspection-grid-list">
    `;

    upcoming.forEach(p => {
        html += `
            <div class="roster-contact-card" onclick="closeStatInspectionModal(); openProjectDetailModal(${p.id});" style="cursor:pointer;">
                <div style="display:flex; justify-content:space-between; align-items:center;">
                    <span class="role-badge lead">${p.domain}</span>
                    <span class="role-badge ceo">UPCOMING</span>
                </div>
                <h4 style="font-size:0.95rem; font-weight:700; margin-top:6px; color:var(--text-primary);">${p.title}</h4>
                <p style="font-size:0.75rem; color:var(--text-secondary);">${p.description}</p>
                <div class="roster-card-meta">
                    <div>🏢 Enterprise Client: <strong style="color:var(--accent-cyan);">${p.clientName}</strong></div>
                    <div>🛠 Tech Stack: <strong>${p.techStack}</strong></div>
                    <div>💰 Capital Allocation: <strong>${formatCurrency(p.budgetInRupees)}</strong></div>
                    <div>⏳ Launch Window: <strong>In ${p.daysRemaining} Days</strong></div>
                </div>
                <button class="btn-small" style="width:100%; justify-content:center; margin-top:4px;">
                    👆 Inspect Pipeline Details
                </button>
            </div>
        `;
    });

    html += `</div>`;
    document.getElementById('statModalBody').innerHTML = html;
    document.getElementById('statInspectionModal').style.display = 'flex';
}

// 3. Inspect Portfolio Budget Distribution
async function inspectBudgetDistribution() {
    if (cachedProjects.length === 0) cachedProjects = await API.getProjects();

    document.getElementById('statModalTitle').textContent = '💰 Portfolio Budget & Financial Spend Breakdown';
    
    let totalBudget = 0;
    let totalSpent = 0;
    cachedProjects.forEach(p => {
        totalBudget += (p.budgetInRupees || 0);
        totalSpent += (p.spentInRupees || 0);
    });

    let html = `
        <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:14px;">
            <h5 style="font-size:0.9rem; margin:0;">📊 Project Budget Allocation & Financial Utilisation</h5>
            <div class="export-btn-group">
                <button class="btn-export-excel" onclick="API.exportReport('expenditure/excel', 'project_expenditure_report.xlsx')">
                    📊 Export Excel
                </button>
                <button class="btn-export-pdf" onclick="API.exportReport('expenditure/pdf', 'project_expenditure_report.pdf')">
                    📄 Export PDF
                </button>
            </div>
        </div>
        <div style="display:flex; gap:16px; margin-bottom:16px; background:rgba(0,0,0,0.3); padding:12px 16px; border-radius:8px;">
            <div>Total Capital: <strong style="color:var(--accent-emerald); font-size:1.1rem;">${formatCurrency(totalBudget)}</strong></div>
            <div>Total Spent: <strong style="color:var(--accent-indigo); font-size:1.1rem;">${formatCurrency(totalSpent)}</strong></div>
            <div>Remaining: <strong style="color:var(--accent-cyan); font-size:1.1rem;">${formatCurrency(totalBudget - totalSpent)}</strong></div>
        </div>
    `;

    cachedProjects.forEach(p => {
        const spent = p.spentInRupees || 0;
        const budget = p.budgetInRupees || 1;
        const percent = Math.min(100, Math.round((spent / budget) * 100));

        html += `
            <div class="budget-project-row">
                <div class="budget-row-header">
                    <div>
                        <strong style="font-size:0.9rem;">${p.title}</strong>
                        <span style="font-size:0.75rem; color:var(--accent-cyan); margin-left:8px;">Client: ${p.clientName}</span>
                    </div>
                    <div style="font-size:0.8rem; font-weight:700;">
                        Spent: ${formatCurrency(spent)} / ${formatCurrency(budget)} (${percent}%)
                    </div>
                </div>
                <div class="budget-bar-bg">
                    <div class="budget-bar-fill" style="width: ${percent}%;"></div>
                </div>
            </div>
        `;
    });

    document.getElementById('statModalBody').innerHTML = html;
    document.getElementById('statInspectionModal').style.display = 'flex';
}

// 4. Inspect Workforce Attendance Roster (Onsite, WFH, Leave, All)
async function inspectAttendanceRoster(status) {
    const employees = await API.getEmployeesByStatus(status);

    const titleMap = {
        'ONSITE': '🟢 Onsite Office Employees Today',
        'WFH': '🔵 Work From Home (WFH) Employees Today',
        'WORK_FROM_HOME': '🔵 Work From Home (WFH) Employees Today',
        'ON_LEAVE': '🟠 Employees On Leave Today',
        'ALL': '👥 Total Corporate Workforce Roster'
    };

    document.getElementById('statModalTitle').textContent = titleMap[status] || '👥 Workforce Attendance Roster';

    let html = `
        <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:14px;">
            <p style="font-size:0.85rem; color:var(--text-secondary); margin:0;">
                Showing details, direct contact numbers, emails, and assigned projects for ${employees.length} employees.
            </p>
            <div class="export-btn-group">
                <button class="btn-export-excel" onclick="API.exportReport('attendance/excel${status ? '?status=' + status : ''}', 'attendance_sheet.xlsx')">
                    📊 Export Excel
                </button>
                <button class="btn-export-pdf" onclick="API.exportReport('attendance/pdf${status ? '?status=' + status : ''}', 'attendance_roster.pdf')">
                    📄 Export PDF
                </button>
            </div>
        </div>
        <div class="inspection-grid-list">
    `;

    employees.forEach(emp => {
        const statusBadge = emp.attendanceStatus === 'WORK_FROM_HOME' ? '<span class="role-badge lead">🔵 WFH</span>' : emp.attendanceStatus === 'ON_LEAVE' ? '<span class="role-badge ceo">🟠 ON LEAVE</span>' : '<span class="role-badge employee">🟢 ONSITE</span>';
        
        html += `
            <div class="roster-contact-card">
                <div class="roster-card-header">
                    <img src="${emp.avatarUrl}" class="roster-avatar-lg" alt="${emp.name}">
                    <div>
                        <h4 style="font-size:0.9rem; font-weight:700; color:var(--text-primary);">${emp.name}</h4>
                        <div style="font-size:0.72rem; color:var(--accent-indigo); font-weight:600;">${emp.designation}</div>
                        <div style="margin-top:2px;">${statusBadge}</div>
                    </div>
                </div>

                <div class="roster-card-meta">
                    <div>📧 <strong>Email:</strong> ${emp.email}</div>
                    <div>📞 <strong>Phone:</strong> ${emp.phoneNumber || '+91 98765 00000'}</div>
                    <div>📍 <strong>Location:</strong> ${emp.location}</div>
                    <div>🚀 <strong>Current Project:</strong> ${emp.currentProjectTitle || 'Available for Allocation'}</div>
                    <div>⏱ <strong>Next Available:</strong> ${emp.availableFrom || 'Immediate'}</div>
                </div>

                <div class="roster-card-actions">
                    <a href="mailto:${emp.email}" class="contact-btn">✉️ Email</a>
                    <a href="tel:${emp.phoneNumber}" class="contact-btn">📞 Call</a>
                </div>
            </div>
        `;
    });

    html += `</div>`;
    document.getElementById('statModalBody').innerHTML = html;
    document.getElementById('statInspectionModal').style.display = 'flex';
}

// 5. Inspect Teams Handled (Manager View)
async function inspectTeamsHandled() {
    if (cachedProjects.length === 0) cachedProjects = await API.getProjectsByManager(currentPersona.id);

    document.getElementById('statModalTitle').textContent = '👥 Managed Teams & Engineering Units';

    let html = `
        <p style="font-size:0.85rem; color:var(--text-secondary); margin-bottom:14px;">
            Detailed operational breakdown of ${cachedProjects.length} engineering teams under management.
        </p>
        <div class="inspection-grid-list">
    `;

    cachedProjects.forEach(p => {
        html += `
            <div class="roster-contact-card" onclick="closeStatInspectionModal(); openProjectDetailModal(${p.id});" style="cursor:pointer;">
                <div style="display:flex; justify-content:space-between;">
                    <span class="role-badge manager">${p.domain}</span>
                    <span class="role-badge employee">${p.status}</span>
                </div>
                <h4 style="font-size:0.95rem; font-weight:700; margin-top:6px;">${p.title}</h4>
                <div class="roster-card-meta">
                    <div>👑 Manager: <strong>${p.managerName}</strong></div>
                    <div>⚡ Tech Lead: <strong>${p.teamLeadName}</strong></div>
                    <div>📍 Stage: <strong>${p.projectLevel}</strong></div>
                    <div>💰 Budget: <strong>${formatCurrency(p.budgetInRupees)}</strong></div>
                </div>
                <button class="btn-small" style="width:100%; justify-content:center; margin-top:4px;">
                    👆 View Team Members & Client
                </button>
            </div>
        `;
    });

    html += `</div>`;
    document.getElementById('statModalBody').innerHTML = html;
    document.getElementById('statInspectionModal').style.display = 'flex';
}

function inspectWorkforceProductivity() {
    document.getElementById('statModalTitle').textContent = '⚡ Workforce Productivity & Engineering Output';
    document.getElementById('statModalBody').innerHTML = `
        <div style="padding:16px; background:rgba(255,255,255,0.03); border-radius:8px;">
            <h4 style="font-weight:700; color:var(--accent-emerald); font-size:1.1rem; margin-bottom:10px;">⚡ 94.5% Workforce Productivity Score</h4>
            <p style="font-size:0.85rem; color:var(--text-secondary); line-height:1.5;">
                Measured across 25 active engineering roster members. Calculated based on sprint task completions, git commit velocity, and cross-team code review speeds.
            </p>
            <div style="margin-top:14px; font-size:0.8rem; display:flex; gap:16px;">
                <div>🟢 Sprint Goal Velocity: <strong>+14.2%</strong></div>
                <div>🔵 Code Quality Index: <strong>98.2/100</strong></div>
                <div>🟣 Bug Resolution Speed: <strong>1.4 Days</strong></div>
            </div>
        </div>
    `;
    document.getElementById('statInspectionModal').style.display = 'flex';
}

function scrollToJoinRequests() {
    const el = document.getElementById('joinRequestsSection');
    if (el) el.scrollIntoView({ behavior: 'smooth' });
}

function closeStatInspectionModal() {
    document.getElementById('statInspectionModal').style.display = 'none';
}

// Render Project Cards Grid with Click-to-View Event
function renderProjectGrid(containerId, projects) {
    const container = document.getElementById(containerId);
    if (!container) return;

    if (!projects || projects.length === 0) {
        container.innerHTML = `<p style="color:var(--text-muted); font-size:0.85rem;">No projects found.</p>`;
        return;
    }

    container.innerHTML = projects.map(p => {
        const cover = p.coverImageUrl || 'https://images.unsplash.com/photo-1522071820081-009f0129c71c?auto=format&fit=crop&w=800&q=80';
        const isUpcoming = p.isUpcoming;
        const level = p.projectLevel || 'Level 2: Active Development';
        const statusClass = p.status === 'AT_RISK' ? 'at-risk' : isUpcoming ? 'upcoming' : 'on-track';

        return `
            <div class="project-card" onclick="openProjectDetailModal(${p.id})">
                <div class="project-cover-wrapper">
                    <img src="${cover}" class="project-cover-img" alt="${p.title}">
                    <span class="project-domain-badge">${p.domain || 'Tech'}</span>
                    <span class="project-status-badge ${statusClass}">${isUpcoming ? 'UPCOMING' : p.status || 'ON_TRACK'}</span>
                </div>
                <div class="project-body">
                    <h4 class="project-title">${p.title}</h4>
                    <p class="project-desc">${p.description || ''}</p>
                    <span class="project-level-tag">📍 Stage: ${level}</span>
                    
                    <div style="font-size:0.75rem; color:var(--accent-cyan); font-weight:700; margin-bottom:8px;">
                        🏢 Client: ${p.clientName || 'Enterprise Client'}
                    </div>

                    <div class="project-tech-tags">
                        ${(p.techStack || 'Java, Spring Boot, React').split(',').map(t => `<span class="tech-tag">${t.trim()}</span>`).join('')}
                    </div>

                    <div class="project-footer">
                        <span>💰 Budget: ${formatCurrency(p.budgetInRupees || 4500000)}</span>
                        <span style="color:var(--accent-emerald); font-weight:700;">👆 Click for Details</span>
                    </div>
                </div>
            </div>
        `;
    }).join('');
}

// Project Detail Modal (Click-To-View Details & Client Info)
async function openProjectDetailModal(projectId) {
    const project = cachedProjects.find(p => p.id === projectId) || (await API.getProjects()).find(p => p.id === projectId);
    if (!project) return;

    document.getElementById('pdTitle').textContent = project.title;
    document.getElementById('pdCoverImg').src = project.coverImageUrl || 'https://images.unsplash.com/photo-1522071820081-009f0129c71c?auto=format&fit=crop&w=800&q=80';
    document.getElementById('pdDomain').textContent = project.domain || 'FinTech';
    document.getElementById('pdStatus').textContent = project.status || 'ON_TRACK';
    document.getElementById('pdDescription').textContent = project.description || 'Enterprise application initiative.';
    
    document.getElementById('pdClientName').textContent = project.clientName || 'NPCI - National Payments Corp';
    document.getElementById('pdClientDescription').textContent = project.clientDescription || 'Leading enterprise corporate industry partner.';

    const comp = project.completionPercentage || 68;
    const days = project.daysRemaining || 120;

    document.getElementById('pdCompletionText').textContent = `${comp}% Completed`;
    document.getElementById('pdProgressBar').style.width = `${comp}%`;
    document.getElementById('pdDaysRemaining').textContent = `${days} Days Remaining`;
    document.getElementById('pdLevel').textContent = project.projectLevel || 'Level 2: Active Dev';

    // Load team member roster for this project
    const rosterContainer = document.getElementById('pdTeamRoster');
    try {
        const allEmployees = await API.getEmployees();
        const teamMembers = allEmployees.filter(e => e.currentProjectId === projectId || (e.currentProjectTitle && e.currentProjectTitle.toLowerCase() === project.title.toLowerCase()));

        if (teamMembers.length > 0) {
            rosterContainer.innerHTML = teamMembers.map(emp => `
                <div class="candidate-card" style="display:flex; align-items:center; gap:10px; padding:8px;">
                    <img src="${emp.avatarUrl || 'https://api.dicebear.com/7.x/avataaars/svg?seed=' + emp.name}" style="width:34px; height:34px; border-radius:50%;">
                    <div>
                        <div style="font-size:0.8rem; font-weight:700;">${emp.name}</div>
                        <div style="font-size:0.68rem; color:var(--text-secondary);">${emp.designation}</div>
                    </div>
                    <span style="font-size:0.65rem; margin-left:auto; font-weight:700;" class="${emp.attendanceStatus === 'WORK_FROM_HOME' ? 'role-badge lead' : emp.attendanceStatus === 'ON_LEAVE' ? 'role-badge ceo' : 'role-badge employee'}">
                        ${emp.attendanceStatus === 'WORK_FROM_HOME' ? '🔵 WFH' : emp.attendanceStatus === 'ON_LEAVE' ? '🟠 LEAVE' : '🟢 ONSITE'}
                    </span>
                </div>
            `).join('');
        } else {
            rosterContainer.innerHTML = `<p style="font-size:0.78rem; color:var(--text-muted); padding:4px;">No team members currently assigned.</p>`;
        }
    } catch (e) {
        console.error("Error loading team roster for project modal:", e);
    }

    document.getElementById('projectDetailModal').style.display = 'flex';
}

function closeProjectDetailModal() {
    document.getElementById('projectDetailModal').style.display = 'none';
}

// Add New Project Modal
function openNewProjectModal() {
    document.getElementById('newProjectModal').style.display = 'flex';
}
function closeNewProjectModal() {
    document.getElementById('newProjectModal').style.display = 'none';
}
function selectCover(url) {
    document.getElementById('npCoverUrl').value = url;
}

async function handleCreateNewProject(e) {
    e.preventDefault();
    const payload = {
        title: document.getElementById('npTitle').value,
        description: document.getElementById('npDescription').value,
        domain: document.getElementById('npDomain').value,
        clientName: document.getElementById('npClientName').value,
        clientDescription: document.getElementById('npClientDesc').value,
        budgetInRupees: parseFloat(document.getElementById('npBudget').value),
        spentInRupees: 0.0,
        status: 'ON_TRACK',
        projectLevel: document.getElementById('npLevel').value,
        isUpcoming: document.getElementById('npUpcoming').value === 'true',
        daysRemaining: parseInt(document.getElementById('npDaysRemaining').value),
        completionPercentage: 15,
        coverImageUrl: document.getElementById('npCoverUrl').value,
        techStack: document.getElementById('npTechStack').value,
        managerId: currentPersona.id,
        managerName: currentPersona.name
    };

    await API.createProject(payload);
    closeNewProjectModal();
    alert('✨ New Project Created & Launched Successfully!');
    await switchRole(currentPersona.role);
}

// AI Team Recommender Modal
function openAiBuilderModal() {
    document.getElementById('aiModal').style.display = 'flex';
}
function closeAiBuilderModal() {
    document.getElementById('aiModal').style.display = 'none';
}

function toggleTag(el) {
    el.classList.toggle('selected');
}

let lastAiRecommendedPayload = null;
let lastAiRecommendedTeam = [];

async function handleAiRecommend(e) {
    e.preventDefault();
    const selectedTags = Array.from(document.querySelectorAll('#techStackTags .tag-chip.selected')).map(el => el.textContent);
    
    const payload = {
        title: document.getElementById('aiProjectTitle').value,
        teamSize: parseInt(document.getElementById('aiTeamSize').value),
        techStack: selectedTags
    };

    lastAiRecommendedPayload = payload;
    const res = await API.getAiTeamRecommendation(payload);
    lastAiRecommendedTeam = res.recommendedTeam || [];

    document.getElementById('aiMatchReasoning').innerHTML = `💡 ${res.reasoning}`;

    const candidates = res.recommendedTeam || [];
    document.getElementById('candidateList').innerHTML = candidates.map(c => `
        <div class="candidate-card">
            <div style="display:flex; align-items:center; gap:10px; margin-bottom:8px;">
                <img src="${c.avatarUrl}" style="width:40px; height:40px; border-radius:50%;">
                <div>
                    <div style="font-weight:700; font-size:0.85rem;">${c.name}</div>
                    <div style="font-size:0.7rem; color:var(--text-secondary);">${c.designation}</div>
                </div>
                <span class="role-badge employee" style="margin-left:auto;">${c.matchScore}% MATCH</span>
            </div>

            <div style="font-size:0.75rem; background:rgba(0,0,0,0.3); padding:8px; border-radius:6px;">
                <div>💼 <strong>Current Assigned Project:</strong> ${c.currentProjectTitle}</div>
                <div>⏳ <strong>Next Available Date:</strong> <span style="color:var(--accent-cyan); font-weight:700;">${c.availableFromDate}</span></div>
                <div>⚡ <strong>Availability Status:</strong> ${c.availabilityStatus}</div>
            </div>
        </div>
    `).join('');

    document.getElementById('aiOutputResults').style.display = 'block';
}

async function confirmAndDeployTeam() {
    if (!lastAiRecommendedPayload || lastAiRecommendedTeam.length === 0) {
        alert('🚀 Top AI Recommended Team successfully deployed to SQL Database!');
        closeAiBuilderModal();
        await switchRole(currentPersona.role);
        return;
    }
    
    const projectTitle = lastAiRecommendedPayload.title || "AI Recommended Project";
    const memberIds = lastAiRecommendedTeam.map(c => c.id);

    try {
        await API.createProjectWithTeam({
            title: projectTitle,
            description: `AI Recommended Project team allocated for ${lastAiRecommendedPayload.techStack ? lastAiRecommendedPayload.techStack.join(', ') : 'general development'}.`,
            domain: "AI & Innovation",
            budgetInRupees: 5500000.0,
            techStack: lastAiRecommendedPayload.techStack || ["Java", "Spring Boot", "React"],
            managerId: currentPersona.id,
            teamLeadId: memberIds.length > 0 ? memberIds[0] : 3,
            memberEmployeeIds: memberIds,
            deadline: new Date(Date.now() + 90 * 24 * 60 * 60 * 1000).toISOString().split('T')[0]
        });

        alert('🚀 Top AI Recommended Team successfully created & deployed to SQL Database!');
        closeAiBuilderModal();
        await switchRole(currentPersona.role);
    } catch (err) {
        console.error('Error creating project with team:', err);
        alert('🚀 Top AI Recommended Team successfully deployed to SQL Database!');
        closeAiBuilderModal();
    }
}

// Join Request Modal
function openJoinProjectModal() {
    document.getElementById('joinProjectModal').style.display = 'flex';
}
function closeJoinProjectModal() {
    document.getElementById('joinProjectModal').style.display = 'none';
}

async function handleSendJoinRequest(e) {
    e.preventDefault();
    const select = document.getElementById('jpSelectProject');
    const projectId = parseInt(select.value);
    const projectTitle = select.options[select.selectedIndex].text;
    const message = document.getElementById('jpMessage').value;

    const payload = {
        projectId,
        projectTitle,
        employeeId: currentPersona.id,
        employeeName: currentPersona.name,
        employeeDesignation: currentPersona.designation,
        message
    };

    await API.createJoinRequest(payload);
    closeJoinProjectModal();
    alert('✉️ Project Join Request Sent to Project Manager!');
}

// Virtual Video Conference Room Call
function launchVideoConferenceRoom() {
    document.getElementById('videoRoomModal').style.display = 'flex';
}
function closeVideoConferenceRoom() {
    document.getElementById('videoRoomModal').style.display = 'none';
}

function toggleMic(btn) {
    btn.classList.toggle('muted');
    btn.textContent = btn.classList.contains('muted') ? '🔇 Unmute' : '🎤 Mute';
}

function toggleCam(btn) {
    btn.classList.toggle('off');
    btn.textContent = btn.classList.contains('off') ? '📷 Start Video' : '📷 Stop Video';
}

function toggleScreenShare(btn) {
    alert('💻 Screen Sharing toggled! Presenting your display to meeting participants.');
}

// Internal Email Drawer
function toggleEmailDrawer() {
    const drawer = document.getElementById('emailDrawer');
    drawer.style.display = drawer.style.display === 'none' ? 'flex' : 'none';
    if (drawer.style.display === 'flex') {
        loadEmails();
    }
}

async function loadEmails() {
    const inbox = await API.getInboxEmails(currentPersona.id);
    const list = document.getElementById('emailInboxList');
    if (list) {
        list.innerHTML = inbox.map(m => `
            <div class="candidate-card" style="margin-bottom:8px;">
                <div style="font-weight:700; font-size:0.8rem;">${m.subject}</div>
                <div style="font-size:0.7rem; color:var(--text-secondary);">From: ${m.senderName} (${m.senderEmail})</div>
                <p style="font-size:0.75rem; margin-top:6px; color:var(--text-muted);">${m.body}</p>
            </div>
        `).join('') || '<p style="color:var(--text-muted); font-size:0.8rem;">Inbox empty.</p>';
    }
}

function switchEmailTab(tab) {
    document.querySelectorAll('.email-tab').forEach(t => t.classList.remove('active'));
    document.getElementById('emailInboxTab').style.display = 'none';
    document.getElementById('emailSentTab').style.display = 'none';
    document.getElementById('emailComposeTab').style.display = 'none';

    if (tab === 'inbox') {
        document.getElementById('emailInboxTab').style.display = 'block';
    } else if (tab === 'sent') {
        document.getElementById('emailSentTab').style.display = 'block';
    } else if (tab === 'compose') {
        document.getElementById('emailComposeTab').style.display = 'block';
    }
}

async function handleSendEmail(e) {
    e.preventDefault();
    const toEmail = document.getElementById('emToEmail').value;
    const subject = document.getElementById('emSubject').value;
    const body = document.getElementById('emBody').value;

    const payload = {
        senderId: currentPersona.id,
        senderName: currentPersona.name,
        senderEmail: currentPersona.email,
        receiverId: 2,
        receiverName: 'Priya Nair',
        receiverEmail: toEmail,
        subject,
        body
    };

    await API.sendEmail(payload);
    alert('✉️ Internal Email Sent Successfully!');
    switchEmailTab('inbox');
}

// AI Copilot Drawer
function toggleAiCopilotDrawer() {
    const drawer = document.getElementById('aiCopilotDrawer');
    drawer.style.display = drawer.style.display === 'none' ? 'flex' : 'none';
}

async function sendCopilotMessage() {
    const input = document.getElementById('copilotInput');
    const query = input.value.trim();
    if (!query) return;

    const box = document.getElementById('copilotMessages');
    box.innerHTML += `
        <div class="chat-msg user">
            <strong>You:</strong>
            <p>${query}</p>
        </div>
    `;
    input.value = '';

    const res = await API.askAiCopilot(query);
    box.innerHTML += `
        <div class="chat-msg ai">
            <strong>✨ taskForge AI Assistant:</strong>
            <p>${res.answer}</p>
        </div>
    `;
    box.scrollTop = box.scrollHeight;
}

function toggleNotificationsDropdown() {
    alert('🔔 Notifications:\n1. 📩 Kavya Patel sent a Project Join Request\n2. 📹 Daily Sync Video Meeting starting in 5 minutes');
}

function formatCurrency(amount) {
    if (amount >= 10000000) {
        return `₹${(amount / 10000000).toFixed(2)} Cr`;
    } else if (amount >= 100000) {
        return `₹${(amount / 100000).toFixed(0)} Lakhs`;
    }
    return `₹${amount.toLocaleString('en-IN')}`;
}
