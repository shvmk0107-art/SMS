package com.studentmgmt.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "results")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @NotBlank(message = "Subject is required")
    private String subject;

    @NotNull(message = "Marks obtained is required")
    @DecimalMin(value = "0.0", message = "Marks should be between 0 and 100")
    @DecimalMax(value = "100.0", message = "Marks should be between 0 and 100")
    private Double marksObtained;

    @NotNull(message = "Total marks is required")
    private Double totalMarks;

    private Double percentage;
    private String grade; // A, B, C, D, F
    private LocalDate resultDate;
    private String examType; // Midterm, Final, Quiz, etc.
    private LocalDate publishedDate;
}
