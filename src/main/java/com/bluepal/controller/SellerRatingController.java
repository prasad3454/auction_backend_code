package com.bluepal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bluepal.dto.SellerRatingRequest;
import com.bluepal.entity.SellerRating;
import com.bluepal.service.SellerRatingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/ratings")
@RequiredArgsConstructor
public class SellerRatingController {

    private final SellerRatingService service;

    @PostMapping
    public ResponseEntity<SellerRating> addRating(@RequestBody SellerRatingRequest request) {
        return ResponseEntity.ok(service.addRating(request));
    }

    @GetMapping("/{sellerId}/average")
    public ResponseEntity<Double> getAverage(@PathVariable Long sellerId) {
        return ResponseEntity.ok(service.getAverageRating(sellerId));
    }

    @GetMapping("/{sellerId}/reviews")
    public ResponseEntity<List<SellerRating>> getReviews(@PathVariable Long sellerId) {
        return ResponseEntity.ok(service.getReviews(sellerId));
    }
}
