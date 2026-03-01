package com.ozandgtn.gallerist.controller;

import com.ozandgtn.gallerist.dto.AuthRequest;
import com.ozandgtn.gallerist.dto.AuthResponse;
import com.ozandgtn.gallerist.dto.DtoUser;
import com.ozandgtn.gallerist.dto.RefreshTokenRequest;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

public interface IRestAuthenticationController {

	
	public RootEntity<DtoUser> register (@Valid @RequestBody AuthRequest input);
	
	public RootEntity <AuthResponse> authenticate (@Valid @RequestBody AuthRequest input) ;
	
	public RootEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest input);
	
}
