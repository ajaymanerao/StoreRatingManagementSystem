package com.storerating.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.storerating.entity.Store;

public interface StoreRepository
        extends JpaRepository<Store, Long> {
}