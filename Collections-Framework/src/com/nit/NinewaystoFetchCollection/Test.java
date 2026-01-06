package com.nit.NinewaystoFetchCollection;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Vector;

public class Test {

	public static void main(String[] args) {
	Vector<String> fruits = new Vector<>();
	     fruits.add("Orange");
	     fruits.add("Apple");
	     fruits.add("Mango");
	     fruits.add("Banana");
	     fruits.add("Gauva");
	     fruits.add("Kiwi");
	     System.out.println("By using tostring method:");
	     System.out.println(fruits.toString());
	     System.out.println("By using ordinary for loop :");
	     for(int i=0; i<fruits.size();i++) {
	    	 System.out.println(fruits.get(i));
	     }
	     System.out.println("By using FOR EACH LOOP :");
	     for(String fruit : fruits) {
	    	 System.out.println(fruit);
	     }
	     System.out.println("by using Enumeration interface :");
	     Enumeration<String> ele=fruits.elements();
	     while(ele.hasMoreElements()) {
	    	 System.out.println(ele.nextElement());
	     }
	     System.out.println("by using Iterator interface :");
	     Iterator<String> itr =fruits.iterator();
	     while(itr.hasNext()) {
	    	 System.out.println(itr.next());
	     }
	     System.out.println("by using ListIterator interface :");
	     ListIterator<String> litItr =fruits.listIterator();
	     System.out.println("In Forward Direction ");
	     while(litItr.hasNext()) {
	    	 System.out.println(litItr.next());
	     }
	     System.out.println("In BackWard Direction ");
	     while(litItr.hasPrevious()) {
	    	 System.out.println(litItr.previous());
	     }
	     System.out.println("By using splitetator interface :");
	     Spliterator<String> spl =fruits.spliterator();
	     spl.forEachRemaining(fruit -> System.out.println(fruit));
	     System.out.println("By using for each method :");
	     fruits.forEach(fruit ->System.out.println(fruit.toUpperCase()));
	     System.out.println("By using method reference :");
	     fruits.forEach(System.out::println);
	}

}
