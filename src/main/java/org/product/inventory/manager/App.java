package org.product.inventory.manager;

import java.util.Scanner;

import org.product.inventory.manager.entity.Product;
import org.product.inventory.manager.repository.Repository;

/**
 * Hello world!
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("===================================");
		System.out.println("Welcome on the product dashboard");
		System.out.println("===================================");
		int choice = 0;
		do {
			System.out.println("Select option");
			System.out.println("1. Add Product");
			System.out.println("2. View All Product");
			System.out.println("3. Update Quantity");
			System.out.println("4. Delete Product by id");
			System.out.println("5. Close the application");
			choice = sc.nextInt();

			switch (choice) {
			case 1: {
				System.out.println("Provide the following information");
				System.out.println("Enter the id of product : ");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter the produc name : ");
				String pName = sc.nextLine();
				System.out.println("Enter the product price : ");
				double price = sc.nextDouble();
				System.out.println("Enter the quantity : ");
				int quantity = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter the manufacturer : ");
				String manufacturer = sc.nextLine();
				Product p = new Product();
				p.setId(id);
				p.setName(pName);
				p.setPrice(price);
				p.setQuantity(quantity);
				p.setManufacturer(manufacturer);

				Repository.addProduct(p);
				System.out.println("New Product Successfully added");

				break;
			}
			case 2: {
				Repository.viewAllProduct().forEach(System.out::println);
				break;
			}
			case 3: {
				System.out.println("Enter the id of product : ");
				int id = sc.nextInt();
				System.out.println("Enter quantity for update : ");
				int quantity = sc.nextInt();
				Repository.updateQuentity(id, quantity);
				break;
			}
			case 4: {
				System.out.println("Enter id for delete product : ");
				int id = sc.nextInt();
				sc.nextLine();
				Repository.deleteproductById(id);
				System.out.println("Product removedS");
				break;
			}
			case 5: {

				System.out.println("Are you sure you want to exit? (yes/no)");
				sc.nextLine();
				String confirm = sc.nextLine();

				if (confirm.equalsIgnoreCase("yes")) {
					System.out.println("Application closed.");
					choice++;
					break;
				} else {
					choice = -1;
				}
				break;
			}
			default:
				System.out.println("Invalid choice. Try again.");
			}

		} while (choice != 6);
		sc.close();
	}
}
