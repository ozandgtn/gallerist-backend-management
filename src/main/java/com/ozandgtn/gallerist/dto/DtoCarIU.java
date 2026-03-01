package com.ozandgtn.gallerist.dto;

import java.math.BigDecimal;

import com.ozandgtn.gallerist.enums.CarStatusType;
import com.ozandgtn.gallerist.enums.CurrencyType;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class DtoCarIU {
	
	@NotNull
	private String plaka;
	
	@NotNull
	private String brand;
	
	@NotNull
	private String model;
	
	@NotNull
	private Integer productionYear;
	
	@NotNull
	private BigDecimal price;
	
	@NotNull
	private CurrencyType currencyType;
	
	@NotNull
	private BigDecimal damagePrice ;  // HASAR KAYDI
	
	@NotNull
	private CarStatusType carStatusType;

}
