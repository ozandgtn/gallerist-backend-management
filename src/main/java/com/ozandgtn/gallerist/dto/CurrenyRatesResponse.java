package com.ozandgtn.gallerist.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CurrenyRatesResponse {

	private Integer totalCount;
	
	private List<CurrenyRatesItems> items;  
	
}
