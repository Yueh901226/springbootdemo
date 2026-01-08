package com.example.demo.model;


public class Phone {
	
	private Integer id;
	
	private String phoneName;
	
	private String brand;
	
	private Integer price;

	public Phone(Integer id, String phoneName, String brand, Integer price) {
		super();
		this.id = id;
		this.phoneName = phoneName;
		this.brand = brand;
		this.price = price;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPhoneName() {
		return phoneName;
	}

	public void setPhoneName(String phoneName) {
		this.phoneName = phoneName;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}
	
	

}
