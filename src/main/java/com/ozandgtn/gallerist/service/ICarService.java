package com.ozandgtn.gallerist.service;

import java.util.List;

import com.ozandgtn.gallerist.dto.DtoCar;
import com.ozandgtn.gallerist.dto.DtoCarIU;
import com.ozandgtn.gallerist.model.CarEntity;

public interface ICarService {
	
	public DtoCar saveCar(DtoCarIU dtoCarIU);
	
	public void deleteCar(Long id);
	
	public DtoCar updateCar(Long id , DtoCarIU dtoCarIU);
	
	public DtoCar getCarById(Long id);
	
	public List<DtoCar> getAllCars();

	public DtoCar convertToDto(CarEntity car);

}
