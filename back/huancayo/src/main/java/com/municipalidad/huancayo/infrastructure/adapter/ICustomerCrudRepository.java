package com.municipalidad.huancayo.infrastructure.adapter;

import com.municipalidad.huancayo.infrastructure.entity.CustomerEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ICustomerCrudRepository extends CrudRepository<CustomerEntity, Integer> {

    Optional<CustomerEntity> findByDocumentTypeAndDocumentNumber(String documentType, String documentNumber);
    Optional<CustomerEntity> findByDocumentNumber(String documentNumber);
}