package com.ozandgtn.gallerist.service;

import java.util.List;

import com.ozandgtn.gallerist.dto.DtoAccount;
import com.ozandgtn.gallerist.dto.DtoAccountIU;

public interface IAccountService {
	
	public DtoAccount saveAccount (DtoAccountIU dtoAccountIU);
	
	public void deleteAccount(Long id);
	
	public DtoAccount updateAccount (Long id , DtoAccountIU dtoAccountIU);
	
	public DtoAccount getAccountById(Long id);
	
	public List<DtoAccount> getAllAccounts();

}
