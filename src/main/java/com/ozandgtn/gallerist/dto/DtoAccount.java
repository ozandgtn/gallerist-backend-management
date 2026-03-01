package com.ozandgtn.gallerist.dto;

import java.math.BigDecimal;

import com.ozandgtn.gallerist.enums.CurrencyType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

public class DtoAccount extends DtoBase{
	
	
	private String accountNo;
	
	
	private String iban;
	
	
	private BigDecimal amount;
	
	
	private CurrencyType currencyType; // PARA BİRİMİNİN TÜRÜ


}
