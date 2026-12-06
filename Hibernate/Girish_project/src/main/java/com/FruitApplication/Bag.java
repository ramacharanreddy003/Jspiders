
package com.FruitApplication;

import java.util.List;
import java.util.Scanner;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Bag {

	// CRUD operations

	static Scanner scn = new Scanner(System.in);

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("trainer");

	EntityManager em = emf.createEntityManager();

	EntityTransaction et = em.getTransaction();

	// INSERT

	public void insertData() {

		Fruit f = new Fruit();

		System.out.println("Enter fruit Id:");
		int id = scn.nextInt();

		System.out.println("Enter fruit name:");
		String name = scn.next();

		System.out.println("Enter fruit taste:");
		String taste = scn.next();

		f.setId(id);
		f.setFname(name);
		f.setFtaste(taste);

		et.begin();
		em.persist(f);
		et.commit();

		System.out.println("Fruit inserted successfully");
	}

	// SEARCH
	public void search() {

		System.out.println("Enter fruit Id:");
		int id = scn.nextInt();

		Fruit f = em.find(Fruit.class, id);

		if (f != null) {

			System.out.println("Fruit Id: " + f.getId());
			System.out.println("Fruit Name: " + f.getFname());
			System.out.println("Fruit Taste: " + f.getFtaste());

		} else {

			System.out.println("Fruit not found");
		}
	}

	// REMOVE
	public void remove() {

		System.out.println("Enter fruit ID to remove:");
		int id = scn.nextInt();

		Fruit f = em.find(Fruit.class, id);

		if (f != null) {

			et.begin();

			em.remove(f);

			et.commit();

			System.out.println("Fruit removed successfully");

		} else {

			System.out.println("Fruit not found");
		}
	}

	// LIST
	public void list() {

		List<Fruit> fruits = em.createQuery("SELECT f FROM Fruit f", Fruit.class).getResultList();

		if (fruits.isEmpty()) {

			System.out.println("No fruits available");

		} else {

			for (Fruit f : fruits) {

				System.out.println("-------------------");
				System.out.println("Fruit ID: " + f.getId());
				System.out.println("Fruit Name: " + f.getFname());
				System.out.println("Fruit Taste: " + f.getFtaste());
			}
		}
	}

	// UPDATE
	public void updateData() {

		System.out.println("Enter fruit Id to update:");
		int id = scn.nextInt();

		Fruit f = em.find(Fruit.class, id);

		if (f != null) {

			et.begin();

			System.out.println("Enter new fruit name:");
			String name = scn.next();

			System.out.println("Enter new fruit taste:");
			String taste = scn.next();

			f.setFname(name);
			f.setFtaste(taste);

			et.commit();

			System.out.println("Fruit updated successfully");

		} else {

			System.out.println("Fruit not found");
		}
	}

	// CLOSE
	public void close() {

		em.close();
		emf.close();
	}
}
