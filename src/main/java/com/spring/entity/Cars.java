package com.spring.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Cars {
	
	@Id
@GeneratedValue(strategy = GenerationType.AUTO)	
private Integer id;
private String carName;
private String carCompany;
private Integer price;

public Integer getId() {
	return id;
}
public void setId(Integer id) {
	this.id = id;
}
public String getCarName() {
	return carName;
}
public void setCarName(String carName) {
	this.carName = carName;
}
public String getCarCompany() {
	return carCompany;
}
public void setCarCompany(String carCompany) {
	this.carCompany = carCompany;
}
public Integer getPrice() {
	return price;
}
public void setPrice(Integer price) {
	this.price = price;
}
public Cars(String carName, String carCompany, Integer price) {
	super();
	this.carName = carName;
	this.carCompany = carCompany;
	this.price = price;
}
public Cars() {
	super();
}
@Override
public String toString() {
	return "Cars [id=" + id + ", carName=" + carName + ", carCompany=" + carCompany + ", price=" + price + "]";
}


}
