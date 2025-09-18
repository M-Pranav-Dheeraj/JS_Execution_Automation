package com.jsexecutor.models;

public class RegistrationInfo {
	
	private String name;
	private String email;
	private String address;
	private String city;
	private String country;
	private String date;
	
	
	public RegistrationInfo(String name, String email, String address, String city, String country, String date) {
		super();
		this.name = name;
		this.email = email;
		this.address = address;
		this.city = city;
		this.country = country;
		this.date = date;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public String getCountry() {
		return country;
	}


	public void setCountry(String country) {
		this.country = country;
	}


	public String getDate() {
		return date;
	}


	public void setDate(String date) {
		this.date = date;
	}
	
	
	
	
	

   
}
