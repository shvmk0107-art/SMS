package com.studentmgmt.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "notices")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Content is required")
    @Column(columnDefinition = "TEXT")
    private String content;

    @NotBlank(message = "Category is required")
    private String category; // ACADEMIC, GENERAL, URGENT

    @ManyToOne
    @JoinColumn(name = "posted_by")
    private User postedBy;

    private LocalDateTime postedDate;
    private LocalDateTime expiryDate;
    private Boolean isActive;
    private Integer priority; // 1=High, 2=Medium, 3=Low

    @PrePersist
    protected void onCreate() {
        postedDate = LocalDateTime.now();
        isActive = true;
    }
}
