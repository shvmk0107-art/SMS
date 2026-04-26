package com.studentmgmt.controller;

import com.studentmgmt.model.Result;
import com.studentmgmt.model.Student;
import com.studentmgmt.service.ResultService;
import com.studentmgmt.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "*")
public class ResultController {
    @Autowired
    private ResultService resultService;

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<Result> publishResult(@RequestBody Result result) {
        return ResponseEntity.ok(resultService.publishResult(result));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Result>> getResultsByStudent(@PathVariable Long studentId) {
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isPresent()) {
            return ResponseEntity.ok(resultService.getResultsByStudent(student.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/student/{studentId}/subject/{subject}")
    public ResponseEntity<List<Result>> getResultsByStudentAndSubject(
            @PathVariable Long studentId,
            @PathVariable String subject) {
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isPresent()) {
            return ResponseEntity.ok(resultService.getResultsByStudentAndSubject(student.get(), subject));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/exam-type/{examType}")
    public ResponseEntity<List<Result>> getResultsByExamType(@PathVariable String examType) {
        return ResponseEntity.ok(resultService.getResultsByExamType(examType));
    }

    @GetMapping("/grade/{grade}")
    public ResponseEntity<List<Result>> getResultsByGrade(@PathVariable String grade) {
        return ResponseEntity.ok(resultService.getResultsByGrade(grade));
    }

    @GetMapping("/average/{studentId}")
    public ResponseEntity<Double> getAverageMarks(@PathVariable Long studentId) {
        Optional<Student> student = studentService.getStudentById(studentId);
        if (student.isPresent()) {
            return ResponseEntity.ok(resultService.getAverageMarks(student.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Result>> getResultById(@PathVariable Long id) {
        return ResponseEntity.ok(resultService.getResultById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Result> updateResult(@PathVariable Long id, @RequestBody Result result) {
        result.setId(id);
        return ResponseEntity.ok(resultService.updateResult(result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteResult(@PathVariable Long id) {
        resultService.deleteResult(id);
        return ResponseEntity.ok("Result deleted successfully");
    }
}
