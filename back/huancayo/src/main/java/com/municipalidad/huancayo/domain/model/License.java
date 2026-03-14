package com.municipalidad.huancayo.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class License {
    private Integer id;
    private String licenseNumber;
    private LocalDate expeditionDate;
    private LocalDate revalidationDate;
    private String expedientNumber;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;

    private String urlImage;
    private String primigenousNumber;
    private String serv;
    private String restrictions;
    private Integer customerId;
    private Integer userId;
    private Integer categoryId;

    private Customer customer;
    private Category category;
}
