package com.municipalidad.huancayo.domain.port;


import com.municipalidad.huancayo.domain.model.License;

import java.util.Optional;

public interface ILicenseRepository {
    License save (License license);
    Iterable<License> findAll();
    License findById(Integer id) ;
    void deleteById(Integer id);
    Optional<License> findByLicenseNumber(String licenseNumber);
    Optional<License> findByCustomerId(Integer customerId);
    Optional<License> findByIdWithDetails(Integer id);


}
