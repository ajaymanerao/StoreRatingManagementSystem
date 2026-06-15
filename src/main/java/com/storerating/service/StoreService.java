package com.storerating.service;

import java.util.List;

import com.storerating.entity.Store;

public interface StoreService {

    Store addStore(Store store);

    List<Store> getAllStores();

	List<Store> searchStores(String keyword);
}