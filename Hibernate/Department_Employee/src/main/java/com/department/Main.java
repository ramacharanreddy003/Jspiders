package com.department;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("department_unit");

		EntityManager em = emf.createEntityManager();

		em.getTransaction().begin();

		// ==========================================
		// OPERATION 1: INSERT INITIAL DATA
		// ==========================================

//        Department d1 = new Department("IT");
//        Department d2 = new Department("HR");
//        Department d3 = new Department("Finance");
//
//        Employees e1 = new Employees("Ashok", 30000);
//        Employees e2 = new Employees("Kumar", 35000);
//        Employees e3 = new Employees("Ravi", 40000);
//        Employees e4 = new Employees("Suresh", 45000);
//        Employees e5 = new Employees("Arun", 50000);
//
//        d1.addEmployee(e1);
//        d1.addEmployee(e2);

//        d2.addEmployee(e3);
//        d2.addEmployee(e4);
//
//        d3.addEmployee(e5);
//
//        em.persist(d1);
//        em.persist(d2);
//        em.persist(d3);

		// ==========================================
		// OPERATION 2: ADD NEW EMPLOYEE TO EXISTING
		// DEPARTMENT
		// ==========================================

//        
//        System.out.println("Database connection: " +
//                em.createNativeQuery("SELECT current_database()")
//                  .getSingleResult());
//
//        System.out.println("Department count: " +
//                em.createQuery(
//                    "SELECT COUNT(d) FROM Department d",
//                    Long.class
//                ).getSingleResult());

//        
//        
//        Department department = em.find(Department.class, 4);
//
//        if (department != null) {
//
//            Employees newEmployee =
//                    new Employees("Rahul", 28000);
//
//            department.addEmployee(newEmployee);
//
//            System.out.println("Employee added successfully!");
//
//        } else {
//            System.out.println("Department not found!");
//        }

		// ==========================================
		// OPERATION 3: TRANSFER EXISTING EMPLOYEE
		// TO A NEW DEPARTMENT
		// ==========================================

//		Department oldDepartment = em.find(Department.class, 4);
//
//		Employees existingEmployee = em.find(Employees.class, 11);
//
//		Department newDepartment = em.find(Department.class, 13);
//
//		if (oldDepartment != null && existingEmployee != null && newDepartment != null) {
//
//			oldDepartment.getEmployees().remove(existingEmployee);
//
//			newDepartment.addEmployee(existingEmployee);
//
//			System.out.println("Employee transferred successfully!");
//
//		} else {
//			System.out.println("Department or Employee not found!");
//		}

		// ==========================================
		// OPERATION 4: DELETE ONLY THE RELATIONSHIP
		// ==========================================

//		Department department = em.find(Department.class, 13);
//
//		Employees employee = em.find(Employees.class, 11);
//
//		if (department != null && employee != null) {
//			department.getEmployees().remove(employee);
//			System.out.println("Relationship deleted successfully!");
//		} else {
//			System.out.println("Department or Employee not found!");
//		}

		// Remove only the relationship department.getEmployees().remove(employee);

		// ==========================================
		// OPERATION 5: PERMANENTLY DELETE EMPLOYEE
		// ==========================================

        Department department =
                em.find(Department.class, 1);

        Employees employee =
                em.find(Employees.class, 2);

        // Remove employee from department relationship
        department.getEmployees().remove(employee);

        // Permanently delete employee from database
        em.remove(employee);


//        // ==========================================
//        // COMMIT TRANSACTION
//        // ==========================================
//
		em.getTransaction().commit();

		System.out.println("Operation completed successfully!");

		em.close();
		emf.close();
	}
}