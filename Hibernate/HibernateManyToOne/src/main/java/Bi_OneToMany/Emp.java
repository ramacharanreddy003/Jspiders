package Bi_OneToMany;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "bi_onetomany_employee")
public class Emp {
	
	@Id
	Integer id;
	
	String name;
	
	@ManyToOne
	@JoinColumn(name = "d_id")
	Dept d;
	
	public Emp(Integer id, String name, Dept d) {
		this.id=id;
		this.name=name;
		this.d=d;
	}
	
	public Emp() {
		
	}
	
	public Integer getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id=id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public Dept getDept() {
		return d;
	}
	
	public void setDept(Dept dept) {
		this.d=dept;
	}
}
