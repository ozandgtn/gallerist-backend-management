package com.ozandgtn.gallerist.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ozandgtn.gallerist.model.RefreshToken;
import com.ozandgtn.gallerist.model.UserEntity;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long>{

	RefreshToken save(UserEntity userEntity);
	
	Optional<RefreshToken>  findByRefreshToken(String refreshToken);

}
