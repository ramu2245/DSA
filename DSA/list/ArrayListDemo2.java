package com.codegnan.list;

import java.util.ArrayList;
import java.util.ListIterator;

public class ArrayListDemo2 {
	public static void main(String[] args) {
		ArrayList <String> a1 = new ArrayList(); 
		a1.add("Bahubali");
		a1.add("Devasena");
		a1.add("Ballala");
		a1.add("Rajamata");
		System.out.println(a1);
		
		System.out.println("iteraton farword direction");
		ListIterator<String > itr = a1.listIterator();
		while(itr.hasNext()) {
			if(itr.next().contains("Bahubali")) {
				itr.set("Kalakeya");
			}
		}
		
		for(String st:a1) {
			System.out.println(a1);
		}
		System.out.println("................reverse direction---------------");
	}

}
