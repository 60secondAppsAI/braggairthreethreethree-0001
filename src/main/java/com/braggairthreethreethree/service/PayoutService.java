package com.braggairthreethreethree.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairthreethreethree.domain.Payout;
import com.braggairthreethreethree.dto.PayoutDTO;
import com.braggairthreethreethree.dto.PayoutSearchDTO;
import com.braggairthreethreethree.dto.PayoutPageDTO;
import com.braggairthreethreethree.dto.PayoutConvertCriteriaDTO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PayoutService extends GenericService<Payout, Integer> {

	List<Payout> findAll();

	ResultDTO addPayout(PayoutDTO payoutDTO, RequestDTO requestDTO);

	ResultDTO updatePayout(PayoutDTO payoutDTO, RequestDTO requestDTO);

    Page<Payout> getAllPayouts(Pageable pageable);

    Page<Payout> getAllPayouts(Specification<Payout> spec, Pageable pageable);

	ResponseEntity<PayoutPageDTO> getPayouts(PayoutSearchDTO payoutSearchDTO);
	
	List<PayoutDTO> convertPayoutsToPayoutDTOs(List<Payout> payouts, PayoutConvertCriteriaDTO convertCriteria);

	PayoutDTO getPayoutDTOById(Integer payoutId);



	
}
