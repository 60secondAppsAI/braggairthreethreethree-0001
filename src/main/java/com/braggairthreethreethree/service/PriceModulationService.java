package com.braggairthreethreethree.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairthreethreethree.domain.PriceModulation;
import com.braggairthreethreethree.dto.PriceModulationDTO;
import com.braggairthreethreethree.dto.PriceModulationSearchDTO;
import com.braggairthreethreethree.dto.PriceModulationPageDTO;
import com.braggairthreethreethree.dto.PriceModulationConvertCriteriaDTO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PriceModulationService extends GenericService<PriceModulation, Integer> {

	List<PriceModulation> findAll();

	ResultDTO addPriceModulation(PriceModulationDTO priceModulationDTO, RequestDTO requestDTO);

	ResultDTO updatePriceModulation(PriceModulationDTO priceModulationDTO, RequestDTO requestDTO);

    Page<PriceModulation> getAllPriceModulations(Pageable pageable);

    Page<PriceModulation> getAllPriceModulations(Specification<PriceModulation> spec, Pageable pageable);

	ResponseEntity<PriceModulationPageDTO> getPriceModulations(PriceModulationSearchDTO priceModulationSearchDTO);
	
	List<PriceModulationDTO> convertPriceModulationsToPriceModulationDTOs(List<PriceModulation> priceModulations, PriceModulationConvertCriteriaDTO convertCriteria);

	PriceModulationDTO getPriceModulationDTOById(Integer priceModulationId);



	
}
