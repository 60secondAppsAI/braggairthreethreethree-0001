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

import com.braggairthreethreethree.domain.Payout;
import com.braggairthreethreethree.dto.PayoutDTO;
import com.braggairthreethreethree.dto.PayoutSearchDTO;
import com.braggairthreethreethree.dto.PayoutPageDTO;
import com.braggairthreethreethree.service.PayoutService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/payout")
@RestController
public class PayoutController {

	private final static Logger logger = LoggerFactory.getLogger(PayoutController.class);

	@Autowired
	PayoutService payoutService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Payout> getAll() {

		List<Payout> payouts = payoutService.findAll();
		
		return payouts;	
	}

	@GetMapping(value = "/{payoutId}")
	@ResponseBody
	public PayoutDTO getPayout(@PathVariable Integer payoutId) {
		
		return (payoutService.getPayoutDTOById(payoutId));
	}

 	@RequestMapping(value = "/addPayout", method = RequestMethod.POST)
	public ResponseEntity<?> addPayout(@RequestBody PayoutDTO payoutDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = payoutService.addPayout(payoutDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/payouts")
	public ResponseEntity<PayoutPageDTO> getPayouts(PayoutSearchDTO payoutSearchDTO) {
 
		return payoutService.getPayouts(payoutSearchDTO);
	}	

	@RequestMapping(value = "/updatePayout", method = RequestMethod.POST)
	public ResponseEntity<?> updatePayout(@RequestBody PayoutDTO payoutDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = payoutService.updatePayout(payoutDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
