package com.codegnan.list;

import java.util.LinkedList;

public class DeleteCaseUsingLinkedList {
	LinkedList<Integer> list = new LinkedList<>();
	
	// Inserting values
	public void add(int n) {
		list.add(n);	
	}
	
	public void deleteFirst() {
		list.pollFirst();
	}
	
	public void deleteLast() {
		list.pollLast();
	}
	
	public void deleteBasedOnPosition(int index) {
		list.remove(index);
	}
	
	public void display() {
		System.out.println(list);
	}

	public static void main(String[] args) {
		DeleteCaseUsingLinkedList obj = new DeleteCaseUsingLinkedList();
		obj.add(7);
		obj.add(9);
		obj.add(2);
		obj.add(12);
		obj.add(5);	
		obj.display();
		
		obj.deleteBasedOnPosition(1);
		obj.display();
		obj.deleteFirst();
		obj.display();
		obj.deleteLast();
		obj.display();
		
	}
}
