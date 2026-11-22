package com.igr.dcll;

public class DoublyCircularLinkedListUsingString {
	DCLLNode head;
	
	void InsertAtBeg(String data) {
		DCLLNode navin = new DCLLNode();
		navin.strData = data;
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
	
	void InsertAtEnd(String data) {
		DCLLNode navin = new DCLLNode();
		navin.strData = data;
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
	
	void InsertAtMid(String data, int index) {
		if (index == 0) {
			InsertAtBeg(data);
			return;
		}
		DCLLNode navin = new DCLLNode();
		navin.strData = data;
		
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
		if(head == null) return;
		DCLLNode visit = head;
		for(int i=0; i<index-1; i++) {
			visit = visit.next;
		}
		DCLLNode temp = visit.next;
		visit.next = temp.next;
		temp.next.prev = visit;
	}
	
	void reverse() {
		if(head == null) return;
		DCLLNode current = head;
		do {
			DCLLNode team = current.next;
			current.next = current.prev;
			current.prev = team;
			current = current.prev;
		}while(current != head);
		head = head.next;
	}
	
	void Find(String data) {
		DCLLNode visitor = head;
		int index = 0;
		do {
			if(visitor.strData.equals(data)) {
				System.out.println("Element Found at index: " + index);
				return;
			}
			visitor = visitor.next;
			index++;
		}while(visitor != head);
	}
	
	void FindDelete(String data) {
		DCLLNode visitor = head;
		int index = 0;
		do {
			if(visitor.strData.equals(data)) {
				visitor.prev.next = visitor.next;
				visitor.next.prev = visitor.prev;
				System.out.println("Element Found at index: " + index + " Deleted Successfuly");
				return;
			}
			visitor = visitor.next;
			index++;
		}while(visitor != head);
	}
	
	void InsertIfNotPresent(String data) {
	    DCLLNode naya = new DCLLNode();
	    naya.strData = data;

	    if(head == null) {
	        head = naya;
	        head.next = head;
	        head.prev = head;
	        return;
	    }

	    DCLLNode visitor = head;
	    int index = 0;

	    do {
	        if(visitor.strData.equals(data)) {
	            System.out.println(data + " already present at index: " + index);
	            return;
	        }

	        visitor = visitor.next;
	        index++;

	    } while(visitor != head);

	    naya.next = head;
	    naya.prev = head.prev;

	    head.prev.next = naya;
	    head.prev = naya;

	}
	
	void display() {
		DCLLNode visitor = head;
		do {
			System.out.print(visitor.strData + " ");
			visitor = visitor.next;
		}while(visitor != head);
		System.out.println();
	}
	
}
