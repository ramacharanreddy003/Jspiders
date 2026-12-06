package com.FruitApplication;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Fruit {
	
	@Id
	private int id;
	private String fname;	
	private String ftaste;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getFtaste() {
		return ftaste;
	}

	public void setFtaste(String ftaste) {
		this.ftaste = ftaste;
	}

}
