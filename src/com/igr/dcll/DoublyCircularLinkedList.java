package com.igr.dcll;

public class DoublyCircularLinkedList {
	DCLLNode head;
	
	void InsertAtBeg(int data) {
		DCLLNode navin = new DCLLNode();
		navin.data = data;
		if(head == null) {
			head = navin;
			navin.next = navin;
			navin.prev = navin;
			return;
		}
		navin.next = head;
		navin.prev = head.prev;
		head.prev.next = navin;
		head.prev = navin;
		head = navin;
	}
	
	void InsertAtEnd(int data) {
		DCLLNode navin = new DCLLNode();
		navin.data = data;
		if(head == null) {
			head = navin;
			navin.next = navin;
			navin.prev = navin;
			return;
		}
		navin.next = head;
		navin.prev = head.prev;
		head.prev.next = navin;
		head.prev = navin;
	}
	
	void InsertAtMid(int data, int index) {
		if(index < 1) {
			System.out.println("Invalid Index");
			return;
		}
		if(index == 1) {
			InsertAtBeg(data);
			return;
		}
		
		DCLLNode visitor = head;
		if(visitor == null) {
			System.out.println("Invalid Index");
			return;
		}
		
		do {
			visitor = visitor.next;
			index--;
		}while(index > 2 && visitor.next != head);
		
		if (index > 2) {
            System.out.println("Invalid index");
            return;
        }
		
		DCLLNode navin = new DCLLNode();
		navin.data = data;
		
		navin.next = visitor.next;
		navin.prev = visitor;
		visitor.next.prev = navin;
		visitor.next = navin;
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
		if (index < 1) {
			System.out.println("Invalid Index..");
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
	
	void Find(int data) {
		DCLLNode visitor = head;
		int index = 0;
		
		do {
			if(visitor.data == data) {
				System.out.println("Element Found at index: " + index);
				return;
			}
			visitor = visitor.next;
			index++;
		}while(visitor != head);
		System.out.println("Element not found");
	}
	
	void FindDelete(int data) {
		DCLLNode visitor = head;
		do {
			if(visitor.data == data) {
				visitor.prev.next = visitor.next;
                visitor.next.prev = visitor.prev;
                System.out.println(data + " Deleted Successfully");
                return;
			}
			visitor = visitor.next;
		}while(visitor != head);
		System.out.println("Element not found");
	}
	
	void InsertIfNotInList(int data) {
		DCLLNode visitor = head;
		int index = 0;
		
		do {
			if(visitor.data == data) {
				System.out.println("Element Found at index: " + index);
				return;
			}
			visitor = visitor.next;
			index++;
		}while(visitor != head);
		InsertAtEnd(data);
	}
	
	void display() {
		if(head == null) return;
		DCLLNode travel = head;
		do {
			System.out.print(travel.data + " ");
			travel = travel.next;
		}while(travel != head);
		System.out.println();
	}
}
