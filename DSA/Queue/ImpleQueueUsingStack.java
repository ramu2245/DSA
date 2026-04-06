package com.codegnan.Queue;

import java.util.Stack;

public class ImpleQueueUsingStack {
	
	//two stacks
	Stack <Integer> inputStack = new Stack<>();
	Stack<Integer> outputStack = new Stack<>();
	
	//pushing
	public void push(int val) {
		inputStack.push(val);
	}
	
	//popping
	public int pop() {
		peek();
		return outputStack.pop();   //output Stack
	}
	
	//peeking
	public int peek() {
		if(outputStack.isEmpty()) {
			while(!inputStack.isEmpty()) {
				outputStack.push(inputStack.pop());
			}
		}
		return outputStack.peek
				();
	}
	//empty
	
	
	public boolean empty() {
		return inputStack.isEmpty() && outputStack.isEmpty();
	}
	
	
	public static void main(String[] dfggargs) {
		ImpleQueueUsingStack obj = new ImpleQueueUsingStack();
		obj.push(23);
		obj.push(82);
		obj.push(26);
		obj.push(93);
		System.out.println("peek element : "+ obj.peek());
		System.out.println("Pop element : "+ obj.pop());
		System.out.println("peek element : "+ obj.peek());
	
		
		
		
			
		
		
	}

}
