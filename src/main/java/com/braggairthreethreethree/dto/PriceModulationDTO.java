package com.braggairthreethreethree.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class PriceModulationDTO {

	private Integer priceModulationId;

	private Date dateStart;

	private Date dateEnd;

	private double ratePercentage;






}
