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
@Table(name="price_modulations")
@Getter @Setter @NoArgsConstructor
public class PriceModulation {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="price_modulation_id")
	private Integer priceModulationId;
    
  	@Column(name="date_start")
	private Date dateStart;
    
  	@Column(name="date_end")
	private Date dateEnd;
    
  	@Column(name="rate_percentage")
	private double ratePercentage;
    

}
