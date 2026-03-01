package com.ozandgtn.gallerist.dto;

import java.math.BigDecimal;

import com.ozandgtn.gallerist.enums.CarStatusType;
import com.ozandgtn.gallerist.enums.CurrencyType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoCar extends DtoBase {
	
	
	private String plaka;
	
	
	private String brand;
	
	
	private String model;
	
	
	private Integer productionYear;
	
	
	private BigDecimal price;
	
	
	
	private CurrencyType currencyType;
	
	
	private BigDecimal damagePrice ;  // HASAR KAYDI
	
	
	
	private CarStatusType carStatusType;

}
