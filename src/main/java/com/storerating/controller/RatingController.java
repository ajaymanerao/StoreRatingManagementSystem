package com.storerating.controller;

import com.storerating.entity.Rating;
import com.storerating.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    public Rating save(
            @RequestBody Rating rating) {

        return ratingService.submitRating(rating);
    }

    @GetMapping("/{storeId}")
    public List<Rating> getRatings(
            @PathVariable Long storeId) {

        return ratingService.getRatingsByStore(storeId);
    }
}