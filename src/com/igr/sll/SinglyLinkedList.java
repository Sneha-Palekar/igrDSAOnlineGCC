package com.igr.sll;

public class SinglyLinkedList {
//head/ first/ front
//tail/ last/ read
	SLLNode head;

	void insertAtBeg(int data) {
		SLLNode naya = new SLLNode(); // allocate memory to node
		naya.data = data; // assign input data value to the data part of newly created node
		naya.next = head; // assign next part of the newly created node with the existing first nodes
							// address
		head = naya; // update head to point the latest first node of list
	}

	void insertAtEnd(int data) {
		SLLNode navin = new SLLNode();
		navin.data = data;
		if (head == null) {
			head = navin;
			return;
		}
		SLLNode traveller = head;
		while (traveller.next != null) {
			traveller = traveller.next;
		}
		traveller.next = navin;
	}

	void insertAtMid(int index, int data) {
		SLLNode navin = new SLLNode();
		navin.data = data;
		if (index == 1) {
			navin.next = head;
			head = navin;
			return;
		}
		SLLNode visitor = head;
		while (index > 2 && visitor != null) {
			visitor = visitor.next;
			index--;
		}
		if (visitor == null) {
			System.out.println("Invalid index");
			return;
		}
		navin.next = visitor.next;
		visitor.next = navin;
	}

	void deleteAtBeg() {
		if (head == null)
			return;
		head = head.next;
	}

	void deleteAtEnd() {
		SLLNode visitor = head;
		while (visitor.next.next != null) {
			visitor = visitor.next;
		}
		visitor.next = null;
	}

	void deleteAtMid(int index) {
		SLLNode visit = head;
		while (index > 1) {
			visit = visit.next;
			index--;
		}
		visit.next = visit.next.next;
	}

	void reverse() {
		SLLNode current = head;
		SLLNode magcha = null;
		SLLNode pudcha = null;
		while (current != null) {
			pudcha = current.next;
			current.next = magcha;
			magcha = current;
			current = pudcha;
		}
		head = magcha;
	}

	void Find(int data) {
		SLLNode visitor = head;
		int index = 0;
		while (visitor != null) {
			if (visitor.data == data) {
				System.out.println(data + " Found at index " + index);
			}
			visitor = visitor.next;
			index++;
		}
	}

	void FindDelete(int data) {
		SLLNode visitor = head;
		SLLNode prev = null;
		while (visitor != null) {
			if (visitor.data == data) {
				if (prev == null) {
					head = visitor.next;
				} else {
					prev.next = visitor.next;
				}
				System.out.println(data + " Deleted Successfully ");
				return;
			}
			prev = visitor;
			visitor = visitor.next;
		}
		System.out.println(data + " Not Found ");
	}

	void InsertIfNotInList(int data) {
		SLLNode navin = new SLLNode();
		navin.data = data;
		SLLNode visitor = head;
		while (visitor.next != null) {
			if (visitor.data == data) {
				System.out.println(data + " Already Present ");
				return;
			}
			visitor = visitor.next;
		}
		visitor.next = navin;
	}

	void displayList() {
		if (head == null)
			return;
		// System.out.println(head.data);
		SLLNode visitor = head;
		while (visitor != null) {
			System.out.print(visitor.data + "  ");
			visitor = visitor.next;
		}
		System.out.println();
	}
}
