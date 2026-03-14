package com.municipalidad.huancayo.application;

import com.municipalidad.huancayo.domain.model.*;
import com.municipalidad.huancayo.domain.port.ICategoryRepository;
import com.municipalidad.huancayo.domain.port.ICustomerRepository;
import com.municipalidad.huancayo.domain.port.ILicenseRepository;
import com.municipalidad.huancayo.domain.port.IUserRepository;
import com.municipalidad.huancayo.infrastructure.adapter.ILicenseCrudRepository;
import com.municipalidad.huancayo.infrastructure.dto.LicenseRequest;
import com.municipalidad.huancayo.infrastructure.entity.LicenseEntity;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Optional;

@Slf4j
public class LicenseService {

    private final ILicenseRepository iLicenseRepository;
    private final ICustomerRepository iCustomerRepository;
    private final ICategoryRepository iCategoryRepository;
    private final IUserRepository iUserRepository;
    private final UploadFileLicense uploadFile;

    private final ILicenseCrudRepository iLicenseCrudRepository;

    public LicenseService(ILicenseRepository iLicenseRepository,
                          ICustomerRepository iCustomerRepository,
                          ICategoryRepository iCategoryRepository,
                          IUserRepository iUserRepository,
                          UploadFileLicense uploadFile,
                          ILicenseCrudRepository iLicenseCrudRepository) {
        this.iLicenseRepository = iLicenseRepository;
        this.iCustomerRepository = iCustomerRepository;
        this.iCategoryRepository = iCategoryRepository;
        this.iUserRepository = iUserRepository;
        this.uploadFile = uploadFile;
        this.iLicenseCrudRepository = iLicenseCrudRepository;
    }


    /*public License save(License license, MultipartFile multipartFile) throws IOException {
        LicenseEntity licenseEntity = new LicenseEntity();

        // Si el ID no es cero, es un License modificado
        if (license.getId() != null && license.getId() != 0) {
            // Llenar el LicenseEntity con los datos de License
            licenseEntity.setId(license.getId());
            licenseEntity.setLicenseNumber(license.getLicenseNumber());
            licenseEntity.setExpeditionDate(license.getExpeditionDate());
            licenseEntity.setRevalidationDate(license.getRevalidationDate());
            licenseEntity.setExpedientNumber(license.getExpedientNumber());
            licenseEntity.setRestrictions(license.getRestrictions());
            licenseEntity.setPrimigenousNumber(license.getPrimigenousNumber());
            licenseEntity.setServ(license.getServ());
            licenseEntity.setUrlImage(license.getUrlImage());

            // Si el archivo no es nulo, se actualiza la imagen
            if (multipartFile != null) {
                String nameFile = license.getUrlImage().substring(29);
                log.info("este es el nombre de la imagen: {}", nameFile);
                if (!nameFile.equals("default.jpg")) {
                    uploadFile.delete(nameFile);
                }
                licenseEntity.setUrlImage(uploadFile.upload(multipartFile));
            }

        } else {
            // Si es un producto nuevo, se asigna directamente
            licenseEntity.setLicenseNumber(license.getLicenseNumber());
            licenseEntity.setExpeditionDate(license.getExpeditionDate());
            licenseEntity.setRevalidationDate(license.getRevalidationDate());
            licenseEntity.setExpedientNumber(license.getExpedientNumber());
            licenseEntity.setRestrictions(license.getRestrictions());
            licenseEntity.setPrimigenousNumber(license.getPrimigenousNumber());
            licenseEntity.setServ(license.getServ());
            licenseEntity.setUrlImage(uploadFile.upload(multipartFile));
        }

        // Aquí asignas las relaciones ManyToOne si es necesario
        Customer customer = iCustomerRepository.findById(license.getCustomerId());
        User user = iUserRepository.findById(license.getUserId());
        Category category= iCategoryRepository.findById(license.getCategoryId());

        license.setCustomerId(customer.getId());
        license.setUserId(user.getId());
        license.setCategoryId(category.getId());

        // Guardamos la entidad en la base de datos
        //LicenseEntity savedEntity = this.iLicenseRepository.save(licenseEntity);

        // Asignar el ID generado al objeto License y devolverlo
        license.setId(licenseEntity.getId());

        return this.iLicenseRepository.save(license);
    }
*/
    public Optional<LicenseEntity> findByLicenseNumber(String licenseNumber) {
        return iLicenseCrudRepository.findByLicenseNumber(licenseNumber);
    }

    public LicenseEntity save(LicenseEntity licenseEntity) throws IOException {
        return this.iLicenseCrudRepository.save(licenseEntity);
    }

    /*public License save(LicenseRequest licenseRequest, MultipartFile file) throws IOException {
        License license = mapRequestToLicense(licenseRequest);

        if (license.getId() != null && license.getId() != 0) {
            License existingLicense = iLicenseRepository.findById(license.getId());
                    //.orElseThrow(() -> new RuntimeException("Licencia no encontrada"));

            if (file != null) {
                uploadFile.delete(existingLicense.getUrlImage());
                license.setUrlImage(uploadFile.upload(file, license.getLicenseNumber()));
            } else {
                license.setUrlImage(existingLicense.getUrlImage());
            }
        } else {
            if (file != null) {
                license.setUrlImage(uploadFile.upload(file, license.getLicenseNumber()));
            } else {
                license.setUrlImage(uploadFile.getDefaultFileUrl());
            }
        }

        return iLicenseRepository.save(license);
    }
*/

  /*  public License save(LicenseRequest licenseRequest, MultipartFile file) throws IOException {
        License license = mapRequestToLicense(licenseRequest);

        if (license.getId() != null && license.getId() != 0) {
            License existingLicense = iLicenseRepository.findById(license.getId());

            if (file != null) {
                uploadFile.delete(existingLicense.getUrlImage());
                license.setUrlImage(uploadFile.upload(file, license.getLicenseNumber()));
            } else {
                license.setUrlImage(existingLicense.getUrlImage());
            }
        } else {
            if (file != null) {
                license.setUrlImage(uploadFile.upload(file, license.getLicenseNumber()));
            } else {
                license.setUrlImage(uploadFile.getDefaultFileUrl(license.getLicenseNumber()));  // ✅ Aquí pasamos el licenseNumber
            }
        }

        return iLicenseRepository.save(license);
    }
*/

   public License save(License license) throws IOException {
        /*if(license.getId()!=0){//cuando es un producto modificado
            if(multipartFile==null){
                license.setUrlImage(license.getUrlImage());
            }else{
                String nameFile = license.getUrlImage().substring(29);
                log.info("este es el nombre de la imagen: {}", nameFile);
                if (!nameFile.equals("default.jpg")){
                    uploadFile.delete(nameFile);
                }
                //license.setUrlImage(uploadFile.upload(multipartFile));
            }
        }else{
            //license.setUrlImage(uploadFile.upload(multipartFile));
        }*/

        return this.iLicenseRepository.save(license);
    }

    public Iterable<License> findAll(){
        return this.iLicenseRepository.findAll();
    }

    public License findById(Integer id) {
        return this.iLicenseRepository.findById(id);
    }
    public Optional<License> findByIdWithDetails(Integer id) {
        return this.iLicenseRepository.findByIdWithDetails(id);
    }
    public void deleteById(Integer id){
        this.iLicenseRepository.deleteById(id);
    }

    public License saveLicense(License license) throws IOException {
        return this.iLicenseRepository.save(license);
    }

    private License mapRequestToLicense(LicenseRequest request) {
        // 1. Crear el Customer
        Customer customer = new Customer();
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setAddress(request.getAddress());
        customer.setCellphone(request.getCellphone());
        customer.setDocumentType(request.getDocumentType());
        customer.setDocumentNumber(request.getDocumentNumber());
        customer.setDateOfBirth(request.getDateOfBirth());
        customer.setBloodGroup(request.getBloodGroup());
        customer.setOrganDonation(request.getOrganDonation());

        Customer savedCustomer = iCustomerRepository.save(customer);

        // 2. Crear la License
        License license = new License();
        license.setLicenseNumber(request.getLicenseNumber());
        license.setExpeditionDate(request.getExpeditionDate());
        license.setRevalidationDate(request.getRevalidationDate());
        license.setExpedientNumber(request.getExpedientNumber());
        license.setPrimigenousNumber(request.getPrimigenousNumber());
        license.setServ(request.getServ());
        license.setCategoryId(request.getCategoryId());
        license.setUserId(request.getUserId());
        license.setRestrictions(request.getRestrictions());
        license.setCustomerId(savedCustomer.getId());
        return license;
    }
}
