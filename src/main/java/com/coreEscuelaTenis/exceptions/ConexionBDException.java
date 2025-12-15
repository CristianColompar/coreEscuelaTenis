package com.coreEscuelaTenis.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR, reason="Error conectando a la base de datos")
public class ConexionBDException extends Exception {

	private static final long serialVersionUID = 1L;

	public ConexionBDException(String errorMessage, Throwable err) {
		super(errorMessage, err);
	}
	
	

}
