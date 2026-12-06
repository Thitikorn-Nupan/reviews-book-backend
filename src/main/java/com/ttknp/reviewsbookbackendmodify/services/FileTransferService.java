package com.ttknp.reviewsbookbackendmodify.services;

import org.apache.commons.lang3.RandomStringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

// utility class that reads the multipart file data from the request and then saves the file on to disk
public class FileTransferService {

    private static final Logger log = LoggerFactory.getLogger(FileTransferService.class);
    private final String[] PATHS_TO_SAVE_FILES = {
            "/var/www/thitikorn-nupan/app/assets/image-reviews-book", // on server apache folder
            "B:/senior-projects-for-sale/reviews-book-frontend-modify/src/assets/books" // on localhost project frontend
    };

    public String uploadFileToTarget(String filename , MultipartFile multipartFile) throws Exception {
        Path uploadPath = Paths.get(PATHS_TO_SAVE_FILES[0]);
        Path filePath;
        String fileCodeName;
        String fullFileName = "";
        try {

            // exits() This method checks if file exists at specified path and if the file exists it will return true or else it returns false.
            if(!Files.exists(uploadPath)) {
                // createDirectories() This method creates a directories using given path by creating all nonexistent parent directories first.  (it creates the Files-Upload directory if not exits)
                Files.createDirectories(uploadPath);
            }

            // inserts 8 alphanumeric characters before the file name, so in the file download API it can identify a file based on an identifier.
            fileCodeName = RandomStringUtils.randomAlphanumeric(8);

            try(InputStream inputStream = multipartFile.getInputStream()) {

                fullFileName = fileCodeName+"-"+filename;
                filePath = uploadPath.resolve(fullFileName);

                // copy() This method copies all bytes from specified input stream to specified target file and it returns number of bytes read or written as long value.
                // REPLACE_EXISTING  It means if the target file exists then replaces it if it is not a non-empty directory
                Files.copy(inputStream,filePath, StandardCopyOption.REPLACE_EXISTING);

            } catch (IOException ioException) {
                throw new IOException("Could not save file : " + filename, ioException);
            }

        } catch (Exception exception) {
            throw new Exception("Maybe something wrong on upload file : "+exception.getMessage());
        }

        return fullFileName;
    }

}
