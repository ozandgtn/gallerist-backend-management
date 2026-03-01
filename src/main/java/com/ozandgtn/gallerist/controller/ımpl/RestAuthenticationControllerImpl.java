package com.ozandgtn.gallerist.controller.ımpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozandgtn.gallerist.controller.IRestAuthenticationController;
import com.ozandgtn.gallerist.controller.RestBaseController;
import com.ozandgtn.gallerist.controller.RootEntity;
import com.ozandgtn.gallerist.dto.AuthRequest;
import com.ozandgtn.gallerist.dto.AuthResponse;
import com.ozandgtn.gallerist.dto.DtoUser;
import com.ozandgtn.gallerist.dto.RefreshTokenRequest;
import com.ozandgtn.gallerist.service.IAuthenticationService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
public class RestAuthenticationControllerImpl extends RestBaseController implements IRestAuthenticationController {

	@Autowired
	private IAuthenticationService authenticationService;
	
	
	@PostMapping("/register")
	@Override
	public RootEntity<DtoUser> register(@Valid @RequestBody AuthRequest input) {
		return ok(authenticationService.register(input));
	}


	@PostMapping("/authenticate")
	@Override
	public RootEntity<AuthResponse> authenticate(@Valid @RequestBody  AuthRequest input) {
		return ok(authenticationService.authenticate(input));
	}


	@PostMapping("/refreshToken")
	@Override
	public RootEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest input) {
		return ok(authenticationService.refreshToken(input));
	}
	

}
