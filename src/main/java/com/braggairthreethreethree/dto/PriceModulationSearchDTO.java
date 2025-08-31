package com.braggairthreethreethree.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PriceModulationSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer priceModulationId;
	
	private Date dateStart;
	
	private Date dateEnd;
	
	private double ratePercentage;
	
}
