package com.ozandgtn.gallerist.service.ımpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozandgtn.gallerist.dto.DtoAccount;
import com.ozandgtn.gallerist.dto.DtoAddress;
import com.ozandgtn.gallerist.dto.DtoGallerist;
import com.ozandgtn.gallerist.dto.DtoGalleristIU;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.model.AccountEntity;
import com.ozandgtn.gallerist.model.AddressEntity;
import com.ozandgtn.gallerist.model.GalleristEntity;
import com.ozandgtn.gallerist.repository.AddressRepository;
import com.ozandgtn.gallerist.repository.GalleristRepository;
import com.ozandgtn.gallerist.service.IGalleristService;

@Service
public class GalleristServiceImpl implements IGalleristService{

	@Autowired
	private GalleristRepository galleristRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	
	private GalleristEntity creatGallerist(DtoGalleristIU dtoGalleristIU) {
		 Optional<AddressEntity> optAddress = addressRepository.findById(dtoGalleristIU.getAddressId());
		if (optAddress.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, dtoGalleristIU.getAddressId().toString()));
		}
		
		GalleristEntity gallerist = new GalleristEntity();
		gallerist.setCreateTime(new Date());
		BeanUtils.copyProperties(dtoGalleristIU, gallerist);
		gallerist.setAddressEntity(optAddress.get());
		return gallerist;
	}
	
	
	@Override
	public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU) {
		DtoGallerist dtoGallerist = new DtoGallerist();
		DtoAddress dtoAddress =new DtoAddress();
		GalleristEntity savedGallerist = galleristRepository.save(creatGallerist(dtoGalleristIU));
		BeanUtils.copyProperties(savedGallerist,dtoGallerist );
		BeanUtils.copyProperties(savedGallerist.getAddressEntity(),dtoAddress);
		dtoGallerist.setAddress(dtoAddress);
		return dtoGallerist ;
	}


	@Override
	public void deleteGallerist(Long id) {
		Optional<GalleristEntity> optGallerist = galleristRepository.findById(id);
		if (optGallerist.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		
		galleristRepository.deleteById(id);
	
	}
	
	public DtoGallerist convertToDto(GalleristEntity galleristEntity) {
		DtoGallerist dtoGallerist = new DtoGallerist();
		BeanUtils.copyProperties(galleristEntity, dtoGallerist);
		return dtoGallerist;
	}


	@Override
	public DtoGallerist updateGallerist(Long id, DtoGalleristIU dtoGalleristIU) {
		Optional<GalleristEntity> optGallerist = galleristRepository.findById(id);
		if (optGallerist.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		GalleristEntity gallerist = optGallerist.get();
		BeanUtils.copyProperties(dtoGalleristIU, gallerist);
		Optional<AddressEntity> optAddress = addressRepository.findById(dtoGalleristIU.getAddressId());
		if (optAddress.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		gallerist.setAddressEntity(optAddress.get());
		return convertToDto(galleristRepository.save(gallerist));
	}


	@Override
	public DtoGallerist getGalleristById(Long id) {
		Optional<GalleristEntity> optGallerist = galleristRepository.findById(id);
		if (optGallerist.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		return convertToDto(optGallerist.get());
	}


	@Override
	public List<DtoGallerist> getAllGallerist() {
		List<GalleristEntity> galleristList = galleristRepository.findAll();
		if (galleristList.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, ""));
		}
		List<DtoGallerist> dtoGalleristList = new ArrayList<>();
		for (GalleristEntity galleristEntity : galleristList) {
			DtoGallerist dtoGallerist = convertToDto(galleristEntity);
			dtoGalleristList.add(dtoGallerist);
		}
		return dtoGalleristList;
	}
	
	
	
	
	

}
