package com.bluepal.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bluepal.dto.SellerRatingRequest;
import com.bluepal.entity.SellerRating;
import com.bluepal.repo.SellerRatingRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class SellerRatingImPL implements  SellerRatingService{

	private final SellerRatingRepository repository;

    public SellerRating addRating(SellerRatingRequest request) {
        SellerRating rating = new SellerRating();
        rating.setSellerId(request.getSellerId());
        rating.setBuyerId(request.getBuyerId());
        rating.setRating(request.getRating());
        rating.setReview(request.getReview());
        return repository.save(rating);
    }

    public Double getAverageRating(Long sellerId) {
        return repository.getAverageRating(sellerId);
    }

    public List<SellerRating> getReviews(Long sellerId) {
        return repository.findBySellerId(sellerId);
    }
}