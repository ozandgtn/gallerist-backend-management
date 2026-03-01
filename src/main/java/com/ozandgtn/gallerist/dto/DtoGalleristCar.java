package com.ozandgtn.gallerist.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoGalleristCar extends DtoBase{

	@NotNull
	private DtoGallerist DtoGallerist;

	@NotNull
	private DtoCar DtoCar;
	
	
}
