package com.municipalidad.huancayo.infrastructure.rest;

import com.municipalidad.huancayo.application.CustomerService;
import com.municipalidad.huancayo.application.LicenseService;
import com.municipalidad.huancayo.domain.model.Customer;
import com.municipalidad.huancayo.domain.model.License;
import com.municipalidad.huancayo.infrastructure.dto.LicenseRequest;
import com.municipalidad.huancayo.infrastructure.entity.CustomerEntity;
import com.municipalidad.huancayo.infrastructure.entity.LicenseEntity;
import org.springframework.core.io.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;


@RestController
@RequestMapping("/api/v1")
@Slf4j
@AllArgsConstructor
@CrossOrigin(origins = "https://www.municipalidadhuancayo.com.pe")
public class LicenseController {

    private final String FOLDER = "src/main/resources/static/licenses/";

    private final LicenseService licenseService;
    private final CustomerService customerService;

   /* @PostMapping(value = "/admin/licenses", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> save(@ModelAttribute LicenseRequest licenseRequest,
                                  @RequestPart(value = "file", required = false) MultipartFile file) throws IOException {
        // Verificar si el cliente ya existe
        Optional<CustomerEntity> existingCustomer = customerService.findByDocumentNumber(licenseRequest.getDocumentNumber());
        if (existingCustomer.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("El cliente con número de documento " + licenseRequest.getDocumentNumber() + " ya existe.");
        }

        // Verificar si la licencia ya existe
        Optional<LicenseEntity> existingLicense = licenseService.findByLicenseNumber(licenseRequest.getLicenseNumber());
        if (existingLicense.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("La licencia con número " + licenseRequest.getLicenseNumber() + " ya existe.");
        }



        License savedLicense = licenseService.save(licenseRequest, file);
        log.info("Cliente y licencia creados: {}", savedLicense.getCustomer().getFirstName()+" "+savedLicense.getLicenseNumber() );
        return new ResponseEntity<>(savedLicense, HttpStatus.CREATED);
    }*/


    @PostMapping("/admin/licenses")
   public ResponseEntity<?> save(@RequestBody LicenseRequest licenseRequest) throws IOException {
        // Verificar si el cliente ya existe
        Optional<CustomerEntity> existingCustomer = customerService.findByDocumentNumber(licenseRequest.getDocumentNumber());
        if (existingCustomer.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("El cliente con número de documento " + licenseRequest.getDocumentNumber() + " ya existe.");
        }

        // Verificar si la licencia ya existe
        Optional<LicenseEntity> existingLicense = licenseService.findByLicenseNumber(licenseRequest.getLicenseNumber());
        if (existingLicense.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("La licencia con número " + licenseRequest.getLicenseNumber() + " ya existe.");
        }

        // Crear y guardar el cliente
        Customer customer = new Customer();
        customer.setFirstName(licenseRequest.getFirstName());
        customer.setLastName(licenseRequest.getLastName());
        customer.setAddress(licenseRequest.getAddress());
        customer.setCellphone(licenseRequest.getCellphone());
        customer.setDocumentType(licenseRequest.getDocumentType());
        customer.setDocumentNumber(licenseRequest.getDocumentNumber());
        customer.setDateOfBirth(licenseRequest.getDateOfBirth());
        customer.setBloodGroup(licenseRequest.getBloodGroup());
        customer.setOrganDonation(licenseRequest.getOrganDonation());

        Customer savedCustomer = customerService.save(customer);

        // Crear la licencia
        License license = new License();
        license.setLicenseNumber(licenseRequest.getLicenseNumber());
        license.setExpeditionDate(licenseRequest.getExpeditionDate());
        license.setRevalidationDate(licenseRequest.getRevalidationDate());
        license.setExpedientNumber(licenseRequest.getExpedientNumber());
        license.setPrimigenousNumber(licenseRequest.getPrimigenousNumber());
        license.setServ(licenseRequest.getServ());
        license.setCategoryId(licenseRequest.getCategoryId());
        license.setCustomerId(savedCustomer.getId());
        license.setUserId(licenseRequest.getUserId());
        license.setUrlImage(licenseRequest.getUrlImage());
        license.setRestrictions(licenseRequest.getRestrictions());

       License savedLicense = licenseService.save(license);

        // 🔑 IMPORTANTE: Cargar la licencia con los datos completos
       // License fullLicense = licenseService.findById(savedLicense.getId());
        License fullLicense = licenseService.findByIdWithDetails(savedLicense.getId())
                .orElseThrow(() -> new RuntimeException("Error al cargar la licencia guardada."));

        log.info("Cliente y licencia creados: {}", savedCustomer.getDocumentNumber());
        return new ResponseEntity<>(fullLicense, HttpStatus.CREATED);
    }

    @PutMapping("/admin/licenses/{id}")
    public ResponseEntity<?> updateLicense(@PathVariable Integer id, @RequestBody LicenseRequest licenseRequest) {
        try {
            License existingLicense = licenseService.findById(id);
            if (existingLicense == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Licencia no encontrada.");
            }

            Customer existingCustomer = customerService.findById(existingLicense.getCustomerId());
            if (existingCustomer == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cliente asociado no encontrado.");
            }

            // Actualizar datos del cliente
            existingCustomer.setFirstName(licenseRequest.getFirstName());
            existingCustomer.setLastName(licenseRequest.getLastName());
            existingCustomer.setAddress(licenseRequest.getAddress());
            existingCustomer.setCellphone(licenseRequest.getCellphone());
            existingCustomer.setDocumentType(licenseRequest.getDocumentType());
            existingCustomer.setDocumentNumber(licenseRequest.getDocumentNumber());
            existingCustomer.setDateOfBirth(licenseRequest.getDateOfBirth());
            existingCustomer.setBloodGroup(licenseRequest.getBloodGroup());
            existingCustomer.setOrganDonation(licenseRequest.getOrganDonation());

            customerService.save(existingCustomer);

            // Actualizar datos de la licencia
            existingLicense.setLicenseNumber(licenseRequest.getLicenseNumber());
            existingLicense.setExpeditionDate(licenseRequest.getExpeditionDate());
            existingLicense.setRevalidationDate(licenseRequest.getRevalidationDate());
            existingLicense.setExpedientNumber(licenseRequest.getExpedientNumber());
            existingLicense.setPrimigenousNumber(licenseRequest.getPrimigenousNumber());
            existingLicense.setServ(licenseRequest.getServ());
            existingLicense.setCategoryId(licenseRequest.getCategoryId());
            existingLicense.setUserId(licenseRequest.getUserId());
            existingLicense.setUrlImage(licenseRequest.getUrlImage());
            existingLicense.setRestrictions(licenseRequest.getRestrictions());

            licenseService.saveLicense(existingLicense); // ✅ Sin parámetro null

            log.info("Cliente y licencia actualizados: {}", existingCustomer.getDocumentNumber());
            return new ResponseEntity<>(existingLicense, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error al actualizar la licencia:", e);  // 🚨 Registro de error en el backend
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al actualizar la licencia.");
        }
    }


    @GetMapping("/admin/licenses")
    public ResponseEntity<Iterable<License>> findAll(){
        return ResponseEntity.ok(licenseService.findAll());
    }


    @DeleteMapping("/admin/licenses/{id}")
    public ResponseEntity<?> deleteLicense(@PathVariable Integer id) {
        License existingLicense = licenseService.findById(id);
        if (existingLicense == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Licencia no encontrada.");
        }

        Integer customerId = existingLicense.getCustomerId();
        licenseService.deleteById(existingLicense.getId());

        Customer existingCustomer = customerService.findById(customerId);
        if (existingCustomer != null) {
            customerService.deleteById(existingCustomer.getId());
        }

        log.info("Licencia y cliente eliminados: {}", customerId);
        return ResponseEntity.noContent().build();  // ✅ 204 No Content
    }



    // Buscar una licencia por número de documento (para usuarios)
    @GetMapping("/user/searchlicense")
    public ResponseEntity<Customer> searchLicense(@RequestParam String documentType, @RequestParam String documentNumber) {
        Customer customer = customerService.findLicenseByDocument(documentType, documentNumber).getBody();
        if (customer == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null); // Cliente no encontrado
        }

        return ResponseEntity.ok(customer); // Cliente encontrado
    }

    @GetMapping("/licenses/{filename}")
    public ResponseEntity<Resource> getFile(@PathVariable String filename) {
        try {
            Path filePath = Paths.get(FOLDER).resolve(filename);
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (MalformedURLException e) {
            return ResponseEntity.badRequest().build();
        }
    }

}
