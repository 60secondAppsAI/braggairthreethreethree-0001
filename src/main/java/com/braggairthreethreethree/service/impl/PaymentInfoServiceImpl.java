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
import com.braggairthreethreethree.dao.PaymentInfoDAO;
import com.braggairthreethreethree.domain.PaymentInfo;
import com.braggairthreethreethree.dto.PaymentInfoDTO;
import com.braggairthreethreethree.dto.PaymentInfoSearchDTO;
import com.braggairthreethreethree.dto.PaymentInfoPageDTO;
import com.braggairthreethreethree.dto.PaymentInfoConvertCriteriaDTO;
import com.braggairthreethreethree.dto.common.RequestDTO;
import com.braggairthreethreethree.dto.common.ResultDTO;
import com.braggairthreethreethree.service.PaymentInfoService;
import com.braggairthreethreethree.util.ControllerUtils;


@Service
public class PaymentInfoServiceImpl extends GenericServiceImpl<PaymentInfo, Integer> implements PaymentInfoService {

    private final static Logger logger = LoggerFactory.getLogger(PaymentInfoServiceImpl.class);

	@Autowired
	PaymentInfoDAO paymentInfoDao;

	

	@Override
	public GenericDAO<PaymentInfo, Integer> getDAO() {
		return (GenericDAO<PaymentInfo, Integer>) paymentInfoDao;
	}
	
	public List<PaymentInfo> findAll () {
		List<PaymentInfo> paymentInfos = paymentInfoDao.findAll();
		
		return paymentInfos;	
		
	}

	public ResultDTO addPaymentInfo(PaymentInfoDTO paymentInfoDTO, RequestDTO requestDTO) {

		PaymentInfo paymentInfo = new PaymentInfo();

		paymentInfo.setPaymentInfoId(paymentInfoDTO.getPaymentInfoId());

		paymentInfo.setCardNumber(paymentInfoDTO.getCardNumber());

		paymentInfo.setExpiryDate(paymentInfoDTO.getExpiryDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		paymentInfo = paymentInfoDao.save(paymentInfo);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PaymentInfo> getAllPaymentInfos(Pageable pageable) {
		return paymentInfoDao.findAll(pageable);
	}

	public Page<PaymentInfo> getAllPaymentInfos(Specification<PaymentInfo> spec, Pageable pageable) {
		return paymentInfoDao.findAll(spec, pageable);
	}

	public ResponseEntity<PaymentInfoPageDTO> getPaymentInfos(PaymentInfoSearchDTO paymentInfoSearchDTO) {
	
			Integer paymentInfoId = paymentInfoSearchDTO.getPaymentInfoId(); 
 			String cardNumber = paymentInfoSearchDTO.getCardNumber(); 
 			String expiryDate = paymentInfoSearchDTO.getExpiryDate(); 
 			String sortBy = paymentInfoSearchDTO.getSortBy();
			String sortOrder = paymentInfoSearchDTO.getSortOrder();
			String searchQuery = paymentInfoSearchDTO.getSearchQuery();
			Integer page = paymentInfoSearchDTO.getPage();
			Integer size = paymentInfoSearchDTO.getSize();

	        Specification<PaymentInfo> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, paymentInfoId, "paymentInfoId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cardNumber, "cardNumber"); 
			
			spec = ControllerUtils.andIfNecessary(spec, expiryDate, "expiryDate"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("cardNumber")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("expiryDate")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<PaymentInfo> paymentInfos = this.getAllPaymentInfos(spec, pageable);
		
		//System.out.println(String.valueOf(paymentInfos.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(paymentInfos.getTotalPages()));
		
		List<PaymentInfo> paymentInfosList = paymentInfos.getContent();
		
		PaymentInfoConvertCriteriaDTO convertCriteria = new PaymentInfoConvertCriteriaDTO();
		List<PaymentInfoDTO> paymentInfoDTOs = this.convertPaymentInfosToPaymentInfoDTOs(paymentInfosList,convertCriteria);
		
		PaymentInfoPageDTO paymentInfoPageDTO = new PaymentInfoPageDTO();
		paymentInfoPageDTO.setPaymentInfos(paymentInfoDTOs);
		paymentInfoPageDTO.setTotalElements(paymentInfos.getTotalElements());
		return ResponseEntity.ok(paymentInfoPageDTO);
	}

	public List<PaymentInfoDTO> convertPaymentInfosToPaymentInfoDTOs(List<PaymentInfo> paymentInfos, PaymentInfoConvertCriteriaDTO convertCriteria) {
		
		List<PaymentInfoDTO> paymentInfoDTOs = new ArrayList<PaymentInfoDTO>();
		
		for (PaymentInfo paymentInfo : paymentInfos) {
			paymentInfoDTOs.add(convertPaymentInfoToPaymentInfoDTO(paymentInfo,convertCriteria));
		}
		
		return paymentInfoDTOs;

	}
	
	public PaymentInfoDTO convertPaymentInfoToPaymentInfoDTO(PaymentInfo paymentInfo, PaymentInfoConvertCriteriaDTO convertCriteria) {
		
		PaymentInfoDTO paymentInfoDTO = new PaymentInfoDTO();

		paymentInfoDTO.setPaymentInfoId(paymentInfo.getPaymentInfoId());

		paymentInfoDTO.setCardNumber(paymentInfo.getCardNumber());

		paymentInfoDTO.setExpiryDate(paymentInfo.getExpiryDate());
		
		return paymentInfoDTO;
	}

	public ResultDTO updatePaymentInfo(PaymentInfoDTO paymentInfoDTO, RequestDTO requestDTO) {
		
		PaymentInfo paymentInfo = paymentInfoDao.getById(paymentInfoDTO.getPaymentInfoId());
		
		paymentInfo.setPaymentInfoId(ControllerUtils.setValue(paymentInfo.getPaymentInfoId(), paymentInfoDTO.getPaymentInfoId()));
		
		paymentInfo.setCardNumber(ControllerUtils.setValue(paymentInfo.getCardNumber(), paymentInfoDTO.getCardNumber()));
		
		paymentInfo.setExpiryDate(ControllerUtils.setValue(paymentInfo.getExpiryDate(), paymentInfoDTO.getExpiryDate()));

        paymentInfo = paymentInfoDao.save(paymentInfo);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PaymentInfoDTO getPaymentInfoDTOById(Integer paymentInfoId) {
	
		PaymentInfo paymentInfo = paymentInfoDao.getById(paymentInfoId);
		
		PaymentInfoConvertCriteriaDTO convertCriteria = new PaymentInfoConvertCriteriaDTO();
		return(this.convertPaymentInfoToPaymentInfoDTO(paymentInfo,convertCriteria));
	}

}
