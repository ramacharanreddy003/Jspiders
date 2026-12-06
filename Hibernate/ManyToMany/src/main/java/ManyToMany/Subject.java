package ManyToMany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;
import java.util.ArrayList;

@Entity
public class Subject {

	@Id
	Integer id;

	String name;
	String duration;

	@ManyToMany(mappedBy = "sub")
	List<Student> students = new ArrayList<>();

	public Subject() {
		super();
	}

	public Subject(Integer id, String name, String duration) {
		this.id = id;
		this.name = name;
		this.duration = duration;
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

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public List<Student> getStudents() {
		return students;
	}

	public void setStudents(List<Student> students) {
		this.students = students;
	}
}