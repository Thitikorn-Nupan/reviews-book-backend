package com.ttknp.reviewsbookbackendmodify.controllers;

import com.ttknp.reviewsbookbackendmodify.dto.FileDTO;
import com.ttknp.reviewsbookbackendmodify.entities.FileResponse;
import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.CommonRestAPI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;


@CommonRestAPI(configPath = "/api/file")
public class FileController {

    private final FileDTO fileDTO;

    public FileController() {
        fileDTO = new FileDTO();
    }

    @PostMapping(value = "/upload")
    private ResponseEntity<FileResponse> upload(@RequestParam("file") MultipartFile multipartFile)  {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(fileDTO.upload(multipartFile));
    }
}
