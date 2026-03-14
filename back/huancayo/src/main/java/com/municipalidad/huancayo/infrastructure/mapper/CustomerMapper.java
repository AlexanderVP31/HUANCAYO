package com.municipalidad.huancayo.infrastructure.mapper;

import com.municipalidad.huancayo.domain.model.Customer;
import com.municipalidad.huancayo.domain.model.License;
import com.municipalidad.huancayo.infrastructure.entity.CustomerEntity;
import com.municipalidad.huancayo.infrastructure.entity.LicenseEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mappings(
            {
                    @Mapping(source = "id", target = "id"),
                    @Mapping(source = "firstName", target = "firstName"),
                    @Mapping(source = "lastName", target = "lastName"),
                    @Mapping(source = "address", target = "address"),
                    @Mapping(source = "cellphone", target = "cellphone"),
                    @Mapping(source = "documentType", target = "documentType"),
                    @Mapping(source = "documentNumber", target = "documentNumber"),
                    @Mapping(source = "dateOfBirth", target = "dateOfBirth"),
                    @Mapping(source = "bloodGroup", target = "bloodGroup"),
                    @Mapping(source = "organDonation", target = "organDonation"),

                    @Mapping(source = "dateCreated", target = "dateCreated"),
                    @Mapping(source = "dateUpdated", target = "dateUpdated"),
                    //@Mapping(source = "licenseEntity.id", target = "licenseId"),

                    // ✅ Mapear la entidad completa a un objeto Category
                    @Mapping(source = "licenseEntity", target = "license"),

            }
    )
    Customer toCustomer(CustomerEntity customerEntity);
    Iterable<Customer>  toCustomerList( Iterable<CustomerEntity> customerEntities);

    @InheritInverseConfiguration
    CustomerEntity toCustomerEntity(Customer customer);

    @Mapping(source = "id", target = "id")
    License toLicense(LicenseEntity licenseEntity);
}