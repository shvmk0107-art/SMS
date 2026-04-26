package com.studentmgmt.service;

import com.studentmgmt.model.Notice;
import com.studentmgmt.repository.NoticeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NoticeService {
    @Autowired
    private NoticeRepository noticeRepository;

    public Notice postNotice(Notice notice) {
        notice.setPostedDate(LocalDateTime.now());
        notice.setIsActive(true);
        return noticeRepository.save(notice);
    }

    public List<Notice> getAllActiveNotices() {
        return noticeRepository.findByIsActiveTrueOrderByPostedDateDesc();
    }

    public List<Notice> getNoticesByCategory(String category) {
        return noticeRepository.findByCategoryAndIsActiveTrue(category);
    }

    public Optional<Notice> getNoticeById(Long id) {
        return noticeRepository.findById(id);
    }

    public Notice updateNotice(Notice notice) {
        return noticeRepository.save(notice);
    }

    public void deleteNotice(Long id) {
        Notice notice = noticeRepository.findById(id).orElse(null);
        if (notice != null) {
            notice.setIsActive(false);
            noticeRepository.save(notice);
        }
    }

    public List<Notice> getUrgentNotices() {
        List<Notice> notices = noticeRepository.findByIsActiveTrueOrderByPostedDateDesc();
        return notices.stream()
                .filter(n -> n.getPriority() != null && n.getPriority() == 1)
                .toList();
    }

    public void expireOldNotices() {
        LocalDateTime now = LocalDateTime.now();
        List<Notice> notices = noticeRepository.findByIsActiveTrue();
        for (Notice notice : notices) {
            if (notice.getExpiryDate() != null && notice.getExpiryDate().isBefore(now)) {
                notice.setIsActive(false);
                noticeRepository.save(notice);
            }
        }
    }
}
