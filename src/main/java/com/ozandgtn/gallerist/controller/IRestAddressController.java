package com.ozandgtn.gallerist.controller;

import com.ozandgtn.gallerist.dto.DtoAddress;
import com.ozandgtn.gallerist.dto.DtoAddressIU;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

public interface IRestAddressController {
	
	public RootEntity<DtoAddress> saveAddress(@Valid @RequestBody DtoAddressIU dtoAddressIU);  // İçerisinde asıl veriyi (DtoAddress) ve 
	                                                                        //meta bilgileri (hata, durum kodu) barındıran standart cevap zarfımızdır.
	
	public RootEntity<Void> deleteAddress(Long id);
	
	public RootEntity<DtoAddress> updateAddress(Long id , DtoAddressIU dtoAddressIU);
	
	public RootEntity<DtoAddress> getAddressById(Long id);
	
	public RootEntity<List<DtoAddress>> getAllAdreeses();

}
