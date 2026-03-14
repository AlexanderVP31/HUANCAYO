package com.municipalidad.huancayo.infrastructure.adapter;

import com.municipalidad.huancayo.domain.model.Customer;
import com.municipalidad.huancayo.domain.port.ICustomerRepository;
import com.municipalidad.huancayo.infrastructure.mapper.CustomerMapper;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CustomerCrudRepositoryImpl implements ICustomerRepository {
    private final ICustomerCrudRepository iCustomerCrudRepository;
    private final CustomerMapper customerMapper;

    public CustomerCrudRepositoryImpl(ICustomerCrudRepository iCustomerCrudRepository, CustomerMapper customerMapper) {
        this.iCustomerCrudRepository = iCustomerCrudRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    public Optional<Customer> findByDocumentTypeAndDocumentNumber(String documentType, String documentNumber) {
        return iCustomerCrudRepository.findByDocumentTypeAndDocumentNumber(documentType, documentNumber)
                .map(customerMapper::toCustomer);
    }

    /*@Override
    public Optional<Customer> findByDocumentTypeAndDocumentNumber(String documentType, String documentNumber) {
        return customerMapper.toCustomer(iCustomerCrudRepository.findByDocumentTypeAndDocumentNumber(documentType,documentNumber).orElseThrow(
                ()-> new RuntimeException("Customer con : "+documentType+" "+documentNumber+" no existe")
        ));
    }*/

    @Override
    public Customer save(Customer customer) {
        return customerMapper.toCustomer( iCustomerCrudRepository.save(customerMapper.toCustomerEntity(customer))) ;
    }

    @Override
    public Iterable<Customer> findAll() {
        return customerMapper.toCustomerList(iCustomerCrudRepository.findAll());
    }

    @Override
    public Customer findById(Integer id) {
        return customerMapper.toCustomer(iCustomerCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Customer con id: "+id+ " no existe")
        ));
    }

    @Override
    public void deleteById(Integer id) {
        iCustomerCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Categoría con id: "+id+ " no existe")
        );
        iCustomerCrudRepository.deleteById(id);
    }
}
