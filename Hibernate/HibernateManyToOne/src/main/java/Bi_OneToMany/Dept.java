package Bi_OneToMany;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Dept {
	
	@Id
	 Integer id;
	
	 String name;
	 
	 @OneToMany(mappedBy = "d")
	 List<Emp>emp;
	 
	 
	 public Dept() {
			super();
			// TODO Auto-generated constructor stub
		}

	 public Dept(Integer id, String name, List<Emp> emp) {
			super();
			this.id = id;
			this.name = name;
			this.emp = emp;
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

	 public List<Emp> getEmp() {
		 return emp;
	 }

	 public void setEmp(List<Emp> emp) {
		 this.emp = emp;
	 }
	 
}
