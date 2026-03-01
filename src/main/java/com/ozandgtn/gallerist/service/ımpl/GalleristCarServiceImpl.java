package com.ozandgtn.gallerist.service.ımpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozandgtn.gallerist.dto.DtoAddress;
import com.ozandgtn.gallerist.dto.DtoCar;
import com.ozandgtn.gallerist.dto.DtoGallerist;
import com.ozandgtn.gallerist.dto.DtoGalleristCar;
import com.ozandgtn.gallerist.dto.DtoGalleristCarIU;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.model.CarEntity;
import com.ozandgtn.gallerist.model.GalleristCarEntity;
import com.ozandgtn.gallerist.model.GalleristEntity;
import com.ozandgtn.gallerist.repository.CarRepository;
import com.ozandgtn.gallerist.repository.GalleristCarReposityory;
import com.ozandgtn.gallerist.repository.GalleristRepository;
import com.ozandgtn.gallerist.service.ICarService;
import com.ozandgtn.gallerist.service.IGalleristCarService;
import com.ozandgtn.gallerist.service.IGalleristService;

@Service
public class GalleristCarServiceImpl implements IGalleristCarService{

	@Autowired
	private GalleristCarReposityory galleristCarReposityory;
	
	@Autowired
	private CarRepository carRepository;
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	@Autowired
	private ICarService carService; 

	@Autowired
	private IGalleristService galleristService; 
	
	
	private GalleristCarEntity creatGalleristCar(DtoGalleristCarIU dtoGalleristCarIU) {
		  Optional<CarEntity> optCar = carRepository.findById(dtoGalleristCarIU.getCarId());
		  if (optCar.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getCarId().toString()));
		}
		Optional<GalleristEntity> optGallerist = galleristRepository.findById(dtoGalleristCarIU.getGalleristId());
		if (optGallerist.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, dtoGalleristCarIU.getGalleristId().toString()));
		}
		GalleristCarEntity galleristCar = new GalleristCarEntity();
		galleristCar.setCreateTime(new Date());
		BeanUtils.copyProperties(dtoGalleristCarIU, galleristCar);
		galleristCar.setGallerist(optGallerist.get());
		galleristCar.setCar(optCar.get());
		
		return galleristCar;
	}
	
	
	@Override
	public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU) {
		DtoGalleristCar dtoGalleristCar = new DtoGalleristCar();
		DtoGallerist dtoGallerist = new DtoGallerist();
		DtoCar dtoCar = new DtoCar();
		
		DtoAddress dtoAddress = new DtoAddress();
		
		GalleristCarEntity savedGalleristCar = galleristCarReposityory.save(creatGalleristCar(dtoGalleristCarIU));
		BeanUtils.copyProperties(savedGalleristCar, dtoGalleristCar);
		BeanUtils.copyProperties(savedGalleristCar.getGallerist(), dtoGallerist);
		BeanUtils.copyProperties(savedGalleristCar.getGallerist().getAddressEntity(), dtoAddress);
		BeanUtils.copyProperties(savedGalleristCar.getCar(), dtoCar);
		dtoGallerist.setAddress(dtoAddress);
		dtoGalleristCar.setDtoGallerist(dtoGallerist);
		dtoGalleristCar.setDtoCar(dtoCar);
		return dtoGalleristCar;
	}
	
	public DtoGalleristCar convertToDto(GalleristCarEntity galleristCarEntity) {
		DtoGalleristCar dtoGalleristCar = new DtoGalleristCar();
		BeanUtils.copyProperties(galleristCarEntity, dtoGalleristCar); // galleristCarEntity->dtoGalleristCar
		if (galleristCarEntity.getCar() != null) {
			dtoGalleristCar.setDtoCar(carService.convertToDto(galleristCarEntity.getCar()));
		}if (galleristCarEntity.getGallerist() != null) {
	        dtoGalleristCar.setDtoGallerist(galleristService.convertToDto(galleristCarEntity.getGallerist()));
	    }	
		return dtoGalleristCar;
	}


	@Override
	public List<DtoGalleristCar> getAllGalleristCars() {
		List<GalleristCarEntity> galleristList = galleristCarReposityory.findAll();
		if (galleristList.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, ""));
		}
		List<DtoGalleristCar> dtoGalleristCarsList = new ArrayList<>();
		for (GalleristCarEntity galleristCarEntity : galleristList) {
			DtoGalleristCar dtoGalleristCar = convertToDto(galleristCarEntity);
			dtoGalleristCarsList.add(dtoGalleristCar);
		}
		return dtoGalleristCarsList;
	}
	
	

}
