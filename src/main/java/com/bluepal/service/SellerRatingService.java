package com.bluepal.service;

import java.util.List;

import com.bluepal.dto.SellerRatingRequest;
import com.bluepal.entity.SellerRating;

public interface SellerRatingService {
	
	 public SellerRating addRating(SellerRatingRequest request);
	 public Double getAverageRating(Long sellerId);
	 public List<SellerRating> getReviews(Long sellerId);

}
