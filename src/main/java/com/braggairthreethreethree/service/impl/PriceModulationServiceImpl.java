package com.braggairthreethreethree.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.braggairthreethreethree.dao.GenericDAO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.service.impl.GenericServiceImpl;
import com.braggairthreethreethree.dao.PriceModulationDAO;
import com.braggairthreethreethree.domain.PriceModulation;
import com.braggairthreethreethree.dto.PriceModulationDTO;
import com.braggairthreethreethree.dto.PriceModulationSearchDTO;
import com.braggairthreethreethree.dto.PriceModulationPageDTO;
import com.braggairthreethreethree.dto.PriceModulationConvertCriteriaDTO;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import com.braggairthreethreethree.service.PriceModulationService;
import com.braggairthreethreethree.util.ControllerUtils;


@Service
public class PriceModulationServiceImpl extends GenericServiceImpl<PriceModulation, Integer> implements PriceModulationService {

    private final static Logger logger = LoggerFactory.getLogger(PriceModulationServiceImpl.class);

	@Autowired
	PriceModulationDAO priceModulationDao;

	

	@Override
	public GenericDAO<PriceModulation, Integer> getDAO() {
		return (GenericDAO<PriceModulation, Integer>) priceModulationDao;
	}
	
	public List<PriceModulation> findAll () {
		List<PriceModulation> priceModulations = priceModulationDao.findAll();
		
		return priceModulations;	
		
	}

	public ResultDTO addPriceModulation(PriceModulationDTO priceModulationDTO, RequestDTO requestDTO) {

		PriceModulation priceModulation = new PriceModulation();

		priceModulation.setPriceModulationId(priceModulationDTO.getPriceModulationId());

		priceModulation.setDateStart(priceModulationDTO.getDateStart());

		priceModulation.setDateEnd(priceModulationDTO.getDateEnd());

		priceModulation.setRatePercentage(priceModulationDTO.getRatePercentage());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		priceModulation = priceModulationDao.save(priceModulation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PriceModulation> getAllPriceModulations(Pageable pageable) {
		return priceModulationDao.findAll(pageable);
	}

	public Page<PriceModulation> getAllPriceModulations(Specification<PriceModulation> spec, Pageable pageable) {
		return priceModulationDao.findAll(spec, pageable);
	}

	public ResponseEntity<PriceModulationPageDTO> getPriceModulations(PriceModulationSearchDTO priceModulationSearchDTO) {
	
			Integer priceModulationId = priceModulationSearchDTO.getPriceModulationId(); 
 			Date dateStart = priceModulationSearchDTO.getDateStart();
 			Date dateEnd = priceModulationSearchDTO.getDateEnd();
  			String sortBy = priceModulationSearchDTO.getSortBy();
			String sortOrder = priceModulationSearchDTO.getSortOrder();
			String searchQuery = priceModulationSearchDTO.getSearchQuery();
			Integer page = priceModulationSearchDTO.getPage();
			Integer size = priceModulationSearchDTO.getSize();

	        Specification<PriceModulation> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, priceModulationId, "priceModulationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, dateStart, "dateStart");
			
			spec = ControllerUtils.andIfNecessary(spec, dateEnd, "dateEnd");
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<PriceModulation> priceModulations = this.getAllPriceModulations(spec, pageable);
		
		//System.out.println(String.valueOf(priceModulations.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(priceModulations.getTotalPages()));
		
		List<PriceModulation> priceModulationsList = priceModulations.getContent();
		
		PriceModulationConvertCriteriaDTO convertCriteria = new PriceModulationConvertCriteriaDTO();
		List<PriceModulationDTO> priceModulationDTOs = this.convertPriceModulationsToPriceModulationDTOs(priceModulationsList,convertCriteria);
		
		PriceModulationPageDTO priceModulationPageDTO = new PriceModulationPageDTO();
		priceModulationPageDTO.setPriceModulations(priceModulationDTOs);
		priceModulationPageDTO.setTotalElements(priceModulations.getTotalElements());
		return ResponseEntity.ok(priceModulationPageDTO);
	}

	public List<PriceModulationDTO> convertPriceModulationsToPriceModulationDTOs(List<PriceModulation> priceModulations, PriceModulationConvertCriteriaDTO convertCriteria) {
		
		List<PriceModulationDTO> priceModulationDTOs = new ArrayList<PriceModulationDTO>();
		
		for (PriceModulation priceModulation : priceModulations) {
			priceModulationDTOs.add(convertPriceModulationToPriceModulationDTO(priceModulation,convertCriteria));
		}
		
		return priceModulationDTOs;

	}
	
	public PriceModulationDTO convertPriceModulationToPriceModulationDTO(PriceModulation priceModulation, PriceModulationConvertCriteriaDTO convertCriteria) {
		
		PriceModulationDTO priceModulationDTO = new PriceModulationDTO();

		priceModulationDTO.setPriceModulationId(priceModulation.getPriceModulationId());

		priceModulationDTO.setDateStart(priceModulation.getDateStart());

		priceModulationDTO.setDateEnd(priceModulation.getDateEnd());

		priceModulationDTO.setRatePercentage(priceModulation.getRatePercentage());
		
		return priceModulationDTO;
	}

	public ResultDTO updatePriceModulation(PriceModulationDTO priceModulationDTO, RequestDTO requestDTO) {
		
		PriceModulation priceModulation = priceModulationDao.getById(priceModulationDTO.getPriceModulationId());
		
		priceModulation.setPriceModulationId(ControllerUtils.setValue(priceModulation.getPriceModulationId(), priceModulationDTO.getPriceModulationId()));
		
		priceModulation.setDateStart(ControllerUtils.setValue(priceModulation.getDateStart(), priceModulationDTO.getDateStart()));
		
		priceModulation.setDateEnd(ControllerUtils.setValue(priceModulation.getDateEnd(), priceModulationDTO.getDateEnd()));
		
		priceModulation.setRatePercentage(ControllerUtils.setValue(priceModulation.getRatePercentage(), priceModulationDTO.getRatePercentage()));

        priceModulation = priceModulationDao.save(priceModulation);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PriceModulationDTO getPriceModulationDTOById(Integer priceModulationId) {
	
		PriceModulation priceModulation = priceModulationDao.getById(priceModulationId);
		
		PriceModulationConvertCriteriaDTO convertCriteria = new PriceModulationConvertCriteriaDTO();
		return(this.convertPriceModulationToPriceModulationDTO(priceModulation,convertCriteria));
	}

}
