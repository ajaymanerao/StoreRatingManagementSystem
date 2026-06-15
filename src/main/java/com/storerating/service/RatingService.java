package com.storerating.service;

import java.util.List;

import com.storerating.entity.Rating;

public interface RatingService {

    Rating submitRating(Rating rating);

    List<Rating> getRatingsByStore(Long storeId);

	Rating updateRating(Long ratingId, Integer rating);
}