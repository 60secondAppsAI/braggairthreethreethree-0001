package com.braggairthreethreethree.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairthreethreethree.domain.SecurityDeposit;
import com.braggairthreethreethree.dto.SecurityDepositDTO;
import com.braggairthreethreethree.dto.SecurityDepositSearchDTO;
import com.braggairthreethreethree.dto.SecurityDepositPageDTO;
import com.braggairthreethreethree.dto.SecurityDepositConvertCriteriaDTO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SecurityDepositService extends GenericService<SecurityDeposit, Integer> {

	List<SecurityDeposit> findAll();

	ResultDTO addSecurityDeposit(SecurityDepositDTO securityDepositDTO, RequestDTO requestDTO);

	ResultDTO updateSecurityDeposit(SecurityDepositDTO securityDepositDTO, RequestDTO requestDTO);

    Page<SecurityDeposit> getAllSecurityDeposits(Pageable pageable);

    Page<SecurityDeposit> getAllSecurityDeposits(Specification<SecurityDeposit> spec, Pageable pageable);

	ResponseEntity<SecurityDepositPageDTO> getSecurityDeposits(SecurityDepositSearchDTO securityDepositSearchDTO);
	
	List<SecurityDepositDTO> convertSecurityDepositsToSecurityDepositDTOs(List<SecurityDeposit> securityDeposits, SecurityDepositConvertCriteriaDTO convertCriteria);

	SecurityDepositDTO getSecurityDepositDTOById(Integer securityDepositId);



	
}
