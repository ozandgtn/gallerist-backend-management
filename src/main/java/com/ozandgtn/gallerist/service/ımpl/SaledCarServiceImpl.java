package com.ozandgtn.gallerist.service.ımpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozandgtn.gallerist.dto.CurrenyRatesResponse;
import com.ozandgtn.gallerist.dto.DtoCar;
import com.ozandgtn.gallerist.dto.DtoCustomer;
import com.ozandgtn.gallerist.dto.DtoGallerist;
import com.ozandgtn.gallerist.dto.DtoSaledCar;
import com.ozandgtn.gallerist.dto.DtoSaledCarIU;
import com.ozandgtn.gallerist.enums.CarStatusType;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.model.CarEntity;
import com.ozandgtn.gallerist.model.CustomerEntity;
import com.ozandgtn.gallerist.model.SaledCarEntity;
import com.ozandgtn.gallerist.repository.CarRepository;
import com.ozandgtn.gallerist.repository.CustomerRepository;
import com.ozandgtn.gallerist.repository.GalleristRepository;
import com.ozandgtn.gallerist.repository.SaledCarRepository;
import com.ozandgtn.gallerist.service.ICurrencyRatesService;
import com.ozandgtn.gallerist.service.ISaledCarService;
import com.ozandgtn.gallerist.utils.DateUtils;


@Service
public class SaledCarServiceImpl implements ISaledCarService {
	
	@Autowired
	private SaledCarRepository saledCarRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private CarRepository carRepository;
	
	@Autowired
	private GalleristRepository galleristRepository;
	
	@Autowired
	private ICurrencyRatesService currencyRatesService;
	
	
	
	public BigDecimal convertCustomerAmountToUSD(CustomerEntity customerEntity) {
		CurrenyRatesResponse currenyRatesResponse = currencyRatesService.getCurrenyRates(DateUtils.getCurrentDate(new Date()), DateUtils.getCurrentDate(new Date()));
		BigDecimal usd =  new BigDecimal(currenyRatesResponse.getItems().get(0).getUsd());  
		BigDecimal customerUSDAmount = customerEntity.getAccountEntity().getAmount().divide(usd, 2, RoundingMode.HALF_UP);
		return customerUSDAmount;
	}
	
	public boolean checkCarStatus(Long carId) {
		Optional<CarEntity> optCar = carRepository.findById(carId);
		if (optCar.isPresent() && optCar.get().getCarStatusType().name().equals(CarStatusType.SALED.name())) {
			return false;
		}
		return true;
	}
	
	public BigDecimal remaingCustomerAmount(CustomerEntity customer , CarEntity car) {
		BigDecimal customerUSDAmount = convertCustomerAmountToUSD(customer);
		BigDecimal remaingCustomerUSDAmount = customerUSDAmount.subtract(car.getPrice());
		
		CurrenyRatesResponse currenyRatesResponse = currencyRatesService.getCurrenyRates(DateUtils.getCurrentDate(new Date()), DateUtils.getCurrentDate(new Date()));
		 BigDecimal usd = new BigDecimal(currenyRatesResponse.getItems().get(0).getUsd());
		return remaingCustomerUSDAmount.multiply(usd);
	}
	
	public boolean checkAmount(DtoSaledCarIU dtoSaledCarIU) {
		Optional<CustomerEntity> optCustomer = customerRepository.findById(dtoSaledCarIU.getCustomerId());
		if (optCustomer.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, dtoSaledCarIU.getCustomerId().toString()));
		}
		
		Optional<CarEntity> optCar = carRepository.findById(dtoSaledCarIU.getCarId());
		if (optCar.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, dtoSaledCarIU.getCarId().toString()));
		}
		
		BigDecimal customerUSDAmount = convertCustomerAmountToUSD(optCustomer.get());
		if (customerUSDAmount.compareTo(optCar.get().getPrice()) == 0 || customerUSDAmount.compareTo(optCar.get().getPrice()) > 0){
			return true;
		}
		return false;
	}
	
	
	private SaledCarEntity createSaledCar(DtoSaledCarIU dtoSaledCarIU) {
		SaledCarEntity saledCar = new SaledCarEntity();
		saledCar.setCreateTime(new Date());
		saledCar.setCustomer(customerRepository.findById(dtoSaledCarIU.getCustomerId()).orElse(null));
		saledCar.setGallerist(galleristRepository.findById(dtoSaledCarIU.getGalleristId()).orElse(null));
		saledCar.setCar(carRepository.findById(dtoSaledCarIU.getCarId()).orElse(null));
		return saledCar;
	}

	@Override
	public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU) {
	
		if (!checkCarStatus(dtoSaledCarIU.getCarId())) {
			throw new BaseException(new ErorrMessage(MessageType.CAR_STATUS_IS_ALREADY_SALED, dtoSaledCarIU.getCarId().toString()));
		}
		
		
		
		if (!checkAmount(dtoSaledCarIU)) {
			throw new BaseException(new ErorrMessage(MessageType.CUSTOMER_AMOUNT_IS_NOT_ENOUGH, ""));
		}
		
		
		SaledCarEntity savedSaledCar = saledCarRepository.save(createSaledCar(dtoSaledCarIU));
		CarEntity car = savedSaledCar.getCar();
		car.setCarStatusType(CarStatusType.SALED);
		carRepository.save(car);
		
		CustomerEntity customer = savedSaledCar.getCustomer();
		customer.getAccountEntity().setAmount(remaingCustomerAmount(customer, car));
		customerRepository.save(customer);
		return toDTO(savedSaledCar);
	}

	public DtoSaledCar toDTO(SaledCarEntity saledCar) {
		DtoSaledCar dtoSaledCar = new DtoSaledCar();
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoGallerist dtoGallerist = new DtoGallerist();
		DtoCar dtoCar = new DtoCar();
		
		BeanUtils.copyProperties(saledCar, dtoSaledCar);
		BeanUtils.copyProperties(saledCar.getCustomer(), dtoCustomer);
		BeanUtils.copyProperties(saledCar.getGallerist(), dtoGallerist);
		BeanUtils.copyProperties(saledCar.getCar(), dtoCar);
		
		dtoSaledCar.setCustomer(dtoCustomer);
		dtoSaledCar.setGallerist(dtoGallerist);
		dtoSaledCar.setCar(dtoCar);
		
		return dtoSaledCar;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
