package com.ozandgtn.gallerist.service.ımpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozandgtn.gallerist.dto.DtoAccount;
import com.ozandgtn.gallerist.dto.DtoAddress;
import com.ozandgtn.gallerist.dto.DtoCustomer;
import com.ozandgtn.gallerist.dto.DtoCustomerIU;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.model.AccountEntity;
import com.ozandgtn.gallerist.model.AddressEntity;
import com.ozandgtn.gallerist.model.CustomerEntity;
import com.ozandgtn.gallerist.repository.AccountRepository;
import com.ozandgtn.gallerist.repository.AddressRepository;
import com.ozandgtn.gallerist.repository.CustomerRepository;
import com.ozandgtn.gallerist.service.ICustomerService;

@Service
public class CustomerServiceImpl implements ICustomerService{


	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private AddressRepository addressRepository;
	
	@Autowired
	private AccountRepository accountRepository;

	
	private CustomerEntity createCustomer(DtoCustomerIU dtoCustomerIU) {
		Optional<AddressEntity> optAddress = addressRepository.findById(dtoCustomerIU.getAddressId());
		if (optAddress.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, dtoCustomerIU.getAddressId().toString()));
		}
		Optional<AccountEntity> optAccount = accountRepository.findById(dtoCustomerIU.getAccountId());
		if (optAccount.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, dtoCustomerIU.getAccountId().toString()));
		}
		
		CustomerEntity customer = new CustomerEntity();
		customer.setCreateTime(new Date());
		BeanUtils.copyProperties(dtoCustomerIU, customer);
		customer.setAddressEntity(optAddress.get());
		customer.setAccountEntity(optAccount.get());
		return customer;
	}
	
	@Override
	public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {
		DtoCustomer dtoCustomer = new DtoCustomer();
		DtoAddress dtoAddress = new DtoAddress();
		DtoAccount dtoAccount = new DtoAccount();
		CustomerEntity savedCustomer = customerRepository.save(createCustomer(dtoCustomerIU));
		BeanUtils.copyProperties(savedCustomer, dtoCustomer );
		BeanUtils.copyProperties(savedCustomer.getAddressEntity(), dtoAddress);
		BeanUtils.copyProperties(savedCustomer.getAccountEntity(), dtoAccount);
		dtoCustomer.setDtoAddress(dtoAddress);
		dtoCustomer.setDtoAccount(dtoAccount);
		return dtoCustomer;
		
	}

	@Override
	public void deleteCustomer(Long id) {
		Optional<CustomerEntity> optCustomer = customerRepository.findById(id);
		if (optCustomer.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		
		customerRepository.delete(optCustomer.get());
	}
	
	
	public DtoCustomer convertToDto(CustomerEntity customerEntity) {
		DtoCustomer dtoCustomer = new DtoCustomer();
		BeanUtils.copyProperties(customerEntity, dtoCustomer);
		return dtoCustomer;
	}

	@Override
	public DtoCustomer updateCustomer(Long id, DtoCustomerIU dtoCustomerIU) {
		Optional<CustomerEntity> optCustomer = customerRepository.findById(id);
		if (optCustomer.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		CustomerEntity customer = optCustomer.get();
		BeanUtils.copyProperties(dtoCustomerIU, customer);
		Optional<AddressEntity> optAddress = addressRepository.findById(dtoCustomerIU.getAddressId());
		if (optAddress.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		customer.setAddressEntity(optAddress.get());
		Optional<AccountEntity> optAccount = accountRepository.findById(dtoCustomerIU.getAccountId());
		if (optAccount.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST,dtoCustomerIU.getAccountId().toString()));
		}
		customer.setAccountEntity(optAccount.get());
		return convertToDto(customerRepository.save(customer));
	}

	@Override
	public DtoCustomer getCustomerById(Long id) {
		Optional<CustomerEntity> optCustomer = customerRepository.findById(id);
		if (optCustomer.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		return convertToDto(optCustomer.get());
	}

	@Override
	public List<DtoCustomer> getAllCustomers() {
		List<CustomerEntity> customerList = customerRepository.findAll();
		if (customerList.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, ""));
		}
		List<DtoCustomer> dtoCustomersList = new ArrayList<>();
		for (CustomerEntity customerEntity : customerList) {
			DtoCustomer dtoCustomer = convertToDto(customerEntity);
			dtoCustomersList.add(dtoCustomer);
		}
		return dtoCustomersList;
	}
	
	

	
	
	
}
