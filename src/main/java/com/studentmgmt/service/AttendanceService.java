package com.studentmgmt.service;

import com.studentmgmt.model.Attendance;
import com.studentmgmt.model.Student;
import com.studentmgmt.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.lang.NonNull;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {
    @Autowired
    private AttendanceRepository attendanceRepository;

    public @NonNull Attendance markAttendance(@NonNull Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    public List<Attendance> getAttendanceByStudent(Student student) {
        return attendanceRepository.findByStudent(student);
    }

    public List<Attendance> getAttendanceByStudentAndSubject(Student student, String subject) {
        return attendanceRepository.findByStudentAndSubject(student, subject);
    }

    public List<Attendance> getAttendanceByDateRange(LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByAttendanceDateBetween(startDate, endDate);
    }

    public List<Attendance> getStudentAttendanceByDateRange(Student student, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByStudentAndAttendanceDateBetween(student, startDate, endDate);
    }

    public double getAttendancePercentage(Student student) {
        List<Attendance> allRecords = attendanceRepository.findByStudent(student);
        long presentCount = attendanceRepository.countByStudentAndIsPresentTrue(student);
        if (allRecords.isEmpty()) return 0;
        return (presentCount * 100.0) / allRecords.size();
    }

    public Optional<Attendance> getAttendanceById(Long id) {
        return attendanceRepository.findById(id);
    }

    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(Long.valueOf(id));
    }
}
