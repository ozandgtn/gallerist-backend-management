package com.ozandgtn.gallerist.service;

import java.util.List;

import com.ozandgtn.gallerist.dto.DtoGallerist;
import com.ozandgtn.gallerist.dto.DtoGalleristIU;
import com.ozandgtn.gallerist.model.GalleristEntity;

public interface IGalleristService {
	
	public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU);
	
	public void deleteGallerist(Long id);
	
	public DtoGallerist updateGallerist (Long id , DtoGalleristIU dtoGalleristIU);
	
	public DtoGallerist getGalleristById (Long id);
	
	public List<DtoGallerist> getAllGallerist();

	public DtoGallerist convertToDto(GalleristEntity gallerist);

}
