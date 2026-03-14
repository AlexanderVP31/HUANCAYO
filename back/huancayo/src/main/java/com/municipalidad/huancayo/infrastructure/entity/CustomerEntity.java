package com.municipalidad.huancayo.infrastructure.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
public class CustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String firstName;
    private String lastName;
    private String address;
    private String cellphone;
    private String documentType;

    @Column(unique = true)
    private String documentNumber;

    private LocalDate dateOfBirth;
    private String bloodGroup;
    private Boolean organDonation;

    @CreationTimestamp
    private LocalDateTime dateCreated;

    @UpdateTimestamp
    private LocalDateTime dateUpdated;

   /* @OneToMany(mappedBy = "customerEntity", fetch = FetchType.LAZY, cascade = CascadeType.ALL, targetEntity = DocumentDigital.class)
    @JsonIgnore // Evita la recursión infinita al serializar License
    private LicenseEntity licenseEntity;*/

    /*@OneToOne(mappedBy = "customerEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private LicenseEntity licenseEntity;*/
    @OneToOne(mappedBy = "customerEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore // Evitar la recursión infinita
    private LicenseEntity licenseEntity;
}

