package com.ozandgtn.gallerist.service.ımpl;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Service;

import com.ozandgtn.gallerist.dto.AuthRequest;
import com.ozandgtn.gallerist.dto.AuthResponse;
import com.ozandgtn.gallerist.dto.DtoUser;
import com.ozandgtn.gallerist.dto.RefreshTokenRequest;
import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.jwt.JWTService;
import com.ozandgtn.gallerist.model.RefreshToken;
import com.ozandgtn.gallerist.model.UserEntity;
import com.ozandgtn.gallerist.repository.RefreshTokenRepository;
import com.ozandgtn.gallerist.repository.UserRepository;
import com.ozandgtn.gallerist.service.IAuthenticationService;


@Service
public class AuthenticationServiceImpl implements IAuthenticationService {

    private final SecurityFilterChain filterChain;

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private AuthenticationProvider authenticationProvider;
	
	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private RefreshTokenRepository refreshTokenRepository;

    AuthenticationServiceImpl(SecurityFilterChain filterChain) {
        this.filterChain = filterChain;
    }
	
	private RefreshToken createRefreshToken(UserEntity user) {
		RefreshToken refreshToken = new RefreshToken();
		refreshToken.setCreateTime(new Date());
		refreshToken.setExpireDate(new Date(System.currentTimeMillis()+ 1000*60*60*4));
		refreshToken.setRefreshToken(UUID.randomUUID().toString());
		refreshToken.setUser(user);
		return refreshToken;
		
	}
	
	private UserEntity createUser(AuthRequest input) {
		UserEntity user = new UserEntity();
		user.setCreateTime(new Date());
		user.setUsername(input.getUsername());
		user.setPassword(passwordEncoder.encode(input.getPassword()));
		return user;
	}
	
	@Override
	public DtoUser register(AuthRequest input) {
		UserEntity userEntity = createUser(input);
		userRepository.save(userEntity);
		DtoUser dtoUser = new DtoUser();
		BeanUtils.copyProperties(userEntity, dtoUser);
		return dtoUser;
	}

	@Override
	public AuthResponse authenticate(AuthRequest input) {
		try {
			UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(input.getUsername(),input.getPassword());
			authenticationProvider.authenticate(authenticationToken);
			Optional<UserEntity> optionalUser =  userRepository.findByUsername(input.getUsername());
			String accsessToken = jwtService.generateToken(optionalUser.get());
			RefreshToken refreshToken = createRefreshToken(optionalUser.get());
			RefreshToken savedRefreshToken =   refreshTokenRepository.save(refreshToken);
			return new AuthResponse(accsessToken, savedRefreshToken.getRefreshToken());
			
			
		} catch (Exception e) {
			throw new BaseException (new ErorrMessage(MessageType.USERNAME_OR_PASSWORD_INVALID , e.getMessage()));
		}
		
	}
	
	public boolean isValidRefreshToken(Date expireDate) { // REFRESH TOKEN HALA GEÇERLİ Mİ 
		return new Date().before(expireDate);
	}

	@Override
	public AuthResponse refreshToken(RefreshTokenRequest input) {
		Optional<RefreshToken> optRefreshToken = refreshTokenRepository.findByRefreshToken(input.getRefreshToken());
		if (optRefreshToken.isEmpty()) {
			throw new BaseException(new ErorrMessage(MessageType.REFRESH_TOKEN_NOT_FOUND, input.getRefreshToken()));
		}
		
		if (!isValidRefreshToken(optRefreshToken.get().getExpireDate())) {
			throw new BaseException(new ErorrMessage(MessageType.REFRESH_TOKEN_IS_EXPIRED , input.getRefreshToken()));
		}
		
		
		UserEntity user = optRefreshToken.get().getUser();
		String accsessToken = jwtService.generateToken(user);
		RefreshToken refreshToken = createRefreshToken(user);
		RefreshToken savedRefreshToken = refreshTokenRepository.save(refreshToken);
		
		return new AuthResponse(accsessToken, savedRefreshToken.getRefreshToken());
	}

	
	
	
	
	
	
	
	
}
