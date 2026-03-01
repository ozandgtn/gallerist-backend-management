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

import com.ozandgtn.gallerist.controller.IRestAddressController;
import com.ozandgtn.gallerist.controller.RestBaseController;
import com.ozandgtn.gallerist.controller.RootEntity;
import com.ozandgtn.gallerist.dto.DtoAddress;
import com.ozandgtn.gallerist.dto.DtoAddressIU;
import com.ozandgtn.gallerist.service.IAddressService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/address")
public class RestAddressControllerImpl extends RestBaseController implements IRestAddressController{

	@Autowired
	private IAddressService addressService;
	
	@PostMapping("/save")
	@Override
	public RootEntity<DtoAddress> saveAddress(@Valid @RequestBody DtoAddressIU dtoAddressIU) {
		return ok(addressService.saveAddress(dtoAddressIU)) ;
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteAddress(@PathVariable(name="id") Long id) {
		addressService.deleteAddress(id);
		return ok(null);
	}

	@PutMapping("/update/{id}")
	@Override
	public RootEntity<DtoAddress> updateAddress(@PathVariable(name = "id") Long id,@RequestBody  DtoAddressIU dtoAddressIU) {
		return ok(addressService.updateAddress(id, dtoAddressIU));
	}

	@GetMapping("/list/{id}")
	@Override
	public RootEntity<DtoAddress> getAddressById(@PathVariable(name = "id") Long id) {
		return ok(addressService.getAddressById(id));
	}

	@GetMapping("/list")
	@Override
	public RootEntity<List<DtoAddress>> getAllAdreeses() {
		return ok(addressService.getAllAddresses());
	}
	
	
	
	

}
