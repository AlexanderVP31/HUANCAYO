package com.municipalidad.huancayo.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String clase; // Ejemplo: "A", "B"

    @Column(nullable = false)
    private String categoria; // Ejemplo: "I", "IIa", "IIb", "IIIa", "IIIb", "IIIc"

    @Column(columnDefinition = "TEXT")
    private String descripcion; // Descripción detallada de la categoría
    @CreationTimestamp
    private LocalDateTime dateCreated;
    @UpdateTimestamp
    private LocalDateTime dateUpdated;
}
