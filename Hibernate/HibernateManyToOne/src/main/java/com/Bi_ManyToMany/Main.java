package com.Bi_ManyToMany;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Bidirectional");

		EntityManager em = emf.createEntityManager();

		em.getTransaction().begin();
		// Create Students
		Student s1 = new Student();
		s1.setId(1);
		s1.setName("Lokesh");
		

		Student s2 = new Student();
		s2.setId(2);
		s2.setName("Rahul");

		
		// Create Subjects
		Subject sub1 = new Subject();
		sub1.setId(101);
		sub1.setName("JAVA");
		sub1.setDuartion("3 Months");

		
		Subject sub2 = new Subject();
		sub2.setId(102);
		sub2.setName("JavaScript");
		sub2.setDuartion("2 Months");

		
		 // Create Student Lists
        List<Student> s1List = new ArrayList<>();
        s1List.add(s1);
        s1List.add(s2);
        
        
        List<Student> s2List = new ArrayList<>();
        s2List.add(s1);
        
        
        // Create Subject Lists
        List<Subject> sub1List = new ArrayList<>();
        sub1List.add(sub1);
        sub1List.add(sub2);
        
        List<Subject> sub2List = new ArrayList<>();
        sub2List.add(sub1);
        
		
        // Assign Lists to Objects
        sub1.setStudent(s1List);
        sub2.setStudent(s2List);
        
        
        s1.setSubjects(sub1List);
        s2.setSubjects(sub2List);
        
        
		em.persist(s1);
		em.persist(s2);

		em.persist(sub1);
		em.persist(sub2);
		
	    em.getTransaction().commit();

        em.close();
        emf.close();

	}
}
