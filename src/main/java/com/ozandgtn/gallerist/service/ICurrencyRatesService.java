package com.ozandgtn.gallerist.service;

import com.ozandgtn.gallerist.dto.CurrenyRatesResponse;

public interface ICurrencyRatesService {
	
	public CurrenyRatesResponse getCurrenyRates(String startDate , String endDate);

}
