package com.ozandgtn.gallerist.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
public class ErorrMessage {

	private MessageType messageType;
	
	private String ofStatic;
	
	public String prepareErrorMessage() {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append(messageType.getMessage());
		if (stringBuilder != null) {
			stringBuilder.append(":" + ofStatic);
		}
		
		return stringBuilder.toString();
	}
	
}
