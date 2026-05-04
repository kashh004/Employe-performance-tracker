package com.sixthsense.ept.data.database

import com.sixthsense.ept.data.entity.*

object DatabaseSeeder {

    fun getEmployees(): List<Employee> = listOf(
        Employee(id = 1, name = "John Doe", employeeId = "EMP001", department = "Engineering", role = "Senior Developer", joiningDate = "2022-03-15", email = "john.doe@sixthsense.com", contact = "9876543210"),
        Employee(id = 2, name = "Sarah Wilson", employeeId = "EMP002", department = "Engineering", role = "Tech Lead", joiningDate = "2021-08-01", email = "sarah.wilson@sixthsense.com", contact = "9876543211"),
        Employee(id = 3, name = "Rahul Sharma", employeeId = "EMP003", department = "Design", role = "UI/UX Designer", joiningDate = "2023-01-10", email = "rahul.sharma@sixthsense.com", contact = "9876543212"),
        Employee(id = 4, name = "Priya Patel", employeeId = "EMP004", department = "Marketing", role = "Marketing Manager", joiningDate = "2022-06-20", email = "priya.patel@sixthsense.com", contact = "9876543213"),
        Employee(id = 5, name = "Michael Chen", employeeId = "EMP005", department = "Engineering", role = "Backend Developer", joiningDate = "2023-04-05", email = "michael.chen@sixthsense.com", contact = "9876543214"),
        Employee(id = 6, name = "Anjali Reddy", employeeId = "EMP006", department = "HR", role = "HR Specialist", joiningDate = "2022-11-18", email = "anjali.reddy@sixthsense.com", contact = "9876543215"),
        Employee(id = 7, name = "David Kim", employeeId = "EMP007", department = "Finance", role = "Financial Analyst", joiningDate = "2023-02-28", email = "david.kim@sixthsense.com", contact = "9876543216"),
        Employee(id = 8, name = "Neha Gupta", employeeId = "EMP008", department = "Design", role = "Graphic Designer", joiningDate = "2022-09-12", email = "neha.gupta@sixthsense.com", contact = "9876543217"),
        Employee(id = 9, name = "Alex Johnson", employeeId = "EMP009", department = "Engineering", role = "DevOps Engineer", joiningDate = "2023-07-01", email = "alex.johnson@sixthsense.com", contact = "9876543218"),
        Employee(id = 10, name = "Kavitha Nair", employeeId = "EMP010", department = "Marketing", role = "Content Strategist", joiningDate = "2023-05-14", email = "kavitha.nair@sixthsense.com", contact = "9876543219"),
        // New employees
        Employee(id = 11, name = "Arjun Mehta", employeeId = "EMP011", department = "Engineering", role = "Frontend Developer", joiningDate = "2023-08-20", email = "arjun.mehta@sixthsense.com", contact = "9876543220"),
        Employee(id = 12, name = "Lisa Wang", employeeId = "EMP012", department = "Design", role = "Product Designer", joiningDate = "2022-12-05", email = "lisa.wang@sixthsense.com", contact = "9876543221"),
        Employee(id = 13, name = "Vikram Singh", employeeId = "EMP013", department = "HR", role = "Recruitment Lead", joiningDate = "2023-03-18", email = "vikram.singh@sixthsense.com", contact = "9876543222"),
        Employee(id = 14, name = "Emily Davis", employeeId = "EMP014", department = "Finance", role = "Senior Accountant", joiningDate = "2022-07-10", email = "emily.davis@sixthsense.com", contact = "9876543223"),
        Employee(id = 15, name = "Rohan Kapoor", employeeId = "EMP015", department = "Engineering", role = "QA Engineer", joiningDate = "2023-09-01", email = "rohan.kapoor@sixthsense.com", contact = "9876543224")
    )

    fun getUsers(): List<User> = listOf(
        User(id = 1, username = "admin", passwordHash = "admin123", role = UserRole.ADMIN, employeeId = null),
        User(id = 2, username = "john.doe", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 1),
        User(id = 3, username = "sarah.wilson", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 2),
        User(id = 4, username = "rahul.sharma", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 3),
        User(id = 5, username = "priya.patel", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 4),
        User(id = 6, username = "michael.chen", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 5),
        User(id = 7, username = "anjali.reddy", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 6),
        User(id = 8, username = "david.kim", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 7),
        User(id = 9, username = "neha.gupta", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 8),
        User(id = 10, username = "alex.johnson", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 9),
        User(id = 11, username = "kavitha.nair", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 10),
        // New users
        User(id = 12, username = "arjun.mehta", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 11),
        User(id = 13, username = "lisa.wang", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 12),
        User(id = 14, username = "vikram.singh", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 13),
        User(id = 15, username = "emily.davis", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 14),
        User(id = 16, username = "rohan.kapoor", passwordHash = "pass123", role = UserRole.EMPLOYEE, employeeId = 15)
    )

    fun getTasks(): List<Task> = listOf(
        Task(employeeId = 1, title = "Build REST API Module", description = "Implement user authentication endpoints with JWT tokens", deadline = "2026-04-15", priority = TaskPriority.HIGH, assignedDate = "2026-03-01", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 1, title = "Code Review Sprint 12", description = "Review pull requests from team members", deadline = "2026-03-28", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-20", status = TaskStatus.PENDING),
        Task(employeeId = 2, title = "Architecture Review", description = "Review and approve microservices architecture proposal", deadline = "2026-04-01", priority = TaskPriority.CRITICAL, assignedDate = "2026-03-10", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 2, title = "Mentor Junior Developers", description = "Weekly mentoring sessions with new hires", deadline = "2026-06-30", priority = TaskPriority.MEDIUM, assignedDate = "2026-01-15", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 3, title = "Dashboard Redesign", description = "Create new wireframes and prototypes for admin dashboard", deadline = "2026-04-10", priority = TaskPriority.HIGH, assignedDate = "2026-03-05", status = TaskStatus.COMPLETED),
        Task(employeeId = 3, title = "Design System Update", description = "Update component library with new brand guidelines", deadline = "2026-04-20", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-15", status = TaskStatus.PENDING),
        Task(employeeId = 4, title = "Q1 Campaign Report", description = "Prepare quarterly marketing performance report", deadline = "2026-03-31", priority = TaskPriority.HIGH, assignedDate = "2026-03-15", status = TaskStatus.COMPLETED),
        Task(employeeId = 4, title = "Social Media Strategy", description = "Plan social media calendar for Q2", deadline = "2026-04-05", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-20", status = TaskStatus.PENDING),
        Task(employeeId = 5, title = "Database Optimization", description = "Optimize slow queries and add indexing", deadline = "2026-04-10", priority = TaskPriority.HIGH, assignedDate = "2026-03-08", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 5, title = "API Documentation", description = "Write Swagger docs for all endpoints", deadline = "2026-04-25", priority = TaskPriority.LOW, assignedDate = "2026-03-18", status = TaskStatus.PENDING),
        Task(employeeId = 6, title = "Employee Satisfaction Survey", description = "Design and distribute annual satisfaction survey", deadline = "2026-04-15", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-01", status = TaskStatus.COMPLETED),
        Task(employeeId = 6, title = "Onboarding Process Revamp", description = "Redesign new employee onboarding workflow", deadline = "2026-05-01", priority = TaskPriority.HIGH, assignedDate = "2026-03-10", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 7, title = "Budget Forecast Q2", description = "Prepare Q2 financial projections", deadline = "2026-04-01", priority = TaskPriority.CRITICAL, assignedDate = "2026-03-01", status = TaskStatus.COMPLETED),
        Task(employeeId = 7, title = "Expense Audit", description = "Review and audit department expenses", deadline = "2026-04-20", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-20", status = TaskStatus.PENDING),
        Task(employeeId = 8, title = "Brand Identity Refresh", description = "Update logo variations and brand materials", deadline = "2026-04-15", priority = TaskPriority.HIGH, assignedDate = "2026-03-05", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 8, title = "Marketing Collaterals", description = "Design brochures and banners for product launch", deadline = "2026-04-30", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-15", status = TaskStatus.PENDING),
        Task(employeeId = 9, title = "CI/CD Pipeline Setup", description = "Set up automated deployment pipeline with GitHub Actions", deadline = "2026-04-05", priority = TaskPriority.CRITICAL, assignedDate = "2026-03-01", status = TaskStatus.COMPLETED),
        Task(employeeId = 9, title = "Infrastructure Monitoring", description = "Set up Grafana dashboards for server monitoring", deadline = "2026-04-15", priority = TaskPriority.HIGH, assignedDate = "2026-03-10", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 10, title = "Blog Content Calendar", description = "Plan and schedule blog posts for next quarter", deadline = "2026-04-01", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-10", status = TaskStatus.COMPLETED),
        Task(employeeId = 10, title = "SEO Optimization", description = "Improve website SEO scores and keyword rankings", deadline = "2026-04-20", priority = TaskPriority.HIGH, assignedDate = "2026-03-18", status = TaskStatus.IN_PROGRESS),
        // New employee tasks
        Task(employeeId = 11, title = "React Dashboard Component", description = "Build reusable chart components for analytics dashboard", deadline = "2026-04-15", priority = TaskPriority.HIGH, assignedDate = "2026-03-10", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 11, title = "Unit Tests for UI", description = "Write unit tests for all frontend components", deadline = "2026-04-25", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-20", status = TaskStatus.PENDING),
        Task(employeeId = 12, title = "Mobile App Wireframes", description = "Create wireframes for mobile version of the app", deadline = "2026-04-12", priority = TaskPriority.HIGH, assignedDate = "2026-03-05", status = TaskStatus.COMPLETED),
        Task(employeeId = 12, title = "User Research Report", description = "Conduct and document user interviews for feature prioritization", deadline = "2026-04-20", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-15", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 13, title = "Campus Hiring Drive", description = "Organize and lead Q2 campus recruitment drive", deadline = "2026-04-30", priority = TaskPriority.HIGH, assignedDate = "2026-03-01", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 13, title = "Update Job Descriptions", description = "Revise JDs for all open engineering positions", deadline = "2026-04-10", priority = TaskPriority.LOW, assignedDate = "2026-03-18", status = TaskStatus.COMPLETED),
        Task(employeeId = 14, title = "Monthly Closing Report", description = "Prepare March financial closing and reconciliation", deadline = "2026-04-05", priority = TaskPriority.CRITICAL, assignedDate = "2026-03-25", status = TaskStatus.PENDING),
        Task(employeeId = 14, title = "Tax Filing Preparation", description = "Compile all tax documents for Q1 filing", deadline = "2026-04-15", priority = TaskPriority.HIGH, assignedDate = "2026-03-10", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 15, title = "Test Automation Framework", description = "Set up Selenium-based automated testing suite", deadline = "2026-04-20", priority = TaskPriority.HIGH, assignedDate = "2026-03-08", status = TaskStatus.IN_PROGRESS),
        Task(employeeId = 15, title = "Regression Test Plan", description = "Create regression test plan for v2.0 release", deadline = "2026-04-10", priority = TaskPriority.MEDIUM, assignedDate = "2026-03-15", status = TaskStatus.COMPLETED)
    )

    fun getPerformanceRecords(): List<Performance> = listOf(
        // Month 1 reviews (January)
        Performance(employeeId = 1, date = "2026-01-15", qualityScore = 4.5f, timelinessScore = 4.0f, attendanceScore = 4.5f, communicationScore = 3.5f, innovationScore = 4.0f, overallRating = 4.0f, remarks = "Strong technical skills, could improve communication in standups"),
        Performance(employeeId = 3, date = "2026-01-20", qualityScore = 4.0f, timelinessScore = 3.5f, attendanceScore = 4.0f, communicationScore = 4.5f, innovationScore = 5.0f, overallRating = 4.0f, remarks = "Creative designs, timeliness needs improvement"),
        Performance(employeeId = 6, date = "2026-01-30", qualityScore = 4.0f, timelinessScore = 4.5f, attendanceScore = 5.0f, communicationScore = 5.0f, innovationScore = 3.5f, overallRating = 4.5f, remarks = "Great people skills and punctuality"),
        Performance(employeeId = 10, date = "2026-01-25", qualityScore = 3.5f, timelinessScore = 4.0f, attendanceScore = 4.5f, communicationScore = 4.5f, innovationScore = 4.0f, overallRating = 4.0f, remarks = "Good content strategy"),
        // Month 2 reviews (February)
        Performance(employeeId = 2, date = "2026-02-01", qualityScore = 5.0f, timelinessScore = 4.5f, attendanceScore = 5.0f, communicationScore = 5.0f, innovationScore = 4.5f, overallRating = 5.0f, remarks = "Outstanding leadership and technical excellence"),
        Performance(employeeId = 4, date = "2026-02-15", qualityScore = 4.0f, timelinessScore = 4.5f, attendanceScore = 4.0f, communicationScore = 5.0f, innovationScore = 4.0f, overallRating = 4.0f, remarks = "Excellent communication and campaign management"),
        Performance(employeeId = 5, date = "2026-02-20", qualityScore = 4.5f, timelinessScore = 3.5f, attendanceScore = 3.5f, communicationScore = 3.0f, innovationScore = 4.0f, overallRating = 3.5f, remarks = "Strong coding skills, attendance could be better"),
        Performance(employeeId = 7, date = "2026-02-10", qualityScore = 5.0f, timelinessScore = 5.0f, attendanceScore = 4.5f, communicationScore = 4.0f, innovationScore = 3.5f, overallRating = 4.5f, remarks = "Extremely accurate and detail-oriented work"),
        Performance(employeeId = 9, date = "2026-02-25", qualityScore = 4.0f, timelinessScore = 4.5f, attendanceScore = 4.0f, communicationScore = 3.5f, innovationScore = 4.5f, overallRating = 4.0f, remarks = "Reliable DevOps work, great automation"),
        // Month 3 reviews (March)
        Performance(employeeId = 1, date = "2026-03-15", qualityScore = 4.5f, timelinessScore = 4.5f, attendanceScore = 5.0f, communicationScore = 4.0f, innovationScore = 4.5f, overallRating = 4.5f, remarks = "Excellent improvement across all areas"),
        Performance(employeeId = 3, date = "2026-03-10", qualityScore = 4.5f, timelinessScore = 4.0f, attendanceScore = 4.5f, communicationScore = 4.5f, innovationScore = 5.0f, overallRating = 4.5f, remarks = "Great progress on meeting deadlines"),
        Performance(employeeId = 8, date = "2026-03-01", qualityScore = 4.5f, timelinessScore = 3.0f, attendanceScore = 4.0f, communicationScore = 4.0f, innovationScore = 5.0f, overallRating = 4.0f, remarks = "Highly creative, needs to work on meeting deadlines"),
        // New employee reviews
        Performance(employeeId = 11, date = "2026-03-05", qualityScore = 4.0f, timelinessScore = 4.0f, attendanceScore = 4.5f, communicationScore = 3.5f, innovationScore = 4.0f, overallRating = 4.0f, remarks = "Good technical ability, proactive learner"),
        Performance(employeeId = 12, date = "2026-02-28", qualityScore = 5.0f, timelinessScore = 4.5f, attendanceScore = 4.0f, communicationScore = 4.5f, innovationScore = 5.0f, overallRating = 4.5f, remarks = "Exceptional design thinking and user empathy"),
        Performance(employeeId = 13, date = "2026-03-12", qualityScore = 4.0f, timelinessScore = 4.0f, attendanceScore = 5.0f, communicationScore = 5.0f, innovationScore = 3.5f, overallRating = 4.0f, remarks = "Strong recruiter, great candidate pipeline"),
        Performance(employeeId = 14, date = "2026-02-18", qualityScore = 5.0f, timelinessScore = 5.0f, attendanceScore = 5.0f, communicationScore = 4.0f, innovationScore = 3.0f, overallRating = 4.5f, remarks = "Meticulous accuracy in all financial work"),
        Performance(employeeId = 15, date = "2026-03-20", qualityScore = 4.0f, timelinessScore = 3.5f, attendanceScore = 4.0f, communicationScore = 3.5f, innovationScore = 4.5f, overallRating = 3.5f, remarks = "Good QA skills, improving automation coverage")
    )

    fun getAttendanceRecords(): List<Attendance> {
        val records = mutableListOf<Attendance>()
        val statuses = listOf(
            AttendanceStatus.PRESENT, AttendanceStatus.PRESENT, AttendanceStatus.PRESENT,
            AttendanceStatus.PRESENT, AttendanceStatus.PRESENT, AttendanceStatus.PRESENT,
            AttendanceStatus.PRESENT, AttendanceStatus.ABSENT, AttendanceStatus.HALF_DAY,
            AttendanceStatus.LEAVE
        )
        for (empId in 1L..15L) {
            for (day in 1..8) {
                val date = "2026-03-${String.format("%02d", day + 15)}"
                val statusIndex = ((empId.toInt() + day) % statuses.size)
                records.add(Attendance(employeeId = empId, date = date, status = statuses[statusIndex]))
            }
        }
        return records
    }

    fun getGoals(): List<Goal> = listOf(
        Goal(employeeId = 1, title = "Complete 5 API Modules", description = "Build and test 5 REST API modules", targetValue = 5f, currentValue = 3f, unit = "modules", deadline = "2026-04-30"),
        Goal(employeeId = 1, title = "Achieve 4.5+ Rating", description = "Maintain above 4.5 average performance rating", targetValue = 4.5f, currentValue = 4.25f, unit = "rating", deadline = "2026-06-30"),
        Goal(employeeId = 2, title = "Mentor 3 Junior Devs", description = "Complete mentoring program for 3 new hires", targetValue = 3f, currentValue = 2f, unit = "mentees", deadline = "2026-05-15"),
        Goal(employeeId = 3, title = "Deliver 8 UI Designs", description = "Complete 8 major UI screen designs", targetValue = 8f, currentValue = 6f, unit = "designs", deadline = "2026-04-30"),
        Goal(employeeId = 4, title = "Run 4 Campaigns", description = "Plan and execute 4 marketing campaigns", targetValue = 4f, currentValue = 2f, unit = "campaigns", deadline = "2026-06-30"),
        Goal(employeeId = 5, title = "Optimize 10 Queries", description = "Identify and optimize slow database queries", targetValue = 10f, currentValue = 4f, unit = "queries", deadline = "2026-04-30"),
        Goal(employeeId = 6, title = "Onboard 5 New Hires", description = "Complete onboarding for 5 new employees", targetValue = 5f, currentValue = 3f, unit = "hires", deadline = "2026-05-30"),
        Goal(employeeId = 7, title = "Complete Q2 Budget", description = "Finalize departmental budgets for Q2", targetValue = 100f, currentValue = 75f, unit = "%", deadline = "2026-04-15"),
        Goal(employeeId = 8, title = "Design 12 Creatives", description = "Deliver 12 marketing creatives for campaigns", targetValue = 12f, currentValue = 7f, unit = "creatives", deadline = "2026-05-31"),
        Goal(employeeId = 9, title = "Setup 3 Pipelines", description = "Create CI/CD pipelines for 3 projects", targetValue = 3f, currentValue = 2f, unit = "pipelines", deadline = "2026-04-20"),
        Goal(employeeId = 10, title = "Publish 15 Blog Posts", description = "Write and publish 15 blog articles", targetValue = 15f, currentValue = 8f, unit = "posts", deadline = "2026-06-30"),
        Goal(employeeId = 11, title = "Build 5 Components", description = "Create 5 reusable React components", targetValue = 5f, currentValue = 2f, unit = "components", deadline = "2026-05-15"),
        Goal(employeeId = 12, title = "Complete 6 Prototypes", description = "Deliver interactive prototypes for 6 features", targetValue = 6f, currentValue = 4f, unit = "prototypes", deadline = "2026-04-30"),
        Goal(employeeId = 13, title = "Hire 8 Candidates", description = "Close 8 open positions across departments", targetValue = 8f, currentValue = 3f, unit = "hires", deadline = "2026-06-30"),
        Goal(employeeId = 14, title = "Audit 4 Departments", description = "Complete financial audit for 4 departments", targetValue = 4f, currentValue = 1f, unit = "audits", deadline = "2026-05-31"),
        Goal(employeeId = 15, title = "Automate 20 Test Cases", description = "Convert 20 manual test cases to automated", targetValue = 20f, currentValue = 12f, unit = "tests", deadline = "2026-04-30")
    )
}
