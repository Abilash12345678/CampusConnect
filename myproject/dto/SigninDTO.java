package com.myproject.dto;

public class SigninDTO {
	private String userName;
	private String password;
	public SigninDTO() {
		super();
		// TODO Auto-generated constructor stub
		
	}
	public SigninDTO(String userName, String password) {
		super();
		this.userName = userName;
		this.password = password;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "SigninDTO [userName=" + userName + ", password=" + password + "]";
	}
	
	

}
