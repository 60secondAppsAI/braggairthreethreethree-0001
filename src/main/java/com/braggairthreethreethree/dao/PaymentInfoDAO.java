package com.braggairthreethreethree.dao;

import java.util.List;
import java.util.Date;

import com.braggairthreethreethree.dao.GenericDAO;
import com.braggairthreethreethree.domain.PaymentInfo;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface PaymentInfoDAO extends GenericDAO<PaymentInfo, Integer> {
  
	List<PaymentInfo> findAll();
	


}

