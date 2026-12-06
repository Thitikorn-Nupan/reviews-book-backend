package com.ttknp.reviewsbookbackendmodify.controllers;


import com.ttknp.reviewsbookbackendmodify.dto.BookTypeDTO;
import com.ttknp.reviewsbookbackendmodify.entities.BookType;
import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.CommonRestAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@CommonRestAPI(configPath = "/api/bookType")
public class BookTypeController {

    private final BookTypeDTO bookTypeDTO;

    @Autowired
    public BookTypeController(BookTypeDTO bookTypeDTO) {
        this.bookTypeDTO = bookTypeDTO;
    }

    @GetMapping(value = "/selectAll")
    protected ResponseEntity<List<BookType>> selectAll() {
        return ResponseEntity.ok(bookTypeDTO.findAll());
    }

}
