package com.ozandgtn.gallerist.service;

import com.ozandgtn.gallerist.dto.DtoSaledCar;
import com.ozandgtn.gallerist.dto.DtoSaledCarIU;

public interface ISaledCarService {
	
	public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU);

}
