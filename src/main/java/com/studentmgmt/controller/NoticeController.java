package com.studentmgmt.controller;

import com.studentmgmt.model.Notice;
import com.studentmgmt.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notices")
@CrossOrigin(origins = "*")
public class NoticeController {
    @Autowired
    private NoticeService noticeService;

    @PostMapping
    public ResponseEntity<Notice> postNotice(@RequestBody Notice notice) {
        return ResponseEntity.ok(noticeService.postNotice(notice));
    }

    @GetMapping
    public ResponseEntity<List<Notice>> getAllActiveNotices() {
        return ResponseEntity.ok(noticeService.getAllActiveNotices());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Notice>> getNoticesByCategory(@PathVariable String category) {
        return ResponseEntity.ok(noticeService.getNoticesByCategory(category));
    }

    @GetMapping("/urgent")
    public ResponseEntity<List<Notice>> getUrgentNotices() {
        return ResponseEntity.ok(noticeService.getUrgentNotices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Notice>> getNoticeById(@PathVariable Long id) {
        return ResponseEntity.ok(noticeService.getNoticeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Notice> updateNotice(@PathVariable Long id, @RequestBody Notice notice) {
        notice.setId(id);
        return ResponseEntity.ok(noticeService.updateNotice(notice));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNotice(@PathVariable Long id) {
        noticeService.deleteNotice(id);
        return ResponseEntity.ok("Notice deleted successfully");
    }
}
