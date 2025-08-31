package com.braggairthreethreethree.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairthreethreethree.domain.AmenityList;
import com.braggairthreethreethree.dto.AmenityListDTO;
import com.braggairthreethreethree.dto.AmenityListSearchDTO;
import com.braggairthreethreethree.dto.AmenityListPageDTO;
import com.braggairthreethreethree.dto.AmenityListConvertCriteriaDTO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AmenityListService extends GenericService<AmenityList, Integer> {

	List<AmenityList> findAll();

	ResultDTO addAmenityList(AmenityListDTO amenityListDTO, RequestDTO requestDTO);

	ResultDTO updateAmenityList(AmenityListDTO amenityListDTO, RequestDTO requestDTO);

    Page<AmenityList> getAllAmenityLists(Pageable pageable);

    Page<AmenityList> getAllAmenityLists(Specification<AmenityList> spec, Pageable pageable);

	ResponseEntity<AmenityListPageDTO> getAmenityLists(AmenityListSearchDTO amenityListSearchDTO);
	
	List<AmenityListDTO> convertAmenityListsToAmenityListDTOs(List<AmenityList> amenityLists, AmenityListConvertCriteriaDTO convertCriteria);

	AmenityListDTO getAmenityListDTOById(Integer amenityListId);



	
}
