package com.Department;

import java.util.ArrayList;
import java.util.List;

import DepartmentEntity.Department;
import DepartmentEntity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DeptDriver {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("girish");

        EntityManager em = emf.createEntityManager();

        EntityTransaction et = em.getTransaction();

        Department d = new Department();

        d.setId(1);
        d.setName("IT");

        Employee e1 = new Employee();
        e1.setId(101);
        e1.setName("Charan");
        e1.setSal(23000.0);

        Employee e2 = new Employee();
        e2.setId(102);
        e2.setName("Ravi");
        e2.setSal(30000.0);

        Employee e3 = new Employee();
        e3.setId(103);
        e3.setName("Kiran");
        e3.setSal(35000.0);

        List<Employee> emp = new ArrayList<>();

        emp.add(e1);
        emp.add(e2);
        emp.add(e3);

        d.setEmp(emp);

        et.begin();

      //  em.persist(d);
        et.commit();

        //adding employees for existing department
        et.begin();
        
        Department dept = em.find(Department.class, 1);
        if(dept!=null) {
        	
        	Employee e = new Employee();
        	e.setId(201);
        	e.setName("Anurag");
        	e.setSal(20000.0);
        	
        	 
        	dept.getEmp().add(e);
        	em.persist(e);
        	
        	System.out.println("Employee added successfully!");
        	
        }
        
        
        
        et.commit();

        em.close();
        emf.close();
    }
}