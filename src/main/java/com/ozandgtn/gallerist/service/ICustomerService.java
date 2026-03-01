package com.ozandgtn.gallerist.service;

import java.util.List;

import com.ozandgtn.gallerist.dto.DtoCustomer;
import com.ozandgtn.gallerist.dto.DtoCustomerIU;

public interface ICustomerService {
	
	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);

	public void deleteCustomer(Long id);
	
	public DtoCustomer updateCustomer (Long id , DtoCustomerIU dtoCustomerIU);
	
	public DtoCustomer getCustomerById (Long id);
	
	public List<DtoCustomer> getAllCustomers();
}
