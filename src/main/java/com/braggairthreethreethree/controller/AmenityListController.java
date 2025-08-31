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

import com.braggairthreethreethree.domain.AmenityList;
import com.braggairthreethreethree.dto.AmenityListDTO;
import com.braggairthreethreethree.dto.AmenityListSearchDTO;
import com.braggairthreethreethree.dto.AmenityListPageDTO;
import com.braggairthreethreethree.service.AmenityListService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/amenityList")
@RestController
public class AmenityListController {

	private final static Logger logger = LoggerFactory.getLogger(AmenityListController.class);

	@Autowired
	AmenityListService amenityListService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<AmenityList> getAll() {

		List<AmenityList> amenityLists = amenityListService.findAll();
		
		return amenityLists;	
	}

	@GetMapping(value = "/{amenityListId}")
	@ResponseBody
	public AmenityListDTO getAmenityList(@PathVariable Integer amenityListId) {
		
		return (amenityListService.getAmenityListDTOById(amenityListId));
	}

 	@RequestMapping(value = "/addAmenityList", method = RequestMethod.POST)
	public ResponseEntity<?> addAmenityList(@RequestBody AmenityListDTO amenityListDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = amenityListService.addAmenityList(amenityListDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/amenityLists")
	public ResponseEntity<AmenityListPageDTO> getAmenityLists(AmenityListSearchDTO amenityListSearchDTO) {
 
		return amenityListService.getAmenityLists(amenityListSearchDTO);
	}	

	@RequestMapping(value = "/updateAmenityList", method = RequestMethod.POST)
	public ResponseEntity<?> updateAmenityList(@RequestBody AmenityListDTO amenityListDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = amenityListService.updateAmenityList(amenityListDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
