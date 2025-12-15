package com.coreEscuelaTenis.respuestas;

import org.springframework.http.HttpStatus;

public class RespuestaMsgStatus {
	
	private String msg;
	private HttpStatus statusCode;
	
	public RespuestaMsgStatus() {
		super();
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public HttpStatus getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(HttpStatus statusCode) {
		this.statusCode = statusCode;
	}
	
}
