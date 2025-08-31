package com.braggairthreethreethree.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="payment_infos")
@Getter @Setter @NoArgsConstructor
public class PaymentInfo {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="payment_info_id")
	private Integer paymentInfoId;
    
  	@Column(name="card_number")
	private String cardNumber;
    
  	@Column(name="expiry_date")
	private String expiryDate;
    

}
