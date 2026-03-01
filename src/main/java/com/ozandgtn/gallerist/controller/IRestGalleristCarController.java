package com.ozandgtn.gallerist.controller;

import java.util.List;

import com.ozandgtn.gallerist.dto.DtoGalleristCar;
import com.ozandgtn.gallerist.dto.DtoGalleristCarIU;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

public interface IRestGalleristCarController {
	
	public RootEntity<DtoGalleristCar> saveGalleristCar(@Valid @RequestBody DtoGalleristCarIU dtoGalleristCarIU);
	
	public RootEntity<List<DtoGalleristCar>> getAllGalleristCars();

}
