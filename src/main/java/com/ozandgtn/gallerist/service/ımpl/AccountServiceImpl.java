package com.ozandgtn.gallerist.service.ımpl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ozandgtn.gallerist.dto.DtoAccount;
import com.ozandgtn.gallerist.dto.DtoAccountIU;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.model.AccountEntity;
import com.ozandgtn.gallerist.repository.AccountRepository;
import com.ozandgtn.gallerist.service.IAccountService;

@Service
public class AccountServiceImpl implements IAccountService {

	@Autowired
	private AccountRepository accountRepository;
	
	private AccountEntity creatAccount (DtoAccountIU dtoAccountIU) {
		AccountEntity account = new AccountEntity();
		account.setCreateTime(new Date());
		
		BeanUtils.copyProperties(dtoAccountIU, account);
		return account;
	}
	
	@Override
	public DtoAccount saveAccount(DtoAccountIU dtoAccountIU) {
		DtoAccount dtoAccount = new DtoAccount();
		AccountEntity savedAccount = accountRepository.save(creatAccount(dtoAccountIU));
		BeanUtils.copyProperties(savedAccount, dtoAccount);
		return dtoAccount;
	}
	
	

	@Override
	public void deleteAccount(Long id) {
	  Optional<AccountEntity> optAccount = accountRepository.findById(id);
		if (optAccount.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		accountRepository.deleteById(id);
	}
	
	public DtoAccount convertToDto(AccountEntity accountEntity) {
		DtoAccount dtoAccount = new DtoAccount();
		BeanUtils.copyProperties(accountEntity, dtoAccount);
		return dtoAccount;
	}

	@Override
	public DtoAccount updateAccount(Long id, DtoAccountIU dtoAccountIU) {
		Optional<AccountEntity> optAccount = accountRepository.findById(id);
		if (optAccount.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
		}
		AccountEntity account = optAccount.get();
		BeanUtils.copyProperties(dtoAccountIU, account);
		AccountEntity savedAccount = accountRepository.save(account);
		return convertToDto(savedAccount); // saved account dto olarak döner.
	}

	@Override
	public DtoAccount getAccountById(Long id) {
		 Optional<AccountEntity> optAccount = accountRepository.findById(id);
		 if (optAccount.isEmpty()) {
				throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, id.toString()));
			}
		return convertToDto(optAccount.get());
	}

	@Override
	public List<DtoAccount> getAllAccounts() {
		List<AccountEntity> accountList = accountRepository.findAll();
		if (accountList.isEmpty() ) {
			throw new BaseException(new ErorrMessage(MessageType.NO_RECORD_EXIST, ""));
		}
		List<DtoAccount> dtoAccountList = new ArrayList<>();
		for (AccountEntity accountEntity : accountList) {  // accountList ->  accountEntity
			DtoAccount dtoAccount = convertToDto(accountEntity);
			dtoAccountList.add(dtoAccount);
		}
		
		return dtoAccountList;
	}
	
	
	
	

}
