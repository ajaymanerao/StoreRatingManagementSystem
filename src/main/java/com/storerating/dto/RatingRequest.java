package com.storerating.dto;

import lombok.Data;

@Data
public class RatingRequest {

    private Long storeId;
    private Integer rating;
}