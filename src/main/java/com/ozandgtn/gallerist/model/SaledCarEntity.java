package com.ozandgtn.gallerist.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "saled_car" , uniqueConstraints = {@UniqueConstraint(columnNames = {"gallerist_id" , "car_id" , "customer_id"},name = "uq_saled_car")})
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaledCarEntity extends BaseEntity {

	@ManyToOne
	private GalleristEntity gallerist;
	
	@ManyToOne
	private CarEntity car;
	
	@ManyToOne
	private CustomerEntity customer;
}
