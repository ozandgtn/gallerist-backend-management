package com.ozandgtn.gallerist.service.ımpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozandgtn.gallerist.dto.DtoCar;
import com.ozandgtn.gallerist.dto.DtoCarIU;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.model.CarEntity;
import com.ozandgtn.gallerist.repository.CarRepository;
import com.ozandgtn.gallerist.service.ICarService;

@Service
public class CarServiceImpl implements ICarService {

	@Autowired
	private CarRepository carRepository;
	
	private CarEntity createCar(DtoCarIU dtoCarIU) {
		CarEntity carEntity = new CarEntity();
		carEntity.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoCarIU, carEntity);
		return carEntity;
	}
	
	
	@Override
	public DtoCar saveCar(DtoCarIU dtoCarIU) {
		DtoCar dtoCar = new DtoCar();
		CarEntity savedCar = carRepository.save(createCar(dtoCarIU));
		BeanUtils.copyProperties(savedCar, dtoCar);
		return dtoCar;
	}


	@Override
	public void deleteCar(Long id) {
		Optional<CarEntity> optCar = carRepository.findById(id);
		if (optCar.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		carRepository.deleteById(id);
	}
	
	public DtoCar convertToDto(CarEntity carEntity) {
		DtoCar dtoCar = new DtoCar();
		BeanUtils.copyProperties(carEntity, dtoCar);
		return dtoCar;
	}


	@Override
	public DtoCar updateCar(Long id, DtoCarIU dtoCarIU) {
		Optional<CarEntity> optCar = carRepository.findById(id);
		if (optCar.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		CarEntity car = optCar.get();
		BeanUtils.copyProperties(dtoCarIU, car);
		CarEntity savedCar = carRepository.save(car);
		return convertToDto(savedCar);
	}


	@Override
	public DtoCar getCarById(Long id) {
		Optional<CarEntity> optCar = carRepository.findById(id);
		if (optCar.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		return convertToDto(optCar.get());
	}


	@Override
	public List<DtoCar> getAllCars() {
		List<CarEntity> carList = carRepository.findAll();
		if (carList.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, ""));
		}
		List<DtoCar> dtoCarList = new ArrayList<>();
		for (CarEntity carEntity : carList) {
			DtoCar dtoCar = convertToDto(carEntity);
			dtoCarList.add(dtoCar);
		}
		
		return dtoCarList;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
