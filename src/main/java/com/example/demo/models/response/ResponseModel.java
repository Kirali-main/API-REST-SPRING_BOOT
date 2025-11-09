package com.example.demo.models.response;

//Configuración para mensajes de respuesta
public class ResponseModel {
	private boolean Successfull;
	private String Message;
	
	
	public ResponseModel(boolean successfull, String message) {
		super();
		Successfull = successfull;
		Message = message;
	}
	
	public boolean isSuccessfull() {
		return Successfull;
	}
	
	public void setSuccessfull(boolean successfull) {
		Successfull = successfull;
	}
	
	public String getMessage() {
		return Message;
	}
	
	public void setMessage(String message) {
		Message = message;
	}
	
}