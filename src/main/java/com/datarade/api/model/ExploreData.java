package com.datarade.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "explore_data_master")
public class ExploreData {

	@Id
	@SequenceGenerator(name = "Data_ID_GENERATOR", sequenceName = "Data_ID_SEQ", initialValue = 1, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Data_ID_GENERATOR")
	@Column(name = "data_id", unique = true, nullable = false)
	private Integer DataId;
	
	@Column(name = "data_text")
	private String DataText;

	

	public ExploreData(Integer dataId, String dataText) {
		super();
		DataId = dataId;
		DataText = dataText;
	}

	public Integer getDataId() {
		return DataId;
	}

	public void setDataId(Integer dataId) {
		DataId = dataId;
	}

	public String getDataText() {
		return DataText;
	}

	public void setDataText(String dataText) {
		DataText = dataText;
	}
	
	


}
