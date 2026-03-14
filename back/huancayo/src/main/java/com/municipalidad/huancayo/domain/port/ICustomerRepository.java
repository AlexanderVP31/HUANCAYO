package com.municipalidad.huancayo.domain.port;


import com.municipalidad.huancayo.domain.model.Customer;

import java.util.Optional;

public interface ICustomerRepository {

    // Busca un cliente por tipo y número de documento
    Optional<Customer> findByDocumentTypeAndDocumentNumber(String documentType, String documentNumber);
    //Optional<CustomerEntity> findByDocumentNumber(String documentNumber);
    Customer save (Customer customer);
    Iterable<Customer> findAll();
    Customer findById(Integer id);
    void deleteById(Integer id);
}
