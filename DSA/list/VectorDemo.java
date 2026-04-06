package com.codegnan.list;

import java.util.Vector;

public class VectorDemo {
	public static void main(String[] args) {
		Vector a1= new Vector();
		System.out.println("initialcapacity " + a1.capacity());
		System.out.println("initial size "+ a1.size());
		a1.add("babubali");
		a1.add(true);
		a1.add(false);
		a1.add(123);
		a1.add(null);
		a1.add(65.76);
		a1.add("babubali");
		a1.add(true);
		a1.add(false);
		a1.add(123);
		a1.add(null);
		a1.add(65.76);
		System.out.println("final capacity " + a1.capacity());

		System.out.println("final Size "+ a1.size());
		
		System.out.println(a1);
		
		
	}

}
