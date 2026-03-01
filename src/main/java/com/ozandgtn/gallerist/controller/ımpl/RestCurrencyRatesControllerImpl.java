package com.ozandgtn.gallerist.controller.ımpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ozandgtn.gallerist.controller.IRestCurrencyRatesController;
import com.ozandgtn.gallerist.controller.RestBaseController;
import com.ozandgtn.gallerist.controller.RootEntity;
import com.ozandgtn.gallerist.dto.CurrenyRatesResponse;
import com.ozandgtn.gallerist.service.ICurrencyRatesService;
@RestController
@RequestMapping("/rest/api/")
public class RestCurrencyRatesControllerImpl extends RestBaseController implements IRestCurrencyRatesController {

	@Autowired
	private ICurrencyRatesService currencyRatesService;
	
	@GetMapping("/currency-rates")
	@Override
	public RootEntity<CurrenyRatesResponse> getCurrencyRates(@RequestParam("startDate")  String startDate, @RequestParam("endDate") String endDate) {
		return ok(currencyRatesService.getCurrenyRates(startDate, endDate));
	}

	
	
}
