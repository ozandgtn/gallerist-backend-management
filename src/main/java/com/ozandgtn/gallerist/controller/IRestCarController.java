package com.ozandgtn.gallerist.controller;

import java.util.List;

import com.ozandgtn.gallerist.dto.DtoCar;
import com.ozandgtn.gallerist.dto.DtoCarIU;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

public interface IRestCarController {

	public RootEntity<DtoCar> saveCar(@Valid @RequestBody DtoCarIU dtoCarIU);
	
	public RootEntity<Void> deleteCar(Long id);
	
	public RootEntity<DtoCar> updateCar(Long id , DtoCarIU dtoCarIU);
	
	public RootEntity<DtoCar> getCarById(Long id);
	
	public RootEntity<List<DtoCar>> getAllCars();
}
