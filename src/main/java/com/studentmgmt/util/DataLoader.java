package com.studentmgmt.util;

import com.studentmgmt.model.User;
import com.studentmgmt.model.Student;
import com.studentmgmt.model.Attendance;
import com.studentmgmt.model.Result;
import com.studentmgmt.model.Notice;
import com.studentmgmt.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private NoticeRepository noticeRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private Random random = new Random();

    @Override
    public void run(String... args) throws Exception {
        // Only load data if database is empty
        if (userRepository.count() > 0) {
            return;
        }

        loadSampleData();
    }

    private void loadSampleData() {
        // Create users
        createUser("admin", "admin@sms.com", "Admin User", "ADMIN");
        User teacherUser = createUser("teacher1", "teacher1@sms.com", "Dr. John Smith", "TEACHER");
        User studentUser1 = createUser("student1", "student1@sms.com", "Alice Johnson", "STUDENT");
        User studentUser2 = createUser("student2", "student2@sms.com", "Bob Williams", "STUDENT");

        // Create students
        Student student1 = createStudent(studentUser1, "STU001", "10A", "A");
        Student student2 = createStudent(studentUser2, "STU002", "10A", "B");

        // Create attendance records
        createAttendanceRecords(student1);
        createAttendanceRecords(student2);

        // Create results
        createResultRecords(student1);
        createResultRecords(student2);

        // Create notices
        createNotices(teacherUser);
    }

    private User createUser(String username, String email, String fullName, String role) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode("password123"));
        user.setFullName(fullName);
        user.setRole(role);
        user.setPhoneNumber("9876543210");
        user.setAddress("123 Academic Street, Education City");
        user.setIsActive(true);
        return userRepository.save(user);
    }

    private Student createStudent(User user, String rollNumber, String className, String section) {
        Student student = new Student();
        student.setUser(user);
        student.setRollNumber(rollNumber);
        student.setClassName(className);
        student.setSection(section);
        student.setSemester("1");
        student.setGpa(3.5);
        student.setEnrollmentDate(LocalDateTime.now().minusMonths(6));
        return studentRepository.save(student);
    }

    private void createAttendanceRecords(Student student) {
        String[] subjects = {"Mathematics", "Physics", "Chemistry", "English", "Biology"};
        
        for (int i = 0; i < 30; i++) {
            Attendance attendance = new Attendance();
            attendance.setStudent(student);
            attendance.setSubject(subjects[random.nextInt(subjects.length)]);
            attendance.setAttendanceDate(LocalDate.now().minusDays(i));
            attendance.setIsPresent(random.nextInt(100) > 20); // 80% attendance
            attendance.setRemarks(random.nextInt(100) > 80 ? "Late" : null);
            attendanceRepository.save(attendance);
        }
    }

    private void createResultRecords(Student student) {
        String[] subjects = {"Mathematics", "Physics", "Chemistry", "English", "Biology"};
        String[] examTypes = {"Midterm", "Final", "Quiz", "Practical"};
        
        for (String subject : subjects) {
            for (String examType : examTypes) {
                Result result = new Result();
                result.setStudent(student);
                result.setSubject(subject);
                result.setMarksObtained(50.0 + random.nextDouble() * 50);
                result.setTotalMarks(100.0);
                result.setPercentage((result.getMarksObtained() / result.getTotalMarks()) * 100);
                result.setGrade(calculateGrade(result.getPercentage()));
                result.setExamType(examType);
                result.setResultDate(LocalDate.now().minusDays(random.nextInt(60)));
                result.setPublishedDate(LocalDate.now());
                resultRepository.save(result);
            }
        }
    }

    private void createNotices(User postedBy) {
        String[] titles = {
            "Midterm Exams Schedule",
            "Important: Holiday Announcement",
            "Campus Wi-Fi Upgrade Notice",
            "Library Extension Hours",
            "Urgent: Fee Payment Deadline",
            "Student Union Elections",
            "Lab Safety Training Mandatory",
            "New Course Registration Opens"
        };

        String[] contents = {
            "Midterm examinations will commence from next week. Please check the schedule on the portal.",
            "The college will remain closed on the announced holidays. Please plan accordingly.",
            "Campus Wi-Fi network will be upgraded over the weekend. Temporary disconnection expected.",
            "The main library will now remain open till 10 PM during weekdays.",
            "All pending fees must be submitted by the end of this month to avoid late charges.",
            "Student Union elections will be held next month. Nomination forms are available at the office.",
            "All students must complete the mandatory lab safety training before using the laboratory.",
            "Registration for new courses opens tomorrow. Please complete your enrollment process."
        };

        String[] categories = {"ACADEMIC", "GENERAL", "URGENT", "ACADEMIC", "URGENT", "GENERAL", "ACADEMIC", "ACADEMIC"};

        for (int i = 0; i < titles.length; i++) {
            Notice notice = new Notice();
            notice.setTitle(titles[i]);
            notice.setContent(contents[i]);
            notice.setCategory(categories[i]);
            notice.setPostedBy(postedBy);
            notice.setPostedDate(LocalDateTime.now().minusDays(i));
            notice.setExpiryDate(LocalDateTime.now().plusDays(30));
            notice.setIsActive(true);
            notice.setPriority(categories[i].equals("URGENT") ? 1 : (random.nextInt(100) > 50 ? 2 : 3));
            noticeRepository.save(notice);
        }
    }

    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A";
        if (percentage >= 80) return "B";
        if (percentage >= 70) return "C";
        if (percentage >= 60) return "D";
        return "F";
    }
}
