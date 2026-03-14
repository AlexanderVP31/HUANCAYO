package com.municipalidad.huancayo.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Category {
    private Integer id;
    private String clase;
    private String categoria;
    private String descripcion;
    private LocalDateTime dateCreated;
    private LocalDateTime dateUpdated;


}
