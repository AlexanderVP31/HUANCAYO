package com.municipalidad.huancayo.infrastructure.adapter;

import com.municipalidad.huancayo.infrastructure.entity.LicenseEntity;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ILicenseCrudRepository extends CrudRepository<LicenseEntity,Integer> {

    // Busca una licencia por el ID del cliente (usando la relación customerEntity)
    Optional<LicenseEntity> findByCustomerEntityId(Integer customerId);
    Optional<LicenseEntity> findByCategoryEntityId(Integer categoryId);
    Optional<LicenseEntity> findByLicenseNumber(String licenseNumber);

    @Query("SELECT l FROM LicenseEntity l " +
            "JOIN FETCH l.customerEntity c " +
            "JOIN FETCH l.categoryEntity cat " +
            "WHERE l.id = :id")
    Optional<LicenseEntity> findByIdWithDetails(@Param("id") Integer id);

    //Optional<LicenseEntity> findByIdWithDetails(Integer id);
}
