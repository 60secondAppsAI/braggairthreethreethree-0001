package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseVerificationDTO {

	private Integer ownerId;

	private Integer verificationId;

	private Integer verificationStatus;
	
	private Integer nextOrPrevious;
}

