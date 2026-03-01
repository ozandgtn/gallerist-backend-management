package com.ozandgtn.gallerist.controller;

import com.ozandgtn.gallerist.dto.DtoSaledCar;
import com.ozandgtn.gallerist.dto.DtoSaledCarIU;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

public interface IRestSaledCarController {

	public RootEntity<DtoSaledCar> buyCar(@Valid @RequestBody DtoSaledCarIU dtoSaledCarIU);
}
