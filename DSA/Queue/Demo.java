package com.codegnan.Queue;

import java.util.LinkedList;
import java.util.Queue;

public class Demo {
	public static void main(String[] args) {
		Queue <Integer> q = new LinkedList<>();
		q.add(45);
		q.add(14);
		q.offer(66);
		q.offer(85);
		q.add(25);
		
		System.out.println("All elements : "+q);
		System.out.println("remove elements : "+ q.poll());
		System.out.println("remove elements : "+ q.remove());
		System.out.println("fetch element : " + q.peek());
		System.out.println("fetch element : "+ q.element());
		System.out.println("print elements : "+ q);
		System.out.println("is empty "+ q.isEmpty());
		System.out.println("Size is : " + q.size());
		
		
		
		
	}


}
