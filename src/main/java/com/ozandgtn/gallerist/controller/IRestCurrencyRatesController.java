package com.ozandgtn.gallerist.controller;

import com.ozandgtn.gallerist.dto.CurrenyRatesResponse;

public interface IRestCurrencyRatesController {

	public RootEntity<CurrenyRatesResponse> getCurrencyRates(String startDate , String endDate);
}
