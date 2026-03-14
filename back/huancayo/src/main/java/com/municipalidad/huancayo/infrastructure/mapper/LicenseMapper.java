package com.municipalidad.huancayo.infrastructure.mapper;

import com.municipalidad.huancayo.domain.model.Category;
import com.municipalidad.huancayo.domain.model.Customer;
import com.municipalidad.huancayo.domain.model.License;
import com.municipalidad.huancayo.infrastructure.entity.CategoryEntity;
import com.municipalidad.huancayo.infrastructure.entity.CustomerEntity;
import com.municipalidad.huancayo.infrastructure.entity.LicenseEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;


@Mapper(componentModel = "spring")
public interface LicenseMapper {
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "licenseNumber", target = "licenseNumber"),
            @Mapping(source = "expeditionDate", target = "expeditionDate"),
            @Mapping(source = "revalidationDate", target = "revalidationDate"),
            @Mapping(source = "urlImage", target = "urlImage"),
            @Mapping(source = "expedientNumber", target = "expedientNumber"),
            @Mapping(source = "restrictions", target = "restrictions"),
            @Mapping(source = "primigenousNumber", target = "primigenousNumber"),
            @Mapping(source = "serv", target = "serv"),
            @Mapping(source = "dateCreated", target = "dateCreated"),
            @Mapping(source = "dateUpdated", target = "dateUpdated"),
            // IDs relacionados
            @Mapping(source = "customerEntity.id", target = "customerId"),
            @Mapping(source = "userEntity.id", target = "userId"),
            @Mapping(source = "categoryEntity.id", target = "categoryId"),
            // Entidades completas
            // ✅ Mapear la entidad completa a un objeto Category
            @Mapping(source = "categoryEntity", target = "category"),
            // ✅ Mapear la entidad completa a un objeto Customer
            @Mapping(source = "customerEntity", target = "customer"),
            //@Mapping(source = "userEntity", target = "user")
    })
    License toLicense(LicenseEntity licenseEntity);

    Iterable<License> toLicenseList(Iterable<LicenseEntity> licenseEntities);

    @InheritInverseConfiguration
    LicenseEntity toLicenseEntity(License license);

    // Mapeo completo para Customer
    @Mappings({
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
            @Mapping(source = "dateUpdated", target = "dateUpdated")
    })
    Customer toCustomer(CustomerEntity customerEntity);

    @InheritInverseConfiguration
    CustomerEntity toCustomerEntity(Customer customer);

    // Mapeo completo para Category
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "clase", target = "clase"),
            @Mapping(source = "categoria", target = "categoria"),
            @Mapping(source = "descripcion", target = "descripcion"),
            @Mapping(source = "dateCreated", target = "dateCreated"),
            @Mapping(source = "dateUpdated", target = "dateUpdated")
    })
    Category toCategory(CategoryEntity categoryEntity);

    /*@Mapping(source = "id", target = "id")
    @Mapping(source = "username", target = "username")
    User toUser(UserEntity userEntity);*/
}


/*
@Mapper(componentModel = "spring")
public interface LicenseMapper {
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "licenseNumber", target = "licenseNumber"),
            @Mapping(source = "expeditionDate", target = "expeditionDate"),
            @Mapping(source = "revalidationDate", target = "revalidationDate"),
            @Mapping(source = "urlImage", target = "urlImage"),
            @Mapping(source = "expedientNumber", target = "expedientNumber"),
            @Mapping(source = "restrictions", target = "restrictions"),
            @Mapping(source = "primigenousNumber", target = "primigenousNumber"),
            @Mapping(source = "serv", target = "serv"),
            @Mapping(source = "dateCreated", target = "dateCreated"),
            @Mapping(source = "dateUpdated", target = "dateUpdated"),
            @Mapping(source = "customerEntity.id", target = "customerId"),
            @Mapping(source = "userEntity.id", target = "userId"),
            @Mapping(source = "categoryEntity.id", target = "categoryId"),

            // ✅ Mapear la entidad completa a un objeto Category
            @Mapping(source = "categoryEntity", target = "category"),
            // ✅ Mapear la entidad completa a un objeto Customer
            @Mapping(source = "customerEntity", target = "customer")
            // ✅ Mapear la entidad completa a DTOs personalizados para evitar bucles
            //@Mapping(source = "categoryEntity", target = "categoryDTO"),
            //@Mapping(source = "customer", target = "customerDTO")
    })
    License toLicense(LicenseEntity licenseEntity);

    Iterable<License> toLicenseList(Iterable<LicenseEntity> licenseEntities);

    @InheritInverseConfiguration
    LicenseEntity toLicenseEntity(License license);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "firstName", target = "firstName")
    @Mapping(source = "lastName", target = "lastName")
    Customer toCustomer(CustomerEntity customerEntity);

    // ✅ Mapeo inverso de CustomerDTO a CustomerEntity
    @InheritInverseConfiguration
    CustomerEntity toCustomerEntity(Customer customer);

    // ✅ Agregar método para mapear CategoryEntity a Category
    @Mapping(source = "id", target = "id")
    @Mapping(source = "clase", target = "clase")
    @Mapping(source = "categoria", target = "categoria")
    Category toCategory(CategoryEntity categoryEntity);
}
*/
