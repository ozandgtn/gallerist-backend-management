package com.ozandgtn.gallerist.service;

import java.util.List;

import com.ozandgtn.gallerist.dto.DtoGalleristCar;
import com.ozandgtn.gallerist.dto.DtoGalleristCarIU;

public interface IGalleristCarService {
	
	public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
	
	public List<DtoGalleristCar> getAllGalleristCars();

}
