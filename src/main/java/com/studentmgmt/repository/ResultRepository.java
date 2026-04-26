package com.studentmgmt.repository;

import com.studentmgmt.model.Result;
import com.studentmgmt.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByStudent(Student student);
    List<Result> findByStudentAndSubject(Student student, String subject);
    List<Result> findByExamType(String examType);
    List<Result> findByGrade(String grade);
}
