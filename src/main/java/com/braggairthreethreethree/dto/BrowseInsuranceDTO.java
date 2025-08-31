package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseInsuranceDTO {

	private Integer ownerId;

	private Integer insuranceId;

	private Integer insuranceStatus;
	
	private Integer nextOrPrevious;
}

