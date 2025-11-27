package com.datarade.api.service;

import java.util.List;

import com.datarade.api.model.ExploreData;
import com.datarade.api.vo.ProductsData;
import com.datarade.api.vo.PublishData;
import com.datarade.api.vo.TrendingSearches;

public interface ExploreDataService {
	
	public List<ExploreData> getExploreData();
	
	public List<PublishData> getPublishData();
	
	public List<TrendingSearches> getTrendingSearch();
	
	public List<ProductsData> getProductsData();

}
