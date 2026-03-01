package com.ozandgtn.gallerist.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class DtoAddress extends DtoBase{

	
	private String city;
	
	
	private String district;
	
	
	private String neighborhood;
	
	
	private String street;
}
