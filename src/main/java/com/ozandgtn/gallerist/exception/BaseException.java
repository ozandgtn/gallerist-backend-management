package com.ozandgtn.gallerist.exception;

public class BaseException extends RuntimeException {

	public BaseException() {

	}

	public BaseException(ErorrMessage erorrMessage) {
		super(erorrMessage.prepareErrorMessage());
	}

}
