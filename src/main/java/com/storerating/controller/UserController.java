package com.storerating.controller;

import com.storerating.dto.RatingRequest;
import com.storerating.entity.Rating;
import com.storerating.entity.Store;
import com.storerating.service.RatingService;
import com.storerating.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final StoreService storeService;
    private final RatingService ratingService;

    
    @GetMapping("/profile")
    public String getUserProfile() {
        // For testing, just return a simple message. 
        // Later, you can fetch the logged-in user details from your database!
        return "Welcome to your profile!";
    }
    // View all stores
    @GetMapping("/stores")
    public List<Store> getAllStores() {
        return storeService.getAllStores();
    }

    // Search store by name
    @GetMapping("/stores/search")
    public List<Store> searchStores(
            @RequestParam String keyword) {

        return storeService.searchStores(keyword);
    }

    // Submit Rating
    @PostMapping("/rating")
    public Rating submitRating(
            @RequestBody Rating rating) {

        return ratingService.submitRating(rating);
    }

    // Update Rating
    @PutMapping("/rating/{ratingId}")
    public Rating updateRating(
            @PathVariable Long ratingId,
            @RequestBody RatingRequest request) {

        return ratingService.updateRating(
                ratingId,
                request.getRating()
        );
    }
}