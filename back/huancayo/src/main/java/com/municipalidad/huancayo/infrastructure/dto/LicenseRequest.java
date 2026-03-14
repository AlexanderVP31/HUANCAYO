package com.municipalidad.huancayo.infrastructure.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LicenseRequest {
    private Integer licenseId;
    private String licenseNumber;
    private LocalDate expeditionDate;
    private LocalDate revalidationDate;
    private String expedientNumber;
    private String primigenousNumber;
    private String serv;
    private Integer categoryId;
    private Integer userId;
    private String urlImage;
    //private MultipartFile image;
    private String restrictions;

    // Datos del cliente
    private Integer customerId;
    private String firstName;
    private String lastName;
    private String address;
    private String cellphone;
    private String documentType;
    private String documentNumber;
    private LocalDate dateOfBirth;
    private String bloodGroup;
    private Boolean organDonation;
}
