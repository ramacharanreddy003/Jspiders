package com.trainersinfo;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

//Hibernate


public class Test {
	public static void main(String[] args) {
		Trainer trainer  = new Trainer();
		trainer.setId(8923);
		trainer.setName("Anurag");
		trainer.setGender("Male");
		trainer.setMno(99877262L);
		trainer.setSal(15000);
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("trainer");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(trainer);
		et.commit();
		em.close();
		emf.close();
		System.out.println("Data inserted");
		
		
		
		
	}
	
}
