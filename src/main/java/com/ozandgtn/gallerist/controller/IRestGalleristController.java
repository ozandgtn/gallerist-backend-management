package com.ozandgtn.gallerist.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;

import com.ozandgtn.gallerist.dto.DtoGallerist;
import com.ozandgtn.gallerist.dto.DtoGalleristIU;

import jakarta.validation.Valid;

public interface IRestGalleristController {

	public RootEntity<DtoGallerist> saveGallerist(@Valid @RequestBody DtoGalleristIU dtoGalleristIU);
	
	public RootEntity<Void> deleteGallerist(Long id);
	
	public RootEntity<DtoGallerist> updateGallerist(Long id , DtoGalleristIU dtoGalleristIU);
	
	public RootEntity<DtoGallerist> getGallersitById(Long id);
	
	public RootEntity<List<DtoGallerist>> getAllGallerists();
}
