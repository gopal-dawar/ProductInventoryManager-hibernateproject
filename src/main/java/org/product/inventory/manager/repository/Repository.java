package org.product.inventory.manager.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.product.inventory.manager.entity.Product;
import org.product.inventory.manager.utility.DesignPattern;

public class Repository {
	private static SessionFactory factory = DesignPattern.getSessionFactory();

	public static void addProduct(Product s) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			session.persist(s);
			transaction.commit();
		}
	}

	public static List<Product> viewAllProduct() {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			List<Product> list = session.createQuery("From Product", Product.class).getResultList();
			transaction.commit();
			return list;
		}
	}

	public static void updateQuentity(int id, int quantity) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Product s = session.find(Product.class, id);
			s.setQuantity(quantity);
			session.persist(s);
			transaction.commit();
		}
	}

	public static void deleteproductById(int id) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Product p = session.find(Product.class, id);
			session.remove(p);
			transaction.commit();
		}
	}
}
