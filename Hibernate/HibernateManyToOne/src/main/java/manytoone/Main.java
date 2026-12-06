package manytoone;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("department_unit");

        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // Create Departments
        Department d1 = new Department("IT");
        Department d2 = new Department("HR");
        Department d3 = new Department("Finance");

        // Create Employees
        Employees e1 = new Employees("Ashok", 30000);
        Employees e2 = new Employees("Kumar", 35000);
        Employees e3 = new Employees("Ravi", 40000);
        Employees e4 = new Employees("Suresh", 45000);
        Employees e5 = new Employees("Arun", 50000);

        // Assign Department to Employees
        e1.setDepartment(d1);
        e2.setDepartment(d1);

        e3.setDepartment(d2);
        e4.setDepartment(d2);

        e5.setDepartment(d3);

        // Save Departments
        em.persist(d1);
        em.persist(d2);
        em.persist(d3);

        // Save Employees
        em.persist(e1);
        em.persist(e2);
        em.persist(e3);
        em.persist(e4);
        em.persist(e5);

        em.getTransaction().commit();

        System.out.println("Data inserted successfully!");

        em.close();
        emf.close();
    }
}

