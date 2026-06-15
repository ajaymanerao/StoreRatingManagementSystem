package com.storerating.dto;

import lombok.Data;

@Data
public class StoreRequest {

    private String name;
    private String email;
    private String address;
    private Long ownerId;
}