package com.infy.progress.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "module_completions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModuleCompletion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long completionId;

    @Column(nullable = false)
    private Long enrollmentId;

    @Column(nullable = false)
    private Long moduleId;

    @Column(nullable = false)
    private Boolean completed;

    private LocalDate completedDate;
}
