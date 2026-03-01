package com.ozandgtn.gallerist.config;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;
import com.ozandgtn.gallerist.model.UserEntity;
import com.ozandgtn.gallerist.repository.UserRepository;

@Configuration
public class AppConfig {

	@Autowired
	private UserRepository userRepository;

	@Bean
	public UserDetailsService userDetailsService() {
		return new UserDetailsService() {
			@Override
			public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
				Optional<UserEntity> optional = userRepository.findByUsername(username);
				if (optional.isEmpty()) {
					throw new BaseException(new ErorrMessage(MessageType.USERNAME_NOT_FOUND, username));
				} else {
					return optional.get();
				}
			}

		};
	}

	@Bean
	public AuthenticationProvider authenticationProvider () {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService());
	    daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());
	    return daoAuthenticationProvider;
		
		
	}
   
	
	
	 @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)   throws Exception {
		
		return authenticationConfiguration.getAuthenticationManager();
	}
	
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
