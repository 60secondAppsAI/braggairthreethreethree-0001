package com.braggairthreethreethree.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.braggairthreethreethree.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairthreethreethree.domain.PriceModulation;
import com.braggairthreethreethree.dto.PriceModulationDTO;
import com.braggairthreethreethree.dto.PriceModulationSearchDTO;
import com.braggairthreethreethree.dto.PriceModulationPageDTO;
import com.braggairthreethreethree.service.PriceModulationService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/priceModulation")
@RestController
public class PriceModulationController {

	private final static Logger logger = LoggerFactory.getLogger(PriceModulationController.class);

	@Autowired
	PriceModulationService priceModulationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PriceModulation> getAll() {

		List<PriceModulation> priceModulations = priceModulationService.findAll();
		
		return priceModulations;	
	}

	@GetMapping(value = "/{priceModulationId}")
	@ResponseBody
	public PriceModulationDTO getPriceModulation(@PathVariable Integer priceModulationId) {
		
		return (priceModulationService.getPriceModulationDTOById(priceModulationId));
	}

 	@RequestMapping(value = "/addPriceModulation", method = RequestMethod.POST)
	public ResponseEntity<?> addPriceModulation(@RequestBody PriceModulationDTO priceModulationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = priceModulationService.addPriceModulation(priceModulationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/priceModulations")
	public ResponseEntity<PriceModulationPageDTO> getPriceModulations(PriceModulationSearchDTO priceModulationSearchDTO) {
 
		return priceModulationService.getPriceModulations(priceModulationSearchDTO);
	}	

	@RequestMapping(value = "/updatePriceModulation", method = RequestMethod.POST)
	public ResponseEntity<?> updatePriceModulation(@RequestBody PriceModulationDTO priceModulationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = priceModulationService.updatePriceModulation(priceModulationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
