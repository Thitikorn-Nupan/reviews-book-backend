package com.ttknp.reviewsbookbackendmodify.dto;

import com.ttknp.reviewsbookbackendmodify.entities.FileResponse;
import com.ttknp.reviewsbookbackendmodify.exception.ContentNotAllowed;
import com.ttknp.reviewsbookbackendmodify.services.FileTransferService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;

public class FileDTO {

    private static final Logger log = LoggerFactory.getLogger(FileDTO.class);
    private final String PATH_FILE = "http://www.thitikorn-nupan.com/app/assets/image-reviews-book/";
    // private final String PATH_FILE = "http://thitikorn-nupan.com/app/assets/image-reviews-book/";
    private final FileTransferService fileTransferService;

    public FileDTO() {
        fileTransferService = new FileTransferService();
    }

    public FileResponse upload(MultipartFile multipartFile) {
        FileResponse fileResponse = new FileResponse();
        try {
            String filename = StringUtils.cleanPath(Objects.requireNonNull(multipartFile.getOriginalFilename()));
            Long size = multipartFile.getSize();
            String fullFileName = fileTransferService.uploadFileToTarget(filename , multipartFile); // save
            // example , http://<domain>/api/download-file/sFSeIsNL when you enter this url after uploaded you will get download it
            fileResponse.setImage(PATH_FILE+fullFileName); // store this path to table orders
            fileResponse.setSize(size);
            return fileResponse;
        } catch (Exception e) {
            // log.debug(e.getMessage());
            throw new ContentNotAllowed(e);
        }
    }
}
