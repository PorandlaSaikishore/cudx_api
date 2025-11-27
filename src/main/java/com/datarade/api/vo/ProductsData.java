package com.datarade.api.vo;

import java.util.List;

public class ProductsData {
 
	private String companyName;
	
	private String rating;
	
	private List<ProductServices> productService;

	public ProductsData(String companyName, String rating, List<ProductServices> productService) {
		super();
		this.companyName = companyName;
		this.rating = rating;
		this.productService = productService;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getRating() {
		return rating;
	}

	public void setRating(String rating) {
		this.rating = rating;
	}

	public List<ProductServices> getProductService() {
		return productService;
	}

	public void setProductService(List<ProductServices> productService) {
		this.productService = productService;
	}
	
	

}
