package com.ozandgtn.gallerist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ozandgtn.gallerist.model.SaledCarEntity;

@Repository
public interface SaledCarRepository extends JpaRepository<SaledCarEntity, Long> {

	SaledCarEntity save(SaledCarEntity saledCar);

	
}
