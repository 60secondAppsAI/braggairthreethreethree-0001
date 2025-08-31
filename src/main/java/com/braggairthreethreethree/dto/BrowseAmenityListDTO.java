package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAmenityListDTO {

	private Integer ownerId;

	private Integer amenityListId;

	private Integer amenityListStatus;
	
	private Integer nextOrPrevious;
}

