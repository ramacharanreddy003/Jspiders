package com.Bi_ManyToMany;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Subject")
public class Subject {

	@Id
	Integer id;

	String name;

	String duartion;

	@ManyToMany
	List<Student> student;

	public Subject() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDuartion() {
		return duartion;
	}

	public void setDuartion(String duartion) {
		this.duartion = duartion;
	}

	public List<Student> getStudent() {
		return student;
	}

	public void setStudent(List<Student> student) {
		this.student = student;
	}

	public Subject(Integer id, String name, String duartion, List<Student> student) {
		super();
		this.id = id;
		this.name = name;
		this.duartion = duartion;
		this.student = student;
	}

}
