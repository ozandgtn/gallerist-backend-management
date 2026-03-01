package com.ozandgtn.gallerist.controller;

import com.ozandgtn.gallerist.dto.DtoAccount;
import com.ozandgtn.gallerist.dto.DtoAccountIU;
import com.ozandgtn.gallerist.dto.DtoCustomer;
import com.ozandgtn.gallerist.dto.DtoCustomerIU;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

public interface IRestCustomerController {
	
	public RootEntity<DtoCustomer> saveCustomer(@Valid @RequestBody  DtoCustomerIU dtoCustomerIU);
	
	public RootEntity<Void> deleteCar(Long id);
	
	public RootEntity<DtoCustomer> updateCustomer (Long id ,  DtoCustomerIU dtoCustomerIU);
	
	public RootEntity<DtoCustomer> getCustomerById(Long id);
	
	public RootEntity<List<DtoCustomer>> getAllCustomers();

}
