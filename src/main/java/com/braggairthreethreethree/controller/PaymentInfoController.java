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

import com.braggairthreethreethree.domain.PaymentInfo;
import com.braggairthreethreethree.dto.PaymentInfoDTO;
import com.braggairthreethreethree.dto.PaymentInfoSearchDTO;
import com.braggairthreethreethree.dto.PaymentInfoPageDTO;
import com.braggairthreethreethree.service.PaymentInfoService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/paymentInfo")
@RestController
public class PaymentInfoController {

	private final static Logger logger = LoggerFactory.getLogger(PaymentInfoController.class);

	@Autowired
	PaymentInfoService paymentInfoService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PaymentInfo> getAll() {

		List<PaymentInfo> paymentInfos = paymentInfoService.findAll();
		
		return paymentInfos;	
	}

	@GetMapping(value = "/{paymentInfoId}")
	@ResponseBody
	public PaymentInfoDTO getPaymentInfo(@PathVariable Integer paymentInfoId) {
		
		return (paymentInfoService.getPaymentInfoDTOById(paymentInfoId));
	}

 	@RequestMapping(value = "/addPaymentInfo", method = RequestMethod.POST)
	public ResponseEntity<?> addPaymentInfo(@RequestBody PaymentInfoDTO paymentInfoDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = paymentInfoService.addPaymentInfo(paymentInfoDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/paymentInfos")
	public ResponseEntity<PaymentInfoPageDTO> getPaymentInfos(PaymentInfoSearchDTO paymentInfoSearchDTO) {
 
		return paymentInfoService.getPaymentInfos(paymentInfoSearchDTO);
	}	

	@RequestMapping(value = "/updatePaymentInfo", method = RequestMethod.POST)
	public ResponseEntity<?> updatePaymentInfo(@RequestBody PaymentInfoDTO paymentInfoDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = paymentInfoService.updatePaymentInfo(paymentInfoDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
