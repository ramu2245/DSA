package com.codegnan.list;

import java.util.*;

public class DeleteCase {
	
	//delete at beginning
	public ListNode deletebeg(ListNode head) {
		head = head.next;
		return head;
	}
	
	//delete at position
	public ListNode delPos(ListNode head, int pos) {
		ListNode ptr = head;
		for(int i = 1; i<pos-1;i++) {
			ptr = ptr.next;
		}
		ListNode delEle = ptr.next;
		ListNode nextEle = delEle.next;
		ptr.next =nextEle;
		return head;
	}
	
	//delete at last
	
	public ListNode delLast(ListNode head) {
		ListNode  ptr = head;
		while(ptr.next.next!= null) {
			ptr = ptr.next;
			
		}
		ptr.next = null;
		return head;
		
	}
	
	public void travers(ListNode head) {
		ListNode temp = head;
		while(temp !=null) {
			System.out.println(temp.val+ " ");
			temp = temp.next;
		}
	}


	public static void main(String[] args, ListNode head) {
		
		//creating Nodes
		ListNode l1= new ListNode(4);
		ListNode l2= new ListNode(8);
		ListNode l3= new ListNode(12);
		ListNode l4= new ListNode(16);
		ListNode l5= new ListNode(20);
		ListNode l6= new ListNode(24);
		
		l1.next =l2;
		l2.next = l3;
		l3.next = l4;
		l4.next = l5;
		l5.next = l6;
		l6.next = null;
		
		DeleteCase dc = new DeleteCase();
		dc.travers(head);
		
		head = dc.deletebeg(head);
		System.out.println();
		dc.travers(head);
		
		dc.delPos(head, 3);
		System.out.println();
		dc.travers(head);
		
		dc.delLast(head);
		System.out.println();
		dc.travers(head);
		
		

	}

}
