package com.ProductApp;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("product");
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		Product p = new Product();
		
		p.setPid(3);
		p.setPname("Book");
		p.setPprice(50);
		p.setPbrand("Classmate");
		p.setPratings(4.7);
		p.setPquantity(2);
		
		em.persist(p);
		em.getTransaction().commit();
		
		em.close();
		emf.close();
		
		System.out.println("Product inserted successfully");
	}
}
