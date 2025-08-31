package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePaymentInfoDTO {

	private Integer ownerId;

	private Integer paymentInfoId;

	private Integer paymentInfoStatus;
	
	private Integer nextOrPrevious;
}

