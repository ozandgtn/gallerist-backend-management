package com.ozandgtn.gallerist.service.ımpl;

import java.net.http.HttpHeaders;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ozandgtn.gallerist.dto.CurrenyRatesResponse;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.service.ICurrencyRatesService;

@Service
public class CurrencyRatesServiceImpl implements ICurrencyRatesService {

	@Override
	public CurrenyRatesResponse getCurrenyRates(String startDate, String endDate) {
		String rootUrl = "https://evds3.tcmb.gov.tr/igmevdsms-dis/";
		String series = "TP.DK.USD.A";
		String type = "json";
		String endpoint=rootUrl+"series="+series+"&startDate="+startDate+"&endDate="+endDate+"&type="+type;
	    //https://evds3.tcmb.gov.tr/igmevdsms-dis/series=TP.DK.USD.A&startDate=25-02-2026&endDate=25-02-2026&type=json
		
		org.springframework.http.HttpHeaders httpHeaders = new org.springframework.http.HttpHeaders();
		httpHeaders.set("key", "your_key");
		
		HttpEntity<?> httpEntity = new HttpEntity<>(httpHeaders);
		RestTemplate restTemplate = new RestTemplate();
		try {
			ResponseEntity<CurrenyRatesResponse> response = restTemplate.exchange(endpoint, HttpMethod.GET ,httpEntity ,
					new ParameterizedTypeReference<CurrenyRatesResponse>() {
		} );
			if (response.getStatusCode().is2xxSuccessful()) {
				return response.getBody();
			}
		} catch (Exception e) {
			throw new BaseException(new ErorrMessage(MessageType.CURRENY_RATES_IS_OCCURED ,e.getMessage()));
		}
		
		return null;
	}
	
	
	
	

}
