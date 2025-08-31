package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePayoutDTO {

	private Integer ownerId;

	private Integer payoutId;

	private Integer payoutStatus;
	
	private Integer nextOrPrevious;
}

