package com.municipalidad.huancayo.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "licenses")
@Data
@NoArgsConstructor
public class LicenseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String licenseNumber;
    private LocalDate expeditionDate;
    private LocalDate revalidationDate;
    private String expedientNumber;
    private String restrictions;
    private String primigenousNumber;
    private String serv;
    private String urlImage;

    @CreationTimestamp
    private LocalDateTime dateCreated;

    @UpdateTimestamp
    private LocalDateTime dateUpdated;

    @OneToOne
    private CustomerEntity customerEntity;
    @ManyToOne
    private CategoryEntity categoryEntity;

    /*@OneToOne
    private UserEntity userEntity;*/

    @ManyToOne
    private UserEntity userEntity;


}

