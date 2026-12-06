package com.ttknp.reviewsbookbackendmodify.controllers;

import com.ttknp.reviewsbookbackendmodify.dto.ReviewDTO;
import com.ttknp.reviewsbookbackendmodify.entities.Review;
import com.ttknp.reviewsbookbackendmodify.helpers.custom_annotations.CommonRestAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CommonRestAPI(configPath = "/api/review")
public class ReviewController {

    private final ReviewDTO reviewDTO;

    @Autowired
    public ReviewController(ReviewDTO reviewDTO) {
        this.reviewDTO = reviewDTO;
    }

    // ** The name can be referenced in SpEL expressions, for example, when building links or performing conditional logic based on the mapping name. These names provide a descriptive identifier for each mapping.
    @GetMapping(value = "/selectAll",name = "getAllForAdmin")
    protected ResponseEntity<List<Review>> selectAll() {
        return ResponseEntity.ok(reviewDTO.findAll());
    }

    @GetMapping(value = "/selectAllIncludeRelation",name = "getAllIncludeBookAndUserForAdmin") // only admin
    protected ResponseEntity<List<Review>> selectAllIncludeRelation() {
        return ResponseEntity.ok(reviewDTO.findAllIncludeRelation());
    }

    @GetMapping(value = "/selectAllIncludeRelationByUserId",name = "getAllIncludeBookAndUserByUserIdForUserAndAdmin",params = "uid")  // only admin & user
    protected ResponseEntity<List<Review>> selectAllIncludeRelationByUserId(Long uid) {
        return ResponseEntity.ok(reviewDTO.findAllIncludeRelationByUserId(uid));
    }

    @PostMapping(value = "/insertOne") // only admin & user
    public ResponseEntity<Boolean> insertOne(@RequestBody Review review) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(reviewDTO.saveModel(review) > 0);
    }

    @PutMapping(value = "/updateOne") // only admin & user
    public ResponseEntity<Boolean> updateOne(@RequestBody Review review) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(reviewDTO.editModelByPk(review) > 0);
    }

    @DeleteMapping(value = "/deleteOne",params = "rid") // only admin & user
    public ResponseEntity<Boolean> deleteOne(Long rid) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(reviewDTO.removeModelByPk(rid) > 0);
    }

}
