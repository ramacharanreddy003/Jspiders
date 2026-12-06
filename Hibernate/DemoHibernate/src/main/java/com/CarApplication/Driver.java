
package com.CarApplication;

import com.CarEntity.Car;
import com.CarEntity.Engine;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");

		EntityManager em = emf.createEntityManager();

		EntityTransaction et = em.getTransaction();

		Engine e = new Engine();

        e.setEid(202);
        e.setType("Petrol");
        e.setCc(2000);

		Car c = new Car();

		 c.setCid(18);
        c.setName("Audi");
        c.setEngine(e);		//mapping
        
       
		// c.setEngine(e);

		et.begin();

//		em.persist(e);
//		em.persist(c);

		et.commit();

		// Find existing Car
		et.begin();

		Engine engine = em.find(Engine.class, 202);

		Car oldCar = em.find(Car.class, 18);

		// Get existing Engine
		// Engine engine = oldCar.getEngine();

		// Remove Engine relationship
		oldCar.setEngine(null);

		em.flush();

		// Create new Car
		Car newCar = new Car();

//        newCar.setCid(102);
//        newCar.setName("BMW");

		// Assign existing Engine
//        newCar.setEngine(engine);
//
//        em.persist(newCar);
//
//        et.commit();

		//// delete engine directly
//		et.begin();
		
		et.commit();
		
		et.begin();
		
		//Engine eng = em.find(Engine.class, 201);
		Car car = em.find(Car.class, 15);

		
//		if (eng != null) {
//			em.remove(eng);
//		}
		
		if (car != null) {
		    car.setEngine(null);
		}
		
		Engine eng = em.find(Engine.class, 201);
		if (eng != null) {
		    em.remove(eng);
		}
		et.commit();

		System.out.println("Engine reassigned successfully!");

		em.close();
		emf.close();
	}
}
