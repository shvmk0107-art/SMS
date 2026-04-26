# Quick Start Guide

Get up and running with the Student Management System in just a few minutes!

## Prerequisites
- Java 17+ installed
- Maven 3.6.0+ installed
- Git (optional)

## Step 1: Navigate to Project Directory
```bash
cd c:\Users\Sahil\StudentManagement
```

## Step 2: Build the Project
```bash
mvn clean install
```

This will download all dependencies and compile the project.

## Step 3: Run the Application
```bash
mvn spring-boot:run
```

Or alternatively:
```bash
mvn clean package
java -jar target/student-management-system-1.0.0.jar
```

You should see Spring Boot starting with messages indicating the application is running on port 8080.

## Step 4: Open in Browser
Navigate to:
```
http://localhost:8080
```

## Test Credentials

The system comes pre-loaded with sample data for testing. Use these credentials:

### Admin Account
- **Username**: admin
- **Password**: password123
- **Role**: Admin

### Teacher Account
- **Username**: teacher1
- **Password**: password123
- **Role**: Teacher

### Student Account
- **Username**: student1
- **Password**: password123
- **Role**: Student

## What to Explore

After logging in, you can:

1. **Dashboard** - View your attendance percentage, average grades, and recent results
2. **Attendance** - View your attendance records with percentage calculation
3. **Results** - Check your exam results and grades
4. **Notices** - Read important academic announcements
5. **Profile** - View your personal information

## Features to Test

### For Students:
- View personal dashboard with statistics
- Check attendance percentage
- Review exam results
- Read important notices
- Update profile

### For Teachers/Admins:
- Post announcements
- Mark student attendance
- Publish exam results
- Manage student information

## Sample Data

The system comes with pre-loaded sample data including:
- 2 sample students with student records
- 30+ attendance records per student
- 20+ exam results per student
- 8 notices with different categories

All sample data is automatically created on first run.

## Database Access

You can access the embedded H2 database at:
```
http://localhost:8080/h2-console
```

**Connection Details:**
- JDBC URL: jdbc:h2:mem:testdb
- Username: sa
- Password: (leave empty)

## Stopping the Application

Press `Ctrl + C` in your terminal to stop the application.

## Troubleshooting

### Port 8080 Already in Use
Edit `src/main/resources/application.properties` and change:
```properties
server.port=8081
```

### Maven Build Fails
Ensure you have the correct Java version:
```bash
java -version
```

Should show Java 17+

### Application Doesn't Start
Check if all dependencies are downloaded:
```bash
mvn dependency:resolve
```

## Next Steps

1. Register a new account through the registration panel
2. Explore the API endpoints with tools like Postman
3. Customize the styling in `src/main/resources/static/css/`
4. Add more features as per requirements
5. Deploy to a production server

## API Testing

You can test the API endpoints using curl or Postman:

### Register User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "newstudent",
    "email": "student@example.com",
    "fullName": "New Student",
    "password": "password123",
    "role": "STUDENT"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "student1",
    "password": "password123"
  }'
```

## Help & Support

- Check the README.md for detailed documentation
- Review API endpoints in README.md
- Check logs in console for error messages
- H2 console for database inspection

## Performance Tips

- The system uses H2 in-memory database for development
- For production, configure MySQL database in application.properties
- Enable query logging for debugging: `spring.jpa.show-sql=true`

---

Happy coding! 🎓
