package com.ozandgtn.gallerist.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AuthResponse { //Giriş yapam sınıfı/yanıtı

	private  String accessToken;
	
	private String refreshToken;
	
}
