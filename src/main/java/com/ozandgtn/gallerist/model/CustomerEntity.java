package com.ozandgtn.gallerist.model;

import java.sql.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "customer")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerEntity extends BaseEntity {
	
	
	@Column(name = "first_name")
	private String firstName;
	
	@Column(name = "last_name")
	private String lastName;
	
	@Column(name = "tskn")
	private String tckn;
	
	@Column(name = "birth_of_date")
	private Date birthOfDate;
	
	@OneToOne(cascade = CascadeType.ALL)
	private AddressEntity addressEntity;
	
	@OneToOne(cascade = CascadeType.ALL)
	private AccountEntity accountEntity;

}
