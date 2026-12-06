package ManyToMany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;
import java.util.ArrayList;

@Entity
public class Student {

	@Id
	Integer id;

	String name;
	Integer age;

	@ManyToMany
	List<Subject> sub = new ArrayList<>();

	public Student() {
		super();
	}

	public Student(Integer id, String name, Integer age, List<Subject> sub) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.sub = sub;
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

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public List<Subject> getSub() {
		return sub;
	}

	public void setSub(List<Subject> sub) {
		this.sub = sub;
	}
}