package com.bluepal.dto;

import java.math.BigDecimal;
import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemsDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal startingPrice;
    private String imageUrl;
    private Instant auctionStart;
    private Instant auctionEnd;
    private String status;
    private String type;
    private Long sellerId; // just ID, no lazy loading issues
}