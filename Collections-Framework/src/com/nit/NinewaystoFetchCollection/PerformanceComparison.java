package com.nit.NinewaystoFetchCollection;

import java.util.ArrayList;
import java.util.Vector;

public class PerformanceComparison {

	public static void main(String[] args) {
		ArrayList<Integer> al =new ArrayList<>();
		long startTime=System.currentTimeMillis();
		for(int i=0;i<=1000000;i++) {
			al.add(i);
		}
		long endTime =System.currentTimeMillis();
System.out.println("Time taken by ArrayList :"+(endTime-startTime)+"ms");
Vector<Integer> v = new Vector<>();
startTime=System.currentTimeMillis();
for(int i=0;i<=1000000;i++) {
	v.add(i);
}
endTime =System.currentTimeMillis();
System.out.println("Time taken by ArrayList :"+(endTime-startTime)+"ms");
	}

}
