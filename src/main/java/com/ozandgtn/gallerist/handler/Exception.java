package com.ozandgtn.gallerist.handler;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Exception<E> {
	
	private String hostName;
	
	private String path;
	
	private String createTime ;
	
	private E message ;

}
