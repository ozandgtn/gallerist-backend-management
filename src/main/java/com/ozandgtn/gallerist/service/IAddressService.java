package com.ozandgtn.gallerist.service;

import java.util.List;

import com.ozandgtn.gallerist.dto.DtoAddress;
import com.ozandgtn.gallerist.dto.DtoAddressIU;

public interface IAddressService {

	public DtoAddress saveAddress(DtoAddressIU dtoAddressIu);
	
	public void deleteAddress(Long id);
	
	public DtoAddress updateAddress(Long id , DtoAddressIU dtoAddressIU);
	
	public DtoAddress getAddressById(Long id);
	
	public List<DtoAddress> getAllAddresses();
	
}
