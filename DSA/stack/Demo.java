package com.codegnan.stack;

import java.util.Stack;

public class Demo {
	public static void main(String[] args) {
		Stack <Integer> st = new Stack();
		st.push(78);	
		st.push(19);
		st.push(63);
		st.push(82);
		st.push(25);
		st.push(84);
		System.out.println("Size of the Stack "+ st.size());
		System.out.println("top element "+ st.peek());
		System.out.println("Search element "+ st.search(84));
		System.out.println("remove element " + st.pop()); 
		System.out.println("find is empty or not "+ st.isEmpty());
		
	}

}
