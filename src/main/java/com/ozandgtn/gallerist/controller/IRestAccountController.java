package com.ozandgtn.gallerist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;

import com.ozandgtn.gallerist.dto.DtoAccount;
import com.ozandgtn.gallerist.dto.DtoAccountIU;

import jakarta.validation.Valid;

public interface IRestAccountController {

	public RootEntity<DtoAccount> saveAccount(@Valid @RequestBody DtoAccountIU dtoAccountIU);
	
	public RootEntity<Void> deleteAccount(Long id);
	
	public RootEntity<DtoAccount> updateAccount (Long id , DtoAccountIU dtoAccountIU);
	
	public RootEntity<DtoAccount> getAccountById(Long id);
	
	public RootEntity<List<DtoAccount>> getAllAccounts();
}
