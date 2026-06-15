package com.storerating.controller;

import com.storerating.entity.Store;
import com.storerating.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stores")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;

    @GetMapping
    public List<Store> getStores() {

        return storeService.getAllStores();
    }
}