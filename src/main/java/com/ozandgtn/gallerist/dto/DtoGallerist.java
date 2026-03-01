package com.ozandgtn.gallerist.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoGallerist extends DtoBase {
	
	@NotNull
	private String firstName;
	
	@NotNull
	private String lastName;

	@NotNull
	private DtoAddress address;

}
