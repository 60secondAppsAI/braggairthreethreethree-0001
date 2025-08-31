package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseLocationDTO {

	private Integer ownerId;

	private Integer locationId;

	private Integer locationStatus;
	
	private Integer nextOrPrevious;
}

