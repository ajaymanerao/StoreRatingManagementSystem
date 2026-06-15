package com.storerating.service.impl;

import com.storerating.entity.Store;
import com.storerating.repository.StoreRepository;
import com.storerating.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoreServiceImpl
        implements StoreService {

    private final StoreRepository storeRepository;

    @Override
    public Store addStore(Store store) {

        return storeRepository.save(store);
    }

    @Override
    public List<Store> getAllStores() {

        return storeRepository.findAll();
    }

	@Override
	public List<Store> searchStores(String keyword) {
		// TODO Auto-generated method stub
		return null;
	}
}