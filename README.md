# Student Management System

A professional web-based Student Management System built with Spring Boot, Java, and modern frontend technologies. This system helps manage academic notices, attendance tracking, results/grades, and overall student information.

## Badges

![Java](https://img.shields.io/badge/Java-17+-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-brightgreen)
![Maven](https://img.shields.io/badge/Maven-3.6.0+-orange)
![H2 Database](https://img.shields.io/badge/H2-Database-lightgrey)
![JWT](https://img.shields.io/badge/JWT-Authentication-yellow)

## Features

- **User Authentication**
  - Secure registration and login
  - JWT token-based authentication
  - Role-based access control (Student, Teacher, Admin)

- **Academic Management**
  - Course and subject tracking
  - Grades and results management
  - Automatic grade calculation

- **Attendance Tracking**
  - Real-time attendance marking
  - Attendance percentage calculation
  - Subject-wise attendance reports

- **Results & Performance**
  - Exam results management
  - GPA and average calculation
  - Grade distribution analysis

- **Notices & Announcements**
  - Important academic announcements
  - Categorized notices (Academic, General, Urgent)
  - Priority-based notice management

- **Professional UI**
  - Responsive design
  - Modern gradient-based styling
  - Intuitive dashboard
  - Mobile-friendly interface

## Technologies Used

### Backend
- **Java 17+**
- **Spring Boot 3.1.0**
- **Spring Data JPA**
- **Spring Security**
- **JWT (JSON Web Token)**
- **H2 Database** (Development)
- **MySQL** (Production ready)

### Frontend
- **HTML5**
- **CSS3** (with gradients and animations)
- **JavaScript (ES6+)**
- **Responsive Design**
- **Font Awesome Icons**

## Project Structure

```
StudentManagement/
├── src/
│   ├── main/
│   │   ├── java/com/studentmgmt/
│   │   │   ├── StudentManagementApplication.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── StudentController.java
│   │   │   │   ├── AttendanceController.java
│   │   │   │   ├── ResultController.java
│   │   │   │   └── NoticeController.java
│   │   │   ├── service/
│   │   │   │   ├── AuthService.java
│   │   │   │   ├── StudentService.java
│   │   │   │   ├── AttendanceService.java
│   │   │   │   ├── ResultService.java
│   │   │   │   └── NoticeService.java
│   │   │   ├── model/
│   │   │   │   ├── User.java
│   │   │   │   ├── Student.java
│   │   │   │   ├── Attendance.java
│   │   │   │   ├── Result.java
│   │   │   │   └── Notice.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── StudentRepository.java
│   │   │   │   ├── AttendanceRepository.java
│   │   │   │   ├── ResultRepository.java
│   │   │   │   └── NoticeRepository.java
│   │   │   ├── dto/
│   │   │   │   ├── RegisterRequest.java
│   │   │   │   ├── LoginRequest.java
│   │   │   │   └── AuthResponse.java
│   │   │   └── security/
│   │   │       └── JwtTokenProvider.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       │   ├── index.html
│   │       │   ├── dashboard.html
│   │       │   ├── css/
│   │       │   │   ├── style.css
│   │       │   │   └── dashboard.css
│   │       │   └── js/
│   │       │       └── dashboard.js
│   │       └── templates/
├── pom.xml
└── README.md
```

## Architecture

The application follows a layered architecture pattern:

- **Controller Layer**: RESTful controllers handle HTTP requests and responses, mapping to API endpoints defined in the controllers.
- **Service Layer**: Business logic is encapsulated in service classes, processing data and interacting with repositories.
- **Repository Layer**: Data access layer using Spring Data JPA for database operations.
- **Model Layer**: JPA entities represent database tables, DTOs for data transfer.
- **Security Layer**: JWT-based authentication and authorization, with role-based access control.
- **Frontend Layer**: Static HTML, CSS, and JavaScript files served from the resources directory.

## Versions

### Version 1.0.0
- Initial release with core features: user authentication, student management, attendance tracking, results management, and notice board.
- Backend built with Spring Boot 3.3.5, Java 17, and Maven for dependency management.
- Database support for H2 (development) and MySQL (production).
- Frontend using vanilla HTML5, CSS3, and JavaScript ES6+.
- Security implemented with JWT tokens and Spring Security.

## Installation & Setup

### Prerequisites
- Java 17 or higher
- Maven 3.6.0 or higher
- Git

### Steps

1. **Clone the Repository**
```bash
cd c:\Users\Sahil\StudentManagement
```

2. **Install Dependencies**
```bash
mvn clean install
```

3. **Run the Application**
```bash
mvn spring-boot:run
```

Or you can build and run the JAR:
```bash
mvn clean package
java -jar target/student-management-system-1.0.0.jar
```

4. **Access the Application**
Open your browser and navigate to:
```
http://localhost:8080
```

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login

### Students
- `GET /api/students` - Get all students
- `POST /api/students` - Create new student
- `GET /api/students/{id}` - Get student by ID
- `PUT /api/students/{id}` - Update student
- `DELETE /api/students/{id}` - Delete student

### Attendance
- `POST /api/attendance` - Mark attendance
- `GET /api/attendance/student/{studentId}` - Get student attendance
- `GET /api/attendance/percentage/{studentId}` - Get attendance percentage

### Results
- `POST /api/results` - Publish result
- `GET /api/results/student/{studentId}` - Get student results
- `GET /api/results/average/{studentId}` - Get average marks

### Notices
- `GET /api/notices` - Get all active notices
- `POST /api/notices` - Post new notice
- `GET /api/notices/category/{category}` - Get notices by category
- `GET /api/notices/urgent` - Get urgent notices

## Default Configuration

### Database
- **URL**: jdbc:h2:mem:testdb
- **Username**: sa
- **Password**: (empty)
- **H2 Console**: http://localhost:8080/h2-console

### JWT Secret
The JWT secret key is configured in `application.properties`. For production, use a strong, secure key.

## User Roles

1. **Student**
   - View own attendance, results, and notices
   - Access dashboard and profile

2. **Teacher**
   - Mark attendance
   - Publish results
   - Post notices

3. **Admin**
   - Full system access
   - Manage all users, students, and data

## Sample Test Data

You can register new users through the registration panel or create sample data using the H2 console:

1. Navigate to: http://localhost:8080/h2-console
2. Connect with default credentials
3. Create sample data using SQL

## Security Features

- **Password Encryption**: Using BCryptPasswordEncoder
- **JWT Authentication**: Token-based secure API access
- **CORS Configuration**: Enabled for API access
- **Input Validation**: Using Jakarta Validation annotations
- **Role-Based Access**: User role management

## Performance Optimizations

- JPA query optimization with custom repositories
- Lazy loading for relationships
- Connection pooling for database
- Caching opportunities for frequently accessed data

## Future Enhancements

- Real-time notifications
- Advanced analytics and reporting
- Payment gateway integration for fees
- Mobile application
- Online examination system
- Timetable management
- Document management system

## Troubleshooting

### Port Already in Use
If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### CORS Issues
Ensure the frontend URL is allowed in CORS configuration. Currently set to allow all origins (`*`).

### Database Connection Issues
Check H2 console at `http://localhost:8080/h2-console` to verify database connectivity.

## Contributing

Feel free to fork this project and submit pull requests for any improvements.

## License

This project is licensed under the MIT License.

## Support

For support, issues, or feature requests, please create an issue in the repository.

---

**Built with ❤️ using Spring Boot and Modern Web Technologies**
