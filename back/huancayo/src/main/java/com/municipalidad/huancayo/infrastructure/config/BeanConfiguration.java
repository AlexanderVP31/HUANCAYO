package com.municipalidad.huancayo.infrastructure.config;

import com.municipalidad.huancayo.application.*;
import com.municipalidad.huancayo.domain.port.*;
import com.municipalidad.huancayo.infrastructure.adapter.ICustomerCrudRepository;
import com.municipalidad.huancayo.infrastructure.adapter.ILicenseCrudRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    @Bean
    public UserService userService(IUserRepository iUserRepository){
        return new UserService(iUserRepository);
    }

    @Bean
    public CategoryService categoryService(ICategoryRepository iCategoryRepository){
        return new CategoryService(iCategoryRepository);
    }


    @Bean
    public RegistrationService registrationService(IUserRepository iUserRepository){
        return new RegistrationService(iUserRepository);
    }

    @Bean
    public LicenseService licenseService(ILicenseRepository iLicenseRepository,
                                         ICustomerRepository iCustomerRepository,
                                         ICategoryRepository iCategoryRepository,
                                         IUserRepository iUserRepository,
                                         UploadFileLicense uploadFile,
                                         ILicenseCrudRepository iLicenseCrudRepository){
        return  new LicenseService(iLicenseRepository,iCustomerRepository, iCategoryRepository,iUserRepository,uploadFile, iLicenseCrudRepository);
    }

    @Bean
    public CustomerService customerService(ILicenseRepository iLicenseRepository,
                                           ICustomerRepository iCustomerRepository,
                                           ICustomerCrudRepository iCustomerCrudRepository
                                          ){
        return  new CustomerService(iLicenseRepository,iCustomerRepository, iCustomerCrudRepository );
    }

}
