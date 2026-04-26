// Dashboard JavaScript
const API_URL = 'http://localhost:8080/api';
let currentUser = null;
let currentStudentId = null;

// Initialize on page load
window.addEventListener('load', async function() {
    // Check authentication
    const token = localStorage.getItem('token');
    if (!token) {
        window.location.href = '/';
        return;
    }

    currentUser = {
        userId: localStorage.getItem('userId'),
        username: localStorage.getItem('username'),
        userRole: localStorage.getItem('userRole')
    };

    // Display user info
    document.getElementById('userDisplay').textContent = `Welcome, ${currentUser.username}`;

    // Setup menu navigation
    setupMenuNavigation();

    // Load dashboard data
    loadDashboardData();
});

// Setup menu navigation
function setupMenuNavigation() {
    const menuItems = document.querySelectorAll('.menu-item, [data-section]');
    menuItems.forEach(item => {
        item.addEventListener('click', function(e) {
            // Prevent default if it's a link
            if (this.tagName === 'A') {
                e.preventDefault();
            }

            const section = this.getAttribute('data-section');
            if (section) {
                showSection(section);
            }
        });
    });
}

// Show specific section
function showSection(sectionId) {
    // Hide all sections
    document.querySelectorAll('.content-section').forEach(section => {
        section.classList.remove('active');
    });

    // Remove active class from all menu items
    document.querySelectorAll('.menu-item').forEach(item => {
        item.classList.remove('active');
    });

    // Show selected section
    const section = document.getElementById(sectionId);
    if (section) {
        section.classList.add('active');
    }

    // Mark menu item as active
    document.querySelectorAll(`[data-section="${sectionId}"]`).forEach(item => {
        item.classList.add('active');
    });

    // Load section data
    loadSectionData(sectionId);
}

// Load dashboard data
async function loadDashboardData() {
    try {
        // Get student info
        const studentResponse = await fetch(`${API_URL}/students/user/${currentUser.userId}`);
        if (studentResponse.ok) {
            const student = await studentResponse.json();
            if (student && student.id) {
                currentStudentId = student.id;
                loadStudentStats();
            }
        }
    } catch (error) {
        console.error('Error loading dashboard:', error);
    }
}

// Load student statistics
async function loadStudentStats() {
    try {
        // Load attendance percentage
        const attendanceResponse = await fetch(`${API_URL}/attendance/percentage/${currentStudentId}`);
        if (attendanceResponse.ok) {
            const percentage = await attendanceResponse.json();
            document.getElementById('attendanceStats').textContent = percentage.toFixed(1) + '%';
        }

        // Load average marks
        const averageResponse = await fetch(`${API_URL}/results/average/${currentStudentId}`);
        if (averageResponse.ok) {
            const average = await averageResponse.json();
            document.getElementById('gradeStats').textContent = average.toFixed(1) + '%';
        }

        // Load results for subject count
        const resultsResponse = await fetch(`${API_URL}/results/student/${currentStudentId}`);
        if (resultsResponse.ok) {
            const results = await resultsResponse.json();
            const subjectSet = new Set(results.map(r => r.subject));
            document.getElementById('subjectStats').textContent = subjectSet.size;

            // Load recent results
            loadRecentResults(results);
        }

        // Load notices count
        const noticesResponse = await fetch(`${API_URL}/notices`);
        if (noticesResponse.ok) {
            const notices = await noticesResponse.json();
            document.getElementById('noticeStats').textContent = notices.length;
        }
    } catch (error) {
        console.error('Error loading stats:', error);
    }
}

// Load recent results
function loadRecentResults(results) {
    const tableBody = document.getElementById('recentResultsTable');
    tableBody.innerHTML = '';

    if (results.length === 0) {
        tableBody.innerHTML = '<tr><td colspan="4" class="text-center">No results available</td></tr>';
        return;
    }

    // Show last 5 results
    results.slice(0, 5).forEach(result => {
        const row = document.createElement('tr');
        const statusBadgeClass = result.percentage >= 60 ? 'badge-success' : 'badge-danger';
        const statusText = result.percentage >= 60 ? 'Pass' : 'Fail';

        row.innerHTML = `
            <td>${result.subject}</td>
            <td>${result.marksObtained.toFixed(1)}/${result.totalMarks}</td>
            <td>${result.grade}</td>
            <td><span class="badge ${statusBadgeClass}">${statusText}</span></td>
        `;
        tableBody.appendChild(row);
    });
}

// Load section specific data
async function loadSectionData(sectionId) {
    switch(sectionId) {
        case 'attendance':
            loadAttendanceData();
            break;
        case 'results':
            loadResultsData();
            break;
        case 'notices':
            loadNoticesData();
            break;
        case 'profile':
            loadProfileData();
            break;
    }
}

// Load attendance data
async function loadAttendanceData() {
    try {
        if (!currentStudentId) return;

        const response = await fetch(`${API_URL}/attendance/student/${currentStudentId}`);
        if (response.ok) {
            const records = await response.json();
            const tableBody = document.getElementById('attendanceTable');
            tableBody.innerHTML = '';

            if (records.length === 0) {
                tableBody.innerHTML = '<tr><td colspan="4" class="text-center">No attendance records</td></tr>';
                return;
            }

            records.forEach(record => {
                const row = document.createElement('tr');
                const statusBadge = record.isPresent 
                    ? '<span class="badge badge-success">Present</span>'
                    : '<span class="badge badge-danger">Absent</span>';

                row.innerHTML = `
                    <td>${formatDate(record.attendanceDate)}</td>
                    <td>${record.subject}</td>
                    <td>${statusBadge}</td>
                    <td>${record.remarks || '-'}</td>
                `;
                tableBody.appendChild(row);
            });

            // Update attendance percentage
            const percentageResponse = await fetch(`${API_URL}/attendance/percentage/${currentStudentId}`);
            if (percentageResponse.ok) {
                const percentage = await percentageResponse.json();
                document.getElementById('attendancePercentage').style.width = percentage + '%';
                document.getElementById('attendancePercentageText').textContent = percentage.toFixed(1) + '%';
            }
        }
    } catch (error) {
        console.error('Error loading attendance:', error);
    }
}

// Load results data
async function loadResultsData() {
    try {
        if (!currentStudentId) return;

        const response = await fetch(`${API_URL}/results/student/${currentStudentId}`);
        if (response.ok) {
            const results = await response.json();
            const tableBody = document.getElementById('resultsTable');
            tableBody.innerHTML = '';

            if (results.length === 0) {
                tableBody.innerHTML = '<tr><td colspan="6" class="text-center">No results available</td></tr>';
                return;
            }

            results.forEach(result => {
                const row = document.createElement('tr');
                const statusBadgeClass = result.percentage >= 60 ? 'badge-success' : 'badge-danger';

                row.innerHTML = `
                    <td>${result.subject}</td>
                    <td>${result.examType}</td>
                    <td>${result.marksObtained.toFixed(1)}/${result.totalMarks}</td>
                    <td><strong>${result.grade}</strong></td>
                    <td>${result.percentage.toFixed(1)}%</td>
                    <td>${formatDate(result.publishedDate)}</td>
                `;
                tableBody.appendChild(row);
            });
        }
    } catch (error) {
        console.error('Error loading results:', error);
    }
}

// Load notices data
async function loadNoticesData() {
    try {
        const response = await fetch(`${API_URL}/notices`);
        if (response.ok) {
            const notices = await response.json();
            const container = document.getElementById('noticesContainer');
            container.innerHTML = '';

            if (notices.length === 0) {
                container.innerHTML = '<p class="text-center">No notices available</p>';
                return;
            }

            notices.forEach(notice => {
                const noticeEl = document.createElement('div');
                noticeEl.className = `notice-card ${notice.category.toLowerCase()}`;

                noticeEl.innerHTML = `
                    <div class="notice-header">
                        <h3 class="notice-title">${notice.title}</h3>
                        <span class="notice-category">${notice.category}</span>
                    </div>
                    <p class="notice-content">${notice.content}</p>
                    <span class="notice-date">${formatDate(notice.postedDate)}</span>
                `;

                container.appendChild(noticeEl);
            });
        }
    } catch (error) {
        console.error('Error loading notices:', error);
    }
}

// Load profile data
async function loadProfileData() {
    try {
        if (!currentUser) return;

        // For now, display from localStorage
        document.getElementById('profileUsername').textContent = currentUser.username;
        document.getElementById('profileRole').textContent = currentUser.userRole;

        // TODO: Fetch full user details from API
    } catch (error) {
        console.error('Error loading profile:', error);
    }
}

// Logout function
function logout() {
    localStorage.removeItem('token');
    localStorage.removeItem('userId');
    localStorage.removeItem('userRole');
    localStorage.removeItem('username');
    window.location.href = '/';
}

// Helper functions
function formatDate(dateString) {
    if (!dateString) return '-';
    try {
        const date = new Date(dateString);
        return date.toLocaleDateString('en-US', { 
            year: 'numeric', 
            month: 'short', 
            day: 'numeric' 
        });
    } catch (error) {
        return dateString;
    }
}

// Setup notification center
function setupNotifications() {
    // TODO: Implement real-time notifications
}

// Setup responsive menu toggle for mobile
function setupMobileMenu() {
    const navbar = document.querySelector('.navbar');
    const sidebar = document.querySelector('.sidebar');
    
    // Add responsive behavior if needed
}
