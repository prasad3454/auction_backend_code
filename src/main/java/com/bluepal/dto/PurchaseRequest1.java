package com.bluepal.dto;



import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseRequest1{
    private Long itemId;
    private String highestBidder;   // bidder name
    private BigDecimal finalPrice;  // highest price
}

