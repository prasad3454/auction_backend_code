package com.bluepal.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.bluepal.entity.SellerRating;

public interface SellerRatingRepository extends JpaRepository<SellerRating, Long> {
    List<SellerRating> findBySellerId(Long sellerId);

    @Query("SELECT AVG(r.rating) FROM SellerRating r WHERE r.sellerId = :sellerId")
    Double getAverageRating(Long sellerId);
}
