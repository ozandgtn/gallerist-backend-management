package com.ozandgtn.gallerist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ozandgtn.gallerist.model.GalleristCarEntity;

@Repository
public interface GalleristCarReposityory extends JpaRepository<GalleristCarEntity, Long> {

	
	
}
