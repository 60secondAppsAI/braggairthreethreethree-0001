package com.braggairthreethreethree.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairthreethreethree.domain.ReservationRequest;
import com.braggairthreethreethree.dto.ReservationRequestDTO;
import com.braggairthreethreethree.dto.ReservationRequestSearchDTO;
import com.braggairthreethreethree.dto.ReservationRequestPageDTO;
import com.braggairthreethreethree.dto.ReservationRequestConvertCriteriaDTO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReservationRequestService extends GenericService<ReservationRequest, Integer> {

	List<ReservationRequest> findAll();

	ResultDTO addReservationRequest(ReservationRequestDTO reservationRequestDTO, RequestDTO requestDTO);

	ResultDTO updateReservationRequest(ReservationRequestDTO reservationRequestDTO, RequestDTO requestDTO);

    Page<ReservationRequest> getAllReservationRequests(Pageable pageable);

    Page<ReservationRequest> getAllReservationRequests(Specification<ReservationRequest> spec, Pageable pageable);

	ResponseEntity<ReservationRequestPageDTO> getReservationRequests(ReservationRequestSearchDTO reservationRequestSearchDTO);
	
	List<ReservationRequestDTO> convertReservationRequestsToReservationRequestDTOs(List<ReservationRequest> reservationRequests, ReservationRequestConvertCriteriaDTO convertCriteria);

	ReservationRequestDTO getReservationRequestDTOById(Integer reservationRequestId);



	
}
