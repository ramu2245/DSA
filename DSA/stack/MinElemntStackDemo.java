package com.codegnan.stack;

import java.util.Stack;

public class MinElemntStackDemo {
		Stack<Integer> st = new Stack<>();
		Stack<Integer> minSt = new Stack<>();
		
		public void push(int val) {
			st.push(val);
			if(minSt.isEmpty() || val<=minSt.peek()) {
				minSt.push(val);
			}
		}
		
		public void pop() {
			if(st.peek().equals(minSt.peek())) {
				minSt.pop();
			}
			st.pop();
		}
		public int peek() {
			return st.peek();
			
		}
		public int getMin() {
			return minSt.peek();
		}
		
		public static void main(String[] args) {
		    MinElemntStackDemo obj = new MinElemntStackDemo();

		    obj.push(5);
		    obj.push(2);
		    obj.push(10);
		    obj.push(1);
		    obj.push(3);

		    System.out.println("Min: " + obj.getMin()); // 1

		    obj.pop();
		    obj.pop();

		    System.out.println("Min: " + obj.getMin()); // 2
		}

}
