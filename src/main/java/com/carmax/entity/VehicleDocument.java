package com.carmax.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vehicle_documents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleDocument extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Car car;

    @Enumerated(EnumType.STRING)
    private DocumentType documentType;

    private String documentUrl;
}
