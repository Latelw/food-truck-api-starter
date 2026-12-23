package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/reviews")
@CrossOrigin

public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public List<Review> getAll() {
        return reviewService.getAll();
    }
    @GetMapping("/{id}")
    public Review getById(@PathVariable int id) {
        Review review = reviewService.getById(id);
        if (review == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No truck with id " + id);
        }
        return review;
    }
    @PostMapping
    public ResponseEntity<Review> create(@RequestBody Review review) {
        Review saved = reviewService.create(review);
        return ResponseEntity.ok(saved);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        if (reviewService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No review with id " + id);
        }
        reviewService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
