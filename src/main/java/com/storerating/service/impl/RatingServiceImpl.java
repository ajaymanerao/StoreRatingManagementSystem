package com.storerating.service.impl;

import com.storerating.entity.Rating;
import com.storerating.repository.RatingRepository;
import com.storerating.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl
        implements RatingService {

    private final RatingRepository ratingRepository;

    @Override
    public Rating submitRating(Rating rating) {

        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getRatingsByStore(Long storeId) {

        return ratingRepository.findByStoreId(storeId);
    }

	@Override
	public Rating updateRating(Long ratingId, Integer rating) {
		// TODO Auto-generated method stub
		return null;
	}
}