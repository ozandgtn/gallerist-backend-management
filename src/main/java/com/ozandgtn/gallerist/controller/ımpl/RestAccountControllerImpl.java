package com.ozandgtn.gallerist.controller.ımpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozandgtn.gallerist.controller.IRestAccountController;
import com.ozandgtn.gallerist.controller.RestBaseController;
import com.ozandgtn.gallerist.controller.RootEntity;
import com.ozandgtn.gallerist.dto.DtoAccount;
import com.ozandgtn.gallerist.dto.DtoAccountIU;
import com.ozandgtn.gallerist.service.IAccountService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/account")
public class RestAccountControllerImpl  extends RestBaseController implements IRestAccountController {

	@Autowired
	private IAccountService accountService;
	
	
	
	@Override
	@PostMapping("/save")
	public RootEntity<DtoAccount> saveAccount(@Valid @RequestBody DtoAccountIU dtoAccountIU) {
		return ok(accountService.saveAccount(dtoAccountIU));
	}



	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteAccount(@PathVariable(name = "id") Long id) {
		accountService.deleteAccount(id);
		return ok(null);
	}



	@PutMapping("/update/{id}")
	@Override
	public RootEntity<DtoAccount> updateAccount(@PathVariable(name = "id") Long id, @RequestBody DtoAccountIU dtoAccountIU) {
		return ok(accountService.updateAccount(id, dtoAccountIU));
	}



	@GetMapping("/list/{id}")
	@Override
	public RootEntity<DtoAccount> getAccountById(@PathVariable(name = "id") Long id) {
		return ok(accountService.getAccountById(id));
	}



	@GetMapping("/list")
	@Override
	public RootEntity<List<DtoAccount>> getAllAccounts() {
		return ok(accountService.getAllAccounts());
	}



	

	
	
	
	
}
