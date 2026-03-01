package com.ozandgtn.gallerist.controller.ımpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ozandgtn.gallerist.controller.IRestGalleristController;
import com.ozandgtn.gallerist.controller.RestBaseController;
import com.ozandgtn.gallerist.controller.RootEntity;
import com.ozandgtn.gallerist.dto.DtoGallerist;
import com.ozandgtn.gallerist.dto.DtoGalleristIU;
import com.ozandgtn.gallerist.service.IGalleristService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/gallerist")
public class RestGalleristController extends RestBaseController implements IRestGalleristController{

	@Autowired
	private IGalleristService galleristService;
	
	@PostMapping("/save")
	@Override
	public RootEntity<DtoGallerist> saveGallerist(@Valid @RequestBody DtoGalleristIU dtoGalleristIU) {
		return ok(galleristService.saveGallerist(dtoGalleristIU));
	}

	@DeleteMapping("/delete/{id}")
	@Override
	public RootEntity<Void> deleteGallerist(@PathVariable(name = "id") Long id) {
		galleristService.deleteGallerist(id);
		return ok(null);
	}

	@PutMapping("/update/{id}")
	@Override
    public RootEntity<DtoGallerist> updateGallerist(@PathVariable(name = "id") Long id, @RequestBody DtoGalleristIU dtoGalleristIU) {
		return ok(galleristService.updateGallerist(id, dtoGalleristIU));
	}

	@GetMapping("/list/{id}")
	@Override
	public RootEntity<DtoGallerist> getGallersitById(@PathVariable(name = "id")  Long id) {
		return ok(galleristService.getGalleristById(id));
	}

	@GetMapping("/list")
	@Override
	public RootEntity<List<DtoGallerist>> getAllGallerists() {
		return ok(galleristService.getAllGallerist());
	}

	
	
}
