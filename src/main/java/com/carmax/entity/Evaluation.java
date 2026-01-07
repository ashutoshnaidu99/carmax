package com.carmax.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "evaluations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Evaluation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User seller;

    @ManyToOne
    private User dealer;

    @ManyToOne
    private Car car;

    private LocalDateTime evaluationDate;

    @Enumerated(EnumType.STRING)
    private EvaluationType evaluationType;

    @Enumerated(EnumType.STRING)
    private EvaluationStatus status;
}
