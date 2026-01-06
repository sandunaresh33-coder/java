package com.nit.NinewaystoFetchCollection;

import java.util.Vector;

public class VectorProduct {

	public static void main(String[] args) {
		Vector<Product> listOfProducts = new Vector<>();
		listOfProducts.add(new Product(333, "Laptop"));
		listOfProducts.add(new Product(222, "Mobile"));
		listOfProducts.add(new Product(111, "Camera"));
		
		listOfProducts.forEach(System.out::println);


	}

}
