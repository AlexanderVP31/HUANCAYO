package com.municipalidad.huancayo.application;

import com.municipalidad.huancayo.domain.model.Customer;
import com.municipalidad.huancayo.domain.model.License;
import com.municipalidad.huancayo.domain.port.ICustomerRepository;
import com.municipalidad.huancayo.domain.port.ILicenseRepository;
import com.municipalidad.huancayo.infrastructure.adapter.ICustomerCrudRepository;
import com.municipalidad.huancayo.infrastructure.entity.CustomerEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.Optional;

@Slf4j
public class CustomerService {

    private final ICustomerRepository icustomerRepository;
    private final ILicenseRepository iLicenseRepository;

    private final ICustomerCrudRepository iCustomerCrudRepository;

    public CustomerService(ILicenseRepository iLicenseRepository,
                            ICustomerRepository icustomerRepository,
                           ICustomerCrudRepository iCustomerCrudRepository){
        this.iLicenseRepository = iLicenseRepository;
        this.icustomerRepository = icustomerRepository;
        this.iCustomerCrudRepository = iCustomerCrudRepository;

    }

    public ResponseEntity<Customer> findLicenseByDocument(String documentType, String documentNumber) {
        // Buscar cliente en la base de datos
        Optional<Customer> customerOptional = icustomerRepository.findByDocumentTypeAndDocumentNumber(documentType, documentNumber);

        // Si no se encuentra el cliente, retornar un 404
        if (customerOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        Customer customer = customerOptional.get();

        // Buscar la licencia del cliente
        License license = iLicenseRepository.findByCustomerId(customer.getId()).orElse(null);

        // Si la licencia no es nula y tiene una categoría, asignarla
        if (license != null && license.getCategory() != null) {
            license.setCategory(license.getCategory());
        }

        // Asignar la licencia al cliente
        customer.setLicense(license);

        // Retornar el cliente con el código de estado 200 OK
        return ResponseEntity.ok(customer);
    }

    public Optional<CustomerEntity> findByDocumentNumber(String documentNumber) {
        return iCustomerCrudRepository.findByDocumentNumber(documentNumber);
    }

    public Customer save(Customer customer) throws IOException {
        return this.icustomerRepository.save(customer);
    }

    public Customer findById(Integer id){
        return this.icustomerRepository.findById(id);
    }
    public void deleteById(Integer id){
        this.icustomerRepository.deleteById(id);
    }
}
