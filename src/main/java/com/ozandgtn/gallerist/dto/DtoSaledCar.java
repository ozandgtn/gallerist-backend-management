package com.ozandgtn.gallerist.dto;

import com.ozandgtn.gallerist.model.CarEntity;
import com.ozandgtn.gallerist.model.CustomerEntity;
import com.ozandgtn.gallerist.model.GalleristEntity;

import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoSaledCar extends DtoBase {
	
	@NotNull
	private DtoGallerist gallerist;
	
	@NotNull
	private DtoCar car;
	
	@NotNull
	private DtoCustomer customer;

}
