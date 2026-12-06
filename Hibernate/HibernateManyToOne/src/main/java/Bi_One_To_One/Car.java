package Bi_One_To_One;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="CarBi")
public class Car {
	
	@Id
	Integer id;
	String name;
	
	public Car(Integer id, String name, Engine e) {
		super();
		this.id=id;
		this.name=name;
		this.e=e;
	}
	
	@OneToOne
	Engine e;

	public Car() {
		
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

	public Engine getE() {
		return e;
	}

	public void setE(Engine e) {
		this.e = e;
	}
	
	
}
