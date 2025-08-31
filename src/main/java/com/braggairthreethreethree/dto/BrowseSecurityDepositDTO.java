package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseSecurityDepositDTO {

	private Integer ownerId;

	private Integer securityDepositId;

	private Integer securityDepositStatus;
	
	private Integer nextOrPrevious;
}

