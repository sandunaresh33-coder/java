package com.nit.NinewaystoFetchCollection;

import java.util.Vector;

public class Capacity {

	public static void main(String[] args) {
		Vector<Integer> v=new Vector<>(100,10);//initial capacity is 100
		System.out.println("Initial capacity is :"+v.capacity());
for(int i=0;i<100;i++) {
	v.add(i);
}
System.out.println("After adding 100 elements capacity is :"+v.capacity());
v.add(101);
System.out.println("After adding 101th elements  capacity is :" + v.capacity()); // 110
for(Integer i : v) {
	System.out.println(i+"\t");
	if(i%5==0) {
		System.out.println();
		
	}
	
}

	}

}
