package com.ozandgtn.gallerist.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CurrenyRatesItems {

	@JsonProperty("Tarih")
	private String date;
	
	@JsonProperty("TP_DK_USD_A")
	private String usd;
	
}
