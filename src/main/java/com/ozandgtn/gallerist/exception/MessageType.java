package com.ozandgtn.gallerist.exception;

import lombok.Getter;

@Getter
public enum MessageType {

	NO_RECORD_EXIST("1004", "KAYIT BULUNAMADI"),
	TOKEN_IS_EXPIRED("1005" , "TOKENİN SÜRESİ DOLDU"),
	GENERAL_EXCEPTION("9999", "GENEL BİR HATA OLUŞTU"),
	USERNAME_NOT_FOUND("1006" , "USERNAME BULUNAMADI"),
	USERNAME_OR_PASSWORD_INVALID("1007" , "KULLANICI ADI VEYA ŞİFRE GEÇERSİZ"),
	REFRESH_TOKEN_NOT_FOUND("1008" , "REFRESH TOKEN BULUNAMADI"),
	REFRESH_TOKEN_IS_EXPIRED("1009" , "REFRESH TOKENIN SÜRESİ BİTMİŞTİR"),
	CURRENY_RATES_IS_OCCURED("1010" , "DÖVİZ KURU ALINAMADI"),
	CAR_STATUS_IS_ALREADY_SALED("1012" , "ARABA ZATEN SATILMIŞ"),
	CUSTOMER_AMOUNT_IS_NOT_ENOUGH("1011" , "MÜŞTERİNİN PARASI YETERLİ DEĞİL");
	

	private String code;

	private String message;

	MessageType(String code, String message){ // "KAYIT BULUNAMADI" , "GENEL BİR HATA OLUŞTU"
		this.code = code;
		this.message = message;

	}
}
