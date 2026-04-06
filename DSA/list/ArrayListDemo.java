package com.codegnan.list;

import java.util.ArrayList;

public class ArrayListDemo {
	public static void main(String[] args) {
		ArrayList a1= new ArrayList();
		for(int i =0; i<10; i++) {
			a1.add(i);
		}
		System.out.println(a1);
		for(int i =0; i<a1.size(); i++) {
			System.out.print(a1.get(i) + " ");
		}
		
		for(Object o:a1) {
			System.out.println(o);
		}
		for(Object o1:a1) {
			Integer i = (Integer)o1;
			if(i%2==0) {
				System.out.print(i + "  ");
			}
		}
	
}

}
