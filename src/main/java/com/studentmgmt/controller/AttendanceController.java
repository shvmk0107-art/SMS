package com.studentmgmt.controller;

import com.studentmgmt.model.Attendance;
import com.studentmgmt.model.Student;
import com.studentmgmt.service.AttendanceService;
import com.studentmgmt.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {
    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Attendance> markAttendance(@RequestBody Attendance attendance) {
        return ResponseEntity.ok(attendanceService.markAttendance(attendance));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Attendance>> getAttendanceByStudent(@PathVariable Long studentId) {
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isPresent()) {
            return ResponseEntity.ok(attendanceService.getAttendanceByStudent(student.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/student/{studentId}/subject/{subject}")
    public ResponseEntity<List<Attendance>> getAttendanceByStudentAndSubject(
            @PathVariable Long studentId,
            @PathVariable String subject) {
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isPresent()) {
            return ResponseEntity.ok(attendanceService.getAttendanceByStudentAndSubject(student.get(), subject));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/percentage/{studentId}")
    public ResponseEntity<Double> getAttendancePercentage(@PathVariable Long studentId) {
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isPresent()) {
            return ResponseEntity.ok(attendanceService.getAttendancePercentage(student.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Attendance>> getAttendanceById(@PathVariable Long id) {
        return ResponseEntity.ok(attendanceService.getAttendanceById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return ResponseEntity.ok("Attendance record deleted successfully");
    }
}
