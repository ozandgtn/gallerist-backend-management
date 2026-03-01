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

import com.ozandgtn.gallerist.controller.IRestCustomerController;
import com.ozandgtn.gallerist.controller.RestBaseController;
import com.ozandgtn.gallerist.controller.RootEntity;
import com.ozandgtn.gallerist.dto.DtoCustomer;
import com.ozandgtn.gallerist.dto.DtoCustomerIU;
import com.ozandgtn.gallerist.repository.CustomerRepository;
import com.ozandgtn.gallerist.service.ICustomerService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/customer")
public class RestCustomerControllerImpl extends RestBaseController implements IRestCustomerController{

    private final CustomerRepository customerRepository;

	@Autowired
	private ICustomerService customerService;

    RestCustomerControllerImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
	
	@PostMapping("/save")
	@Override
	public RootEntity<DtoCustomer> saveCustomer(@Valid @RequestBody DtoCustomerIU dtoCustomerIU) {
		return ok(customerService.saveCustomer(dtoCustomerIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteCar(@PathVariable(name = "id") Long id) {
		customerService.deleteCustomer(id);
		return ok(null);
	}

	@PutMapping("/update/{id}")
	@Override
	public RootEntity<DtoCustomer> updateCustomer(@PathVariable(name = "id") Long id,@RequestBody DtoCustomerIU dtoCustomerIU) {
		return ok(customerService.updateCustomer(id, dtoCustomerIU));
	}

	@GetMapping("/list/{id}")
	@Override
	public RootEntity<DtoCustomer> getCustomerById(@PathVariable(name="id") Long id) {
		return ok(customerService.getCustomerById(id));
	}

	@GetMapping("/list")
	@Override
	public RootEntity<List<DtoCustomer>> getAllCustomers() {
		return ok(customerService.getAllCustomers()) ;
	}

	
	

	
	
}
