package com.braggairthreethreethree.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairthreethreethree.domain.Verification;
import com.braggairthreethreethree.dto.VerificationDTO;
import com.braggairthreethreethree.dto.VerificationSearchDTO;
import com.braggairthreethreethree.dto.VerificationPageDTO;
import com.braggairthreethreethree.dto.VerificationConvertCriteriaDTO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface VerificationService extends GenericService<Verification, Integer> {

	List<Verification> findAll();

	ResultDTO addVerification(VerificationDTO verificationDTO, RequestDTO requestDTO);

	ResultDTO updateVerification(VerificationDTO verificationDTO, RequestDTO requestDTO);

    Page<Verification> getAllVerifications(Pageable pageable);

    Page<Verification> getAllVerifications(Specification<Verification> spec, Pageable pageable);

	ResponseEntity<VerificationPageDTO> getVerifications(VerificationSearchDTO verificationSearchDTO);
	
	List<VerificationDTO> convertVerificationsToVerificationDTOs(List<Verification> verifications, VerificationConvertCriteriaDTO convertCriteria);

	VerificationDTO getVerificationDTOById(Integer verificationId);



	
}
