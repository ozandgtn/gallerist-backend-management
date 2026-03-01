package com.ozandgtn.gallerist.dto;

import java.util.Date;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoCustomer extends DtoBase {

	@NotNull
	private String firstName;

	@NotNull
	private String lastName;

	@NotNull
	private String tckn;

	@NotNull
	private Date birthOfDate;

	@NotNull
	private DtoAddress dtoAddress;

	@NotNull
	private DtoAccount dtoAccount;
	
}
