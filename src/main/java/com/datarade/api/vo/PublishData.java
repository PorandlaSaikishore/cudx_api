package com.datarade.api.vo;

public class PublishData {

	private String companyName;
	
	private String rating;
	
	private String review;
	
	private String reviewerName;
	
	private String reviewerRating;
	
	private String reviewerCompany;
	
	private String reviewerFeedback;

	public PublishData(String companyName, String rating, String review, String reviewerName, String reviewerRating,
			String reviewerCompany, String reviewerFeedback) {
		super();
		this.companyName = companyName;
		this.rating = rating;
		this.review = review;
		this.reviewerName = reviewerName;
		this.reviewerRating = reviewerRating;
		this.reviewerCompany = reviewerCompany;
		this.reviewerFeedback = reviewerFeedback;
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

	public String getReview() {
		return review;
	}

	public void setReview(String review) {
		this.review = review;
	}

	public String getReviewerName() {
		return reviewerName;
	}

	public void setReviewerName(String reviewerName) {
		this.reviewerName = reviewerName;
	}

	public String getReviewerRating() {
		return reviewerRating;
	}

	public void setReviewerRating(String reviewerRating) {
		this.reviewerRating = reviewerRating;
	}

	public String getReviewerCompany() {
		return reviewerCompany;
	}

	public void setReviewerCompany(String reviewerCompany) {
		this.reviewerCompany = reviewerCompany;
	}

	public String getReviewerFeedback() {
		return reviewerFeedback;
	}

	public void setReviewerFeedback(String reviewerFeedback) {
		this.reviewerFeedback = reviewerFeedback;
	}
	
	
}
