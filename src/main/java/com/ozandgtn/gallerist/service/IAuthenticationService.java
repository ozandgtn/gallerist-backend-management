package com.ozandgtn.gallerist.service;

import com.ozandgtn.gallerist.dto.AuthRequest;
import com.ozandgtn.gallerist.dto.AuthResponse;
import com.ozandgtn.gallerist.dto.DtoUser;
import com.ozandgtn.gallerist.dto.RefreshTokenRequest;
import com.ozandgtn.gallerist.model.RefreshToken;

public interface IAuthenticationService {

	public DtoUser register(AuthRequest request);
	
	public AuthResponse authenticate(AuthRequest input);
	
	public AuthResponse refreshToken(RefreshTokenRequest input);
	
}
