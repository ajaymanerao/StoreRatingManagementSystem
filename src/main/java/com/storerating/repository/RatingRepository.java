package com.storerating.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.storerating.entity.Rating;

public interface RatingRepository
        extends JpaRepository<Rating, Long> {

    List<Rating> findByStoreId(Long storeId);
}