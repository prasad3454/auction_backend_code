package com.bluepal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SellerRatingRequest {
    private Long sellerId;
    private Long buyerId;
    private int rating;
    private String review;
}
