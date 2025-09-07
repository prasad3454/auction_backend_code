package com.bluepal.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.bluepal.dto.ItemDtoReq;
import com.bluepal.dto.ItemRes;
import com.bluepal.dto.ItemsDTO;

public interface ItemService {

	ItemRes create(String username, ItemDtoReq req);

	Page<ItemRes> live(Pageable pageable);

	public Page<ItemRes> getLiveItems(Pageable pageable);
	
	//public void deleteById(Long id);
	public void deleteById(String username, Long id);
	public List<ItemsDTO> getItemIdsByType(String type);
}
