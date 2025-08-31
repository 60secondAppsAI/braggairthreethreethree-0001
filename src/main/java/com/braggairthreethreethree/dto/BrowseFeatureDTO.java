package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseFeatureDTO {

	private Integer ownerId;

	private Integer featureId;

	private Integer featureStatus;
	
	private Integer nextOrPrevious;
}

