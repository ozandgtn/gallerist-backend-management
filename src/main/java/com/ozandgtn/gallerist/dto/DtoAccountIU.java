package com.ozandgtn.gallerist.dto;

import java.math.BigDecimal;

import com.ozandgtn.gallerist.enums.CurrencyType;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoAccountIU {

	@NotEmpty
	private String accountNo;
	
	@NotEmpty
	private String iban;
	
	@NotNull
	private BigDecimal amount;
	
	@NotNull
	private CurrencyType currencyType; // PARA BİRİMİNİN TÜRÜ

}
