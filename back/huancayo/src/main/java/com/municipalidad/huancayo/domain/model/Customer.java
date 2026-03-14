package com.municipalidad.huancayo.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    private Integer id;
    private String firstName;
    private String lastName;
    private String address;
    private String cellphone;
    private String documentType;
    private String documentNumber;
    private LocalDate dateOfBirth;
    private String bloodGroup;
    private Boolean organDonation;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;

    private License license;

}
