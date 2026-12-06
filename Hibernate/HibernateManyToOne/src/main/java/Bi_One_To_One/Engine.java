package Bi_One_To_One;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="enginebi")
public class Engine {
	
	@Id
	Integer id;
	String type;
	Integer cc;
	
	@OneToOne(mappedBy = "e")
	Car c;
	
	public Engine() {
		
	}
	
	public Engine(Integer id, String type, Integer cc) {
		this.id=id;
		this.type=type;
		this.cc=cc;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Integer getCc() {
		return cc;
	}

	public void setCc(Integer cc) {
		this.cc = cc;
	}

	public Car getC() {
		return c;
	}

	public void setC(Car c) {
		this.c = c;
	}
	
	@Override
	public String toString() {
		return "Engine [id=" + id + ", type=" + type + ", cc=" + cc + "]";
	}
	
	
}
