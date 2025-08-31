package com.braggairthreethreethree.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairthreethreethree.domain.Feature;
import com.braggairthreethreethree.dto.FeatureDTO;
import com.braggairthreethreethree.dto.FeatureSearchDTO;
import com.braggairthreethreethree.dto.FeaturePageDTO;
import com.braggairthreethreethree.dto.FeatureConvertCriteriaDTO;
import com.braggairthreethreethree.service.GenericService;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FeatureService extends GenericService<Feature, Integer> {

	List<Feature> findAll();

	ResultDTO addFeature(FeatureDTO featureDTO, RequestDTO requestDTO);

	ResultDTO updateFeature(FeatureDTO featureDTO, RequestDTO requestDTO);

    Page<Feature> getAllFeatures(Pageable pageable);

    Page<Feature> getAllFeatures(Specification<Feature> spec, Pageable pageable);

	ResponseEntity<FeaturePageDTO> getFeatures(FeatureSearchDTO featureSearchDTO);
	
	List<FeatureDTO> convertFeaturesToFeatureDTOs(List<Feature> features, FeatureConvertCriteriaDTO convertCriteria);

	FeatureDTO getFeatureDTOById(Integer featureId);



	
}
