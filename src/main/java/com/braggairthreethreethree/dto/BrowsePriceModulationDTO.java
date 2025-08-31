package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePriceModulationDTO {

	private Integer ownerId;

	private Integer priceModulationId;

	private Integer priceModulationStatus;
	
	private Integer nextOrPrevious;
}

