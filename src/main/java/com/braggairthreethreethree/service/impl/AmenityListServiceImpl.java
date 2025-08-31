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
import com.braggairthreethreethree.dao.AmenityListDAO;
import com.braggairthreethreethree.domain.AmenityList;
import com.braggairthreethreethree.dto.AmenityListDTO;
import com.braggairthreethreethree.dto.AmenityListSearchDTO;
import com.braggairthreethreethree.dto.AmenityListPageDTO;
import com.braggairthreethreethree.dto.AmenityListConvertCriteriaDTO;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import com.braggairthreethreethree.service.AmenityListService;
import com.braggairthreethreethree.util.ControllerUtils;


@Service
public class AmenityListServiceImpl extends GenericServiceImpl<AmenityList, Integer> implements AmenityListService {

    private final static Logger logger = LoggerFactory.getLogger(AmenityListServiceImpl.class);

	@Autowired
	AmenityListDAO amenityListDao;

	

	@Override
	public GenericDAO<AmenityList, Integer> getDAO() {
		return (GenericDAO<AmenityList, Integer>) amenityListDao;
	}
	
	public List<AmenityList> findAll () {
		List<AmenityList> amenityLists = amenityListDao.findAll();
		
		return amenityLists;	
		
	}

	public ResultDTO addAmenityList(AmenityListDTO amenityListDTO, RequestDTO requestDTO) {

		AmenityList amenityList = new AmenityList();

		amenityList.setAmenityListId(amenityListDTO.getAmenityListId());

		amenityList.setAmenityName(amenityListDTO.getAmenityName());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		amenityList = amenityListDao.save(amenityList);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<AmenityList> getAllAmenityLists(Pageable pageable) {
		return amenityListDao.findAll(pageable);
	}

	public Page<AmenityList> getAllAmenityLists(Specification<AmenityList> spec, Pageable pageable) {
		return amenityListDao.findAll(spec, pageable);
	}

	public ResponseEntity<AmenityListPageDTO> getAmenityLists(AmenityListSearchDTO amenityListSearchDTO) {
	
			Integer amenityListId = amenityListSearchDTO.getAmenityListId(); 
 			String amenityName = amenityListSearchDTO.getAmenityName(); 
 			String sortBy = amenityListSearchDTO.getSortBy();
			String sortOrder = amenityListSearchDTO.getSortOrder();
			String searchQuery = amenityListSearchDTO.getSearchQuery();
			Integer page = amenityListSearchDTO.getPage();
			Integer size = amenityListSearchDTO.getSize();

	        Specification<AmenityList> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, amenityListId, "amenityListId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, amenityName, "amenityName"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("amenityName")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<AmenityList> amenityLists = this.getAllAmenityLists(spec, pageable);
		
		//System.out.println(String.valueOf(amenityLists.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(amenityLists.getTotalPages()));
		
		List<AmenityList> amenityListsList = amenityLists.getContent();
		
		AmenityListConvertCriteriaDTO convertCriteria = new AmenityListConvertCriteriaDTO();
		List<AmenityListDTO> amenityListDTOs = this.convertAmenityListsToAmenityListDTOs(amenityListsList,convertCriteria);
		
		AmenityListPageDTO amenityListPageDTO = new AmenityListPageDTO();
		amenityListPageDTO.setAmenityLists(amenityListDTOs);
		amenityListPageDTO.setTotalElements(amenityLists.getTotalElements());
		return ResponseEntity.ok(amenityListPageDTO);
	}

	public List<AmenityListDTO> convertAmenityListsToAmenityListDTOs(List<AmenityList> amenityLists, AmenityListConvertCriteriaDTO convertCriteria) {
		
		List<AmenityListDTO> amenityListDTOs = new ArrayList<AmenityListDTO>();
		
		for (AmenityList amenityList : amenityLists) {
			amenityListDTOs.add(convertAmenityListToAmenityListDTO(amenityList,convertCriteria));
		}
		
		return amenityListDTOs;

	}
	
	public AmenityListDTO convertAmenityListToAmenityListDTO(AmenityList amenityList, AmenityListConvertCriteriaDTO convertCriteria) {
		
		AmenityListDTO amenityListDTO = new AmenityListDTO();

		amenityListDTO.setAmenityListId(amenityList.getAmenityListId());

		amenityListDTO.setAmenityName(amenityList.getAmenityName());
		
		return amenityListDTO;
	}

	public ResultDTO updateAmenityList(AmenityListDTO amenityListDTO, RequestDTO requestDTO) {
		
		AmenityList amenityList = amenityListDao.getById(amenityListDTO.getAmenityListId());
		
		amenityList.setAmenityListId(ControllerUtils.setValue(amenityList.getAmenityListId(), amenityListDTO.getAmenityListId()));
		
		amenityList.setAmenityName(ControllerUtils.setValue(amenityList.getAmenityName(), amenityListDTO.getAmenityName()));

        amenityList = amenityListDao.save(amenityList);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AmenityListDTO getAmenityListDTOById(Integer amenityListId) {
	
		AmenityList amenityList = amenityListDao.getById(amenityListId);
		
		AmenityListConvertCriteriaDTO convertCriteria = new AmenityListConvertCriteriaDTO();
		return(this.convertAmenityListToAmenityListDTO(amenityList,convertCriteria));
	}

}
