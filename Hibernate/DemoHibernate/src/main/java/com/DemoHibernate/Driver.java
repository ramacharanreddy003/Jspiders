package com.DemoHibernate;

import com.DemoHibernateEntity.Mobile;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
public class Driver {
	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("girish");
		EntityManager entityManager=entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		
//	Battery battery=new Battery();
		com.DemoHibernateEntity.Battery battery =
		        new com.DemoHibernateEntity.Battery();
		battery.setId(303);
		battery.setMah(2000);
		battery.setDuration(12);
		
	Mobile mobile1 = new Mobile();
		mobile1.setId(307);
		mobile1.setModel("Amaron");
		mobile1.setPrice(4000);
		
//		
		entityTransaction.begin();
		entityManager.persist(battery);
		entityManager.persist(mobile1);
		mobile1.setBattery(battery);
		entityTransaction.commit();
		
		
//		
//		entityTransaction.begin();
//		Mobile mobile=entityManager.find(Mobile.class, 100);
//		
//		if(mobile!=null) {
//			entityManager.remove(mobile);
//			entityTransaction.commit();
			
		}
		

}