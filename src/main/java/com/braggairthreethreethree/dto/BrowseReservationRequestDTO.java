package com.braggairthreethreethree.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseReservationRequestDTO {

	private Integer ownerId;

	private Integer reservationRequestId;

	private Integer reservationRequestStatus;
	
	private Integer nextOrPrevious;
}

