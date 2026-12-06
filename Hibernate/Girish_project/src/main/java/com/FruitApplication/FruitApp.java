package com.FruitApplication;

import java.util.Scanner;

public class FruitApp {
	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		Bag b = new Bag();
		boolean flag = true;

		while (flag) {
			System.out.println("...................Fruit Application...................");
			System.out.println("1.Add Fruit");
			System.out.println("2.Search Fruit");
			System.out.println("3.remove Fruit");
			System.out.println("4.List of Fruits");
			System.out.println("5.Exit");

			System.out.println("...Choose option....");
			int opt = scn.nextInt();

			switch (opt) {
			case 1:
				b.insertData();
				break;

			case 2:
				b.search();
				break;
			case 3:
				b.remove();
				break;
			case 4:
				b.list();
				break;
			case 5:
				b.updateData();
				break;

			case 6:
				flag = false;
				System.out.println("Thank you");
				break;
			default:
				System.out.println("Invalid choice");
				break;
			}
		}
		b.close();
		scn.close();
	}
}
