package com.ozandgtn.gallerist.service.ımpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozandgtn.gallerist.dto.DtoAddress;
import com.ozandgtn.gallerist.dto.DtoAddressIU;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.model.AccountEntity;
import com.ozandgtn.gallerist.model.AddressEntity;
import com.ozandgtn.gallerist.repository.AccountRepository;
import com.ozandgtn.gallerist.repository.AddressRepository;
import com.ozandgtn.gallerist.service.IAddressService;

@Service
public class AddressServiceImpl implements IAddressService{

    private final AccountRepository accountRepository;

	@Autowired
	private AddressRepository addressRepository;

    AddressServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }
	
	private AddressEntity createAddress(DtoAddressIU dtoAddressIU) {
		AddressEntity address = new AddressEntity();
		address.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoAddressIU, address);
		return address;
	}
	
	
	@Override
	public DtoAddress saveAddress(DtoAddressIU dtoAddressIu) {
		DtoAddress dtoAddress = new DtoAddress();
		AddressEntity savedAddress = addressRepository.save(createAddress(dtoAddressIu)); 
		BeanUtils.copyProperties(savedAddress, dtoAddress);
		return dtoAddress;
	}


	@Override
	public void deleteAddress(Long id) {
	      Optional<AddressEntity> optAddress = addressRepository.findById(id);	
	      if (optAddress.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
	      addressRepository.deleteById(id);
	}

	public DtoAddress convertToDto(AddressEntity addressEntity) {
		DtoAddress dtoAddress = new DtoAddress();
		BeanUtils.copyProperties(dtoAddress, addressEntity);
		return dtoAddress;
	}

	@Override
	public DtoAddress updateAddress(Long id, DtoAddressIU dtoAddressIU) {
		Optional<AddressEntity> optAddress = addressRepository.findById(id);
		if (optAddress.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		AddressEntity address = optAddress.get();
		BeanUtils.copyProperties(dtoAddressIU, address);
		AddressEntity savedAddress = addressRepository.save(address);
		return convertToDto(savedAddress);
	}

	@Override
	public DtoAddress getAddressById(Long id) {
		Optional<AddressEntity> optAddress = addressRepository.findById(id);
		if (optAddress.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		return convertToDto(optAddress.get());
	}

	@Override
	public List<DtoAddress> getAllAddresses() {
		List<AddressEntity> addressList = addressRepository.findAll();
		if (addressList.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, ""));
		}
		List<DtoAddress> dtoAddressList = new ArrayList<>();
		for (AddressEntity addressEntity : addressList) {
			DtoAddress dtoAddress = convertToDto(addressEntity);
			dtoAddressList.add(dtoAddress);
		}
		return dtoAddressList;
	}
	
	
	
	
	
	
	
	

}
