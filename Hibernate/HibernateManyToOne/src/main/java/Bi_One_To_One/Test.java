package Bi_One_To_One;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("department_unit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		//to Delete an Engine
		Engine e = em.find(Engine.class, 101);
		Car c = e.getC();
		if(c!=null) {
			c.setE(null);
			e.setC(null);
		}
		em.flush();
		em.remove(e);
		
		
		// Delete car
//		Car c = em.find(Car.class, 2);
//		Engine e = c.getE();
//		
//		c.setE(null);
//		e.setC(null);
//		
//		em.flush();
//		
//		em.remove(c);
		
		

		// Transfer the engine from the one car to another
//		Car c = em.find(Car.class, 1);
//		Engine e = c.getE();
//		c.setE(null);
//		e.setC(null);
//
//		em.flush();

//		Car c1 = new Car();
//		c1.setId(2);
//		c1.setName("BMW");
//		c1.setE(e);
//		e.setC(c1);
//		em.persist(c1);

		// insert data

		// Car c= new Car();

//	  c.setId(9);
//	  c.setName("bmw");

//	  Engine e =new Engine();
//	  e.setId(102);
//	  e.setType("diesel");
//	  e.setCc(1200);
//	  e.setC(c);

//	  c.setE(e);
//	  
//	  em.persist(e);
//	  em.persist(c);
//	  
		et.commit();
		em.close();
		emf.close();

		// fetch
		// Car c1=em.find(Car.class,1);
		// System.out.println(c1.getE().getType());

	}

}