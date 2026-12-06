package com.FruitApp;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class App {
	public static void main(String[] args) {
		
		Fruit f = new Fruit();
		
		f.setFid(3);
		f.setFname("Orange");
		f.setFtaste("Sweet");
		
		Bag b = new Bag();
		b.setBid(5);
		b.setBname("Bag");
		b.setFruit(f);
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("trainer");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(f);
		em.persist(b);
		
		et.commit();
		
		em.close();
		emf.close();
		
	}
}
