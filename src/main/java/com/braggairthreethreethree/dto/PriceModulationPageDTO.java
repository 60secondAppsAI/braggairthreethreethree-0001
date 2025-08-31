package com.braggairthreethreethree.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PriceModulationPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<PriceModulationDTO> priceModulations;
}





