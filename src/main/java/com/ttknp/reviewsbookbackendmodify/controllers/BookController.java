package com.ttknp.reviewsbookbackendmodify.controllers;

import com.ttknp.reviewsbookbackendmodify.dto.BookDTO;
import com.ttknp.reviewsbookbackendmodify.entities.Book;
import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.CommonRestAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CommonRestAPI(configPath = "/api/book")
public class BookController {

    private final BookDTO bookDTO;

    @Autowired
    public BookController(BookDTO bookDTO) {
        this.bookDTO = bookDTO;
    }


    @GetMapping(value = "/selectAll")
    protected ResponseEntity<List<Book>> selectAll() {
        return ResponseEntity.ok(bookDTO.findAll());
    }

    // select all type include cout
    @GetMapping(value = "/selectAllByType",params = "btid")
    protected ResponseEntity<List<Book>> selectAllByType(Long btid) {
        return ResponseEntity.ok(bookDTO.findAllByType(btid));
    }

    @GetMapping(value = "/selectAllByTypeCountReviews",params = "btid")
    protected ResponseEntity<List<Book>> findAllByTypeCountReviews(Long btid) {
        return ResponseEntity.ok(bookDTO.findAllByTypeCountReviews(btid));
    }

    @GetMapping(value = "/selectAllCountReviews")
    protected ResponseEntity<List<Book>> selectAllCountReviews() {
        return ResponseEntity.ok(bookDTO.findAllCountReviews());
    }

    @GetMapping(value = "/selectOneIncludeReviews",params = "bid")
    protected ResponseEntity<Book> selectOneIncludeRelationByPk(Long bid) {
        return ResponseEntity.ok(bookDTO.findOneIncludeRelation(bid));
    }

    @PostMapping(value = "/insertOne") // only admin
    public ResponseEntity<Boolean> insertOne(@RequestBody Book book) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bookDTO.saveModel(book) > 0);
    }

    @PutMapping(value = "/updateOne") // only admin
    public ResponseEntity<Boolean> updateOne(@RequestBody Book book, @RequestParam Long bid) {
        book.setBid(bid);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bookDTO.editModelByPk(book) > 0);
    }

    @DeleteMapping(value = "/deleteOne") // only admin
    public ResponseEntity<Boolean> deleteOne(@RequestParam Long bid) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(bookDTO.removeModelByPk(bid) > 0);
    }

}
