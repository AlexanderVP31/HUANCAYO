package com.municipalidad.huancayo.infrastructure.adapter;


import com.municipalidad.huancayo.domain.model.License;
import com.municipalidad.huancayo.domain.port.ILicenseRepository;
import com.municipalidad.huancayo.infrastructure.mapper.LicenseMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@AllArgsConstructor
public class LicenseCrudRepositoryImpl implements ILicenseRepository {
    private final ILicenseCrudRepository iLicenseCrudRepository;
    private final LicenseMapper licenseMapper;



    @Override
    public License save(License license) {
        return licenseMapper.toLicense(iLicenseCrudRepository.save(licenseMapper.toLicenseEntity(license)));
    }

    @Override
    public Iterable<License> findAll() {
        return licenseMapper.toLicenseList(iLicenseCrudRepository.findAll());
    }

    @Override
    public License findById(Integer id) {
        return licenseMapper.toLicense(iLicenseCrudRepository.findById(id).orElseThrow(
                () -> new RuntimeException("License con id: "+id+" no existe")
        ) );
    }

    @Override
    public void deleteById(Integer id) {
        iLicenseCrudRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("License con id: "+id+" no existe")
        );
        iLicenseCrudRepository.deleteById(id);
    }

    @Override
    public Optional<License> findByLicenseNumber(String licenseNumber) {
        return Optional.empty();
    }

    @Override
    public Optional<License> findByCustomerId(Integer customerId) {
        return iLicenseCrudRepository.findByCustomerEntityId(customerId)
                .map(licenseMapper::toLicense);
    }
    @Override
    public Optional<License> findByIdWithDetails(Integer id) {
        return iLicenseCrudRepository.findByIdWithDetails(id)
                .map(licenseMapper::toLicense);
    }

}
