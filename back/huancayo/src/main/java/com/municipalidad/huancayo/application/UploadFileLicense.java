package com.municipalidad.huancayo.application;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


@Service
public class UploadFileLicense {
    //private final String FOLDER = "src//main//resources//static//images//";
    private final String FOLDER = "src/main/resources/static/images/";
    private final String URL = "http://localhost:8085/images/";

    public String upload(MultipartFile file, String licenseNumber) throws IOException {
        String fileName = licenseNumber;
        if (file != null && !file.isEmpty()) {
            String extension = getFileExtension(file.getOriginalFilename());
            fileName += "." + extension;

            Path directoryPath = Paths.get(FOLDER);
            if (!Files.exists(directoryPath)) {
                Files.createDirectories(directoryPath);
            }

            byte[] bytes = file.getBytes();
            Path path = Paths.get(FOLDER + fileName);
            Files.write(path, bytes);

            return URL + fileName;  // ✅ Retorna la URL del archivo subido
        }
        return null;  // ✅ Si no se subió archivo, devuelve null
    }

    public String getDefaultFileUrl(String licenseNumber) {
        String fileName = licenseNumber + ".pdf";
        Path filePath = Paths.get(FOLDER + fileName);
        if (Files.exists(filePath)) {
            return URL + fileName;
        }
        return null; // ✅ No genera un PDF por defecto
    }

    public void delete(String fileUrl) {
        if (fileUrl != null && fileUrl.contains("/licenses/")) {
            String fileName = fileUrl.substring(fileUrl.lastIndexOf("/") + 1);
            File file = new File(FOLDER + fileName);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    private String getFileExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf('.') + 1);
    }
}


/*
@Service
public class UploadFileLicense {
    private final String FOLDER = "src//main//resources//static//licenses//";
    private final String URL = "http://localhost:8085/licenses/";

    public String upload(MultipartFile file, String licenseNumber) throws IOException {
        if (file != null && !file.isEmpty()) {
            String extension = getFileExtension(file.getOriginalFilename());
            String fileName = licenseNumber + "." + extension;

            byte[] bytes = file.getBytes();
            Path path = Paths.get(FOLDER + fileName);
            Files.write(path, bytes);

            return URL + fileName;
        }
        return getDefaultFileUrl(licenseNumber);  // ✅ Cambiado para personalizar el nombre
    }

    public void delete(String fileUrl) {
        if (fileUrl != null && fileUrl.contains("/files/")) {
            String fileName = fileUrl.substring(fileUrl.lastIndexOf("/") + 1);
            File file = new File(FOLDER + fileName);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    // ✅ Nuevo método para generar archivos por defecto personalizados
    public String getDefaultFileUrl(String licenseNumber) throws IOException {
        String fileName = licenseNumber + ".pdf";
        Path directoryPath = Paths.get(FOLDER);
        Path filePath = Paths.get(FOLDER + fileName);

        // ✅ Verifica si la carpeta existe, si no, la crea
        if (!Files.exists(directoryPath)) {
            Files.createDirectories(directoryPath);
        }

        if (!Files.exists(filePath)) {
            // Crea un archivo PDF vacío si no existe
            Files.write(filePath, new byte[0]);
        }

        return URL + fileName;
    }


    private String getFileExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf('.') + 1);
    }
}
*/


/*
@Service
public class UploadFileLicense {
    private final String FOLDER = "src//main//resources//static//files//";
    private final String DEFAULT_FILE = "default.pdf";
    private final String URL = "http://localhost:8085/files/";

    public String upload(MultipartFile file, String licenseNumber) throws IOException {
        if (file != null && !file.isEmpty()) {
            String extension = getFileExtension(file.getOriginalFilename());
            String fileName = licenseNumber + "." + extension;

            byte[] bytes = file.getBytes();
            Path path = Paths.get(FOLDER + fileName);
            Files.write(path, bytes);

            return URL + fileName;
        }
        return URL + DEFAULT_FILE;
    }

    public void delete(String fileUrl) {
        if (fileUrl != null && !fileUrl.endsWith(DEFAULT_FILE)) {
            String fileName = fileUrl.substring(fileUrl.lastIndexOf("/") + 1);
            File file = new File(FOLDER + fileName);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public String getDefaultFileUrl() {
        return URL + DEFAULT_FILE;
    }

    private String getFileExtension(String fileName) {
        return fileName.substring(fileName.lastIndexOf('.') + 1);
    }
}*/
