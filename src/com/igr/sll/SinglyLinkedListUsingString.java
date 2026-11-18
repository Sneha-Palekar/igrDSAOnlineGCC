package com.igr.sll;

public class SinglyLinkedListUsingString {
	SLLNode head;

	void insertAtBeg(String strData) {
		SLLNode naya = new SLLNode(); // allocate memory to node
		naya.strData = strData; // assign input data value to the data part of newly created node
		naya.next = head; // assign next part of the newly created node with the existing first nodes
							// address
		head = naya; // update head to point the latest first node of list
	}

	void insertAtEnd(String strData) {
		SLLNode navin = new SLLNode();
		navin.strData = strData;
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

	void insertAtMid(int index, String strData) {
		SLLNode navin = new SLLNode();
		navin.strData = strData;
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

	void Find(String strData) {
		SLLNode visitor = head;
		int index = 0;
		while (visitor != null) {
			if (visitor.strData == strData) {
				System.out.println(strData + " Found at index " + index);
			}
			visitor = visitor.next;
			index++;
		}
	}

	void FindDelete(String strData) {
		SLLNode visitor = head;
		SLLNode prev = null;
		while (visitor != null) {
			if (visitor.strData == strData) {
				if (prev == null) {
					head = visitor.next;
				} else {
					prev.next = visitor.next;
				}
				System.out.println(strData + " Deleted Successfully ");
				return;
			}
			prev = visitor;
			visitor = visitor.next;
		}
		System.out.println(strData + " Not Found ");
	}

	void InsertIfNotInList(String strData) {
		SLLNode navin = new SLLNode();
		navin.strData = strData;
		SLLNode visitor = head;
		while (visitor.next != null) {
			if (visitor.strData == strData) {
				System.out.println(strData + " Already Present ");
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
			System.out.print(visitor.strData + "  ");
			visitor = visitor.next;
		}
		System.out.println();
	}
}
