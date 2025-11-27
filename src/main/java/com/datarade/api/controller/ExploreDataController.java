package com.datarade.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.datarade.api.model.ExploreData;
import com.datarade.api.service.ExploreDataService;
import com.datarade.api.vo.ProductsData;
import com.datarade.api.vo.PublishData;
import com.datarade.api.vo.TrendingSearches;

@RestController
@RequestMapping("/exploreData")
@CrossOrigin(allowedHeaders = "*")
public class ExploreDataController {

	@Autowired
	private ExploreDataService exploreDataService;
	
	
	@GetMapping("/getAllExploreData")
	public List<ExploreData> getAllExploreData() {
		return exploreDataService.getExploreData();
	}
	
	@GetMapping("/getAllPublishData")
	public List<PublishData> getAllPublishData() {
		return exploreDataService.getPublishData();
	}
	
	@GetMapping("/getAllTrendingSearch")
	public List<TrendingSearches> getAllTrendingSearch() {
		return exploreDataService.getTrendingSearch();
	}
	
	@GetMapping("/getAllProductsData")
	public List<ProductsData> getAllProductsData() {
		return exploreDataService.getProductsData();
	}
}
