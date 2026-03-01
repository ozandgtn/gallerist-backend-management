package com.ozandgtn.gallerist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ozandgtn.gallerist.model.CarEntity;

public interface CarRepository extends JpaRepository<CarEntity, Long> {

}
