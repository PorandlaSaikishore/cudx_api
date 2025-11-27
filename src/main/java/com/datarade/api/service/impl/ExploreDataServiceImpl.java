package com.datarade.api.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.datarade.api.model.ExploreData;
import com.datarade.api.service.ExploreDataService;
import com.datarade.api.vo.ProductServices;
import com.datarade.api.vo.ProductsData;
import com.datarade.api.vo.PublishData;
import com.datarade.api.vo.TrendingSearches;

@Service
public class ExploreDataServiceImpl implements ExploreDataService{

	public List<ExploreData> getExploreData(){
		List<ExploreData> exploreDataList = new ArrayList<ExploreData>();
		exploreDataList.add(new ExploreData(1,"Account Data"));
		exploreDataList.add(new ExploreData(2,"Member Data"));
		exploreDataList.add(new ExploreData(3,"Product Data"));
		exploreDataList.add(new ExploreData(4,"Operator Data"));
		exploreDataList.add(new ExploreData(5,"Channel Data"));
//		exploreDataList.add(new ExploreData(6,"Risk Data"));
//		exploreDataList.add(new ExploreData(7,"Telecom Data"));
//		exploreDataList.add(new ExploreData(8,"Political Data"));
//		exploreDataList.add(new ExploreData(9,"Commerce Data"));
//		exploreDataList.add(new ExploreData(10,"Wealth Data"));
		return exploreDataList;
	}
	
	public List<PublishData> getPublishData(){
		List<PublishData> publishDataList = new ArrayList<PublishData>();
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		publishDataList.add(new PublishData("Factori","4.9","2","Ben Harder","4.8","Coben Business  Analytics and","Mobility data was used to track where people flock during quarantine, and to understand how people moved out of the urban centers and to the provinces. Might also be used for retail clients to understand what adjustments are needed to adapt better to the situation."));
		return publishDataList;
	}
	
	public List<TrendingSearches> getTrendingSearch(){
		List<TrendingSearches> trendingSearchList = new ArrayList<TrendingSearches>();
		trendingSearchList.add(new TrendingSearches("provider"));
		trendingSearchList.add(new TrendingSearches("email dataset"));
		trendingSearchList.add(new TrendingSearches("machine learning dataset"));
		return trendingSearchList;
	}
	
	public List<ProductsData> getProductsData(){
		List<ProductsData> productsDataList = new ArrayList<ProductsData>();
		List<ProductServices> productServicesList = new ArrayList<ProductServices>();
		productServicesList.add(new ProductServices("Free Sample Preview"));
		productServicesList.add(new ProductServices("Api Available"));
		productServicesList.add(new ProductServices("Starts at $5,000/month"));
		productsDataList.add(new ProductsData("Factori","4.9",productServicesList));
		productsDataList.add(new ProductsData("Factori","4.9",productServicesList));
		productsDataList.add(new ProductsData("Factori","4.9",productServicesList));
		productsDataList.add(new ProductsData("Factori","4.9",productServicesList));
		productsDataList.add(new ProductsData("Factori","4.9",productServicesList));
		
		return productsDataList;
	}
}
