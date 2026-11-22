package com.igr.dcll;

import java.util.Iterator;

public class StudentDoublyCirularLinkedList {
	class DCLLNode{
		Student StudentData;
		DCLLNode next;
		DCLLNode prev;
	}
	
	DCLLNode head;
	
	void insertAtBeg(Student data) {
		DCLLNode navin = new DCLLNode();
		navin.StudentData = data;
		if(head == null) {
			head = navin;
			head.next = navin;
			head.prev = navin;
			return;
		}
		navin.next = head;
		navin.prev = head.prev;
		head.prev.next = navin;
		head.prev = navin;
		head = navin;
	}
	
	void insertAtEnd(Student data) {
		DCLLNode navin = new DCLLNode();
		navin.StudentData = data;
		if(head == null) {
			head = navin;
			head.next = navin;
			head.prev = navin;
			return;
		}
		navin.next = head;
		navin.prev = head.prev;
		head.prev.next = navin;
		head.prev = navin;
	}
	
	void insertAtMid(Student data, int index) {
		if(index < 1) {
			System.out.println("Invalid Index");
			return;
		}
		
		DCLLNode navin = new DCLLNode();
		navin.StudentData = data;
		
		DCLLNode visitor = head;
		for(int i=0; i<index-1; i++) {
			visitor = visitor.next;
		}
		navin.next = visitor.next;
		navin.prev = visitor;
		visitor.next = navin;
		navin.next.prev = navin;
	}
	
	void deleteAtBeg() {
		if(head == null) return;
		head.prev.next = head.next;
		head.next.prev = head.prev;
		head = head.next;
	}
	
	void deleteAtEnd() {
		if(head == null) return;
		head.prev.prev.next = head;
		head.prev = head.prev.prev;
	}
	
	void deleteAtMid(int index) {
		if(index < 1) {
			System.out.println("Invalid Index");
			return;
		}
		DCLLNode visitor = head;
		for(int i=0; i<index-1; i++) {
			visitor = visitor.next;
		}
		DCLLNode temp = visitor.next;
		visitor.next = temp.next;
		temp.next.prev = visitor;
	}
	
	void reverse() {
		if(head == null) return;
		DCLLNode current = head;
		do {
			DCLLNode temp = current.next;
			current.next = current.prev;
			current.prev = temp;
			current = current.prev;
		}while(current != head);
		head = head.next;
	}
	
	void Find(int id) {
		if(head == null) {
			System.out.println("List id empty");
			return;
		}
		DCLLNode visitor = head;
		int index = 0;
		do {
			if(visitor.StudentData.Id == id) {
				System.out.println("Element Found at Index: " + index);
				System.out.println(visitor.StudentData);
				return;
			}
			visitor = visitor.next;
			index++;
		}while(visitor != head);
		System.out.println("Student not Found");
	}
	
	void FindDelete(int id) {
		 if(head == null) {
			 System.out.println("List id empty");
			 return;
		 }
		 DCLLNode visitor = head;
		 int index = 0;
		 do {
			 if (visitor.StudentData.Id == id) {
				 if(visitor == head) {
					 deleteAtBeg();
					 return;
				 }else {
					 visitor.prev.next = visitor.next;
					 visitor.next.prev = visitor.prev;
				 }
				 System.out.println("Student found at index: " + index + " and deleted successfully");
				 return;
			 }
			 visitor = visitor.next;
			 index++;
		 }while(visitor != head);
		 System.out.println("Student not Found");
	}
	
	void InsertIfNotPresent(Student data){
		if(head != null) {
			DCLLNode visitor = head;
			do {
				if(visitor.StudentData.equals(data)) {
					System.out.println("Student already exists..");
				}
				visitor = visitor.next;
			}while(visitor != head);
		}
		insertAtEnd(data);
		System.out.println("Student Inserted Successfully!");
	}
	
	void display() {
		DCLLNode visitor = head;
		do {
			System.out.println(visitor.StudentData.toString());
			visitor = visitor.next;
		}while(visitor != head);
		System.out.println();
	}
}
