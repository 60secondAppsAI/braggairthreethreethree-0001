package com.braggairthreethreethree.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairthreethreethree.domain.PaymentInfo;
import com.braggairthreethreethree.dto.PaymentInfoDTO;
import com.braggairthreethreethree.dto.PaymentInfoSearchDTO;
import com.braggairthreethreethree.dto.PaymentInfoPageDTO;
import com.braggairthreethreethree.dto.PaymentInfoConvertCriteriaDTO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PaymentInfoService extends GenericService<PaymentInfo, Integer> {

	List<PaymentInfo> findAll();

	ResultDTO addPaymentInfo(PaymentInfoDTO paymentInfoDTO, RequestDTO requestDTO);

	ResultDTO updatePaymentInfo(PaymentInfoDTO paymentInfoDTO, RequestDTO requestDTO);

    Page<PaymentInfo> getAllPaymentInfos(Pageable pageable);

    Page<PaymentInfo> getAllPaymentInfos(Specification<PaymentInfo> spec, Pageable pageable);

	ResponseEntity<PaymentInfoPageDTO> getPaymentInfos(PaymentInfoSearchDTO paymentInfoSearchDTO);
	
	List<PaymentInfoDTO> convertPaymentInfosToPaymentInfoDTOs(List<PaymentInfo> paymentInfos, PaymentInfoConvertCriteriaDTO convertCriteria);

	PaymentInfoDTO getPaymentInfoDTOById(Integer paymentInfoId);



	
}
