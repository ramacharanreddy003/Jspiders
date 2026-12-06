
package Bi_OneToMany;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test {

    public static void main(String[] args) {

        EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("department_unit");

        EntityManager em = emf.createEntityManager();

        EntityTransaction et = em.getTransaction();

        // 1. INSERT DEPARTMENT AND EMPLOYEES
        // Execute only if these records do not already exist.

        /*
        et.begin();

        Dept d1 = new Dept(3, "IT", new ArrayList<>());

        Emp e1 = new Emp(101, "Ashok", d1);
        Emp e2 = new Emp(102, "Rahul", d1);
        Emp e3 = new Emp(103, "Kiran", d1);

        List<Emp> emp = new ArrayList<>();
        emp.add(e1);
        emp.add(e2);
        emp.add(e3);

        d1.setEmp(emp);

        em.persist(d1);
        em.persist(e1);
        em.persist(e2);
        em.persist(e3);

        et.commit();
        */

        // 2. ADD EXISTING EMPLOYEE TO EXISTING DEPARTMENT

        et.begin();

        Dept d = em.find(Dept.class, 2);

        Emp e = em.find(Emp.class, 101);

        if (d != null && e != null) {

            e.setDept(d);

            if (d.getEmp() == null) {
                d.setEmp(new ArrayList<>());
            }

            d.getEmp().add(e);

            System.out.println("Employee transferred!");
        }

        et.commit();

        // 3. REMOVE EMPLOYEE

        et.begin();

        Emp e2 = em.find(Emp.class, 102);

        if (e2 != null) {
            em.remove(e2);
            System.out.println("Employee deleted!");
        }

        et.commit();

        // 4. FETCH EMPLOYEE

        et.begin();

        Emp e3 = em.find(Emp.class, 103);

        if (e3 != null) {
            System.out.println("Employee ID: " + e3.getId());
            System.out.println("Employee Name: " + e3.getName());
            System.out.println("Department Name: "
                    + e3.getDept().getName());
        }

        et.commit();

        // 5. ADD NEW EMPLOYEE TO EXISTING DEPARTMENT

        et.begin();

        Dept d1 = em.find(Dept.class, 1);

        if (d1 != null) {

            Emp e4 = new Emp(105, "Lokesh", d1);

            em.persist(e4);

            if (d1.getEmp() == null) {
                d1.setEmp(new ArrayList<>());
            }

            d1.getEmp().add(e4);

            System.out.println("New employee added!");
        }

        et.commit();

        em.close();
        emf.close();
    }
}
