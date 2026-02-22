package com.api.models.response;

public class UserProfileResponse {
	private String code;
	private String type;
	private String message;
	
	public UserProfileResponse() {
		//default constructor
	}
	public UserProfileResponse(String code, String type, String message) {
		super();
		this.code = code;
		this.type = type;
		this.message = message;
	}
	@Override
	public String toString() {
		return "UserProfileResponse [code=" + code + ", type=" + type + ", message=" + message + "]";
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
}
