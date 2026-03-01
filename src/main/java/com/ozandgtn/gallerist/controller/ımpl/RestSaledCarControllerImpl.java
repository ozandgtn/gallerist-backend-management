package com.ozandgtn.gallerist.controller.ımpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozandgtn.gallerist.controller.IRestSaledCarController;
import com.ozandgtn.gallerist.controller.RestBaseController;
import com.ozandgtn.gallerist.controller.RootEntity;
import com.ozandgtn.gallerist.dto.DtoSaledCar;
import com.ozandgtn.gallerist.dto.DtoSaledCarIU;
import com.ozandgtn.gallerist.service.ISaledCarService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/saled-car")
public class RestSaledCarControllerImpl extends RestBaseController implements IRestSaledCarController {

	@Autowired
	private ISaledCarService saledCarService;
	

	@PostMapping("/save")
	@Override
	public RootEntity<DtoSaledCar> buyCar(@Valid @RequestBody DtoSaledCarIU dtoSaledCarIU) {
		return ok(saledCarService.buyCar(dtoSaledCarIU));
	}
	
	

	
}
