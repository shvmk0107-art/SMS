package com.studentmgmt.repository;

import com.studentmgmt.model.Notice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {
    List<Notice> findByIsActiveTrue();
    List<Notice> findByCategory(String category);
    List<Notice> findByIsActiveTrueOrderByPostedDateDesc();
    List<Notice> findByCategoryAndIsActiveTrue(String category);
}
