package com.studentmgmt.service;

import com.studentmgmt.model.Result;
import com.studentmgmt.model.Student;
import com.studentmgmt.repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ResultService {
    @Autowired
    private ResultRepository resultRepository;

    public Result publishResult(Result result) {
        result.setPercentage((result.getMarksObtained() / result.getTotalMarks()) * 100);
        result.setGrade(calculateGrade(result.getPercentage()));
        result.setPublishedDate(LocalDate.now());
        return resultRepository.save(result);
    }

    public List<Result> getResultsByStudent(Student student) {
        return resultRepository.findByStudent(student);
    }

    public List<Result> getResultsByStudentAndSubject(Student student, String subject) {
        return resultRepository.findByStudentAndSubject(student, subject);
    }

    public List<Result> getResultsByExamType(String examType) {
        return resultRepository.findByExamType(examType);
    }

    public List<Result> getResultsByGrade(String grade) {
        return resultRepository.findByGrade(grade);
    }

    public Optional<Result> getResultById(Long id) {
        return resultRepository.findById(id);
    }

    public Result updateResult(Result result) {
        return resultRepository.save(result);
    }

    public void deleteResult(Long id) {
        resultRepository.deleteById(id);
    }

    private String calculateGrade(double percentage) {
        if (percentage >= 90) return "A";
        if (percentage >= 80) return "B";
        if (percentage >= 70) return "C";
        if (percentage >= 60) return "D";
        return "F";
    }

    public Double getAverageMarks(Student student) {
        List<Result> results = resultRepository.findByStudent(student);
        if (results.isEmpty()) return 0.0;
        return results.stream()
                .mapToDouble(Result::getPercentage)
                .average()
                .orElse(0.0);
    }
}
