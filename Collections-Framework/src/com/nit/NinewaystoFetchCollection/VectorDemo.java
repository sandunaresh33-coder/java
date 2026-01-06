package com.nit.NinewaystoFetchCollection;

import java.util.Collections;
import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		Vector<String> fruits=new Vector<>();
		fruits.add("Orange");
		fruits.add("Apple");
		fruits.add("Mango");
		fruits.add("Grapes");
		fruits.add("Gauva");
		fruits.add("Mango");	
		fruits.remove(3);
		fruits.remove("Gauva");
		System.out.println("After removing the elements are :");
		fruits.forEach(System.out::println);
		Collections.sort(fruits);
		System.out.println("After Sorting the elements are :");
		fruits.forEach(System.out::println);
		System.out.println("Size is :"+fruits.size());
		System.out.println("Is the List is empty ?"+fruits.isEmpty());
		

	}

}
