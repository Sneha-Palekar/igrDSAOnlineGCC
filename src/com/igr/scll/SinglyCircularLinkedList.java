package com.igr.scll;

import com.igr.sll.SLLNode;

public class SinglyCircularLinkedList {
	SCLLNode head;

	void InsertAtBeg(int data) {
		SCLLNode naya = new SCLLNode(); // naya la navin memory allocate keli
		naya.data = data; // naya madhe data store kela
		if (head == null) {
			naya.next = naya; // naya la swatalach point kela
			head = naya; // ani naya node la head banavla
			return;
		}
		SCLLNode visitor = head; // list la last node la pohuchnya sathi visitor node while loop use karun travel kela
		while (visitor.next != head) {
			visitor = visitor.next;
		}
		naya.next = head; // naya head la point kela
		visitor.next = naya; // visitor ata last node var ahe tyala naya node la point kela
		head = naya; // ata aplya naya node la head banavla
	}

	void InsertAtEnd(int data) {
		SCLLNode naya = new SCLLNode();
		naya.data = data;
		SCLLNode visitor = head;
		while (visitor.next != head) {
			visitor = visitor.next;
		}
		naya.next = head; // naya node last asayla pahije tya mule tyala head la point kela
		visitor.next = naya; // ani visitor node jo ki apla present last node ahe tyala naya la point kela jo
								// apla current last node ahe
	}

	void InsertAtMid(int data, int index) {
		SCLLNode naya = new SCLLNode();
		naya.data = data;
		// corner case: inserting at index 0
		if (index == 0) {            //jar apla index 0 asel mhanjech apla starting node mhanun InsertAtBeg ha method call kela
			InsertAtBeg(data);
			return;
		}
		if (head == null)        //jar head null asel ani user ne index > 0 dila tar exception throw karel
			throw new IndexOutOfBoundsException();

		// corner case of inserting at index 1
		if (index == 1) {      //user ne delela index jar 1 asel tar 
			naya.next = head.next;    //head chya next jithe point karto tithe naya cha next point kara
			head.next = naya;        // and head cha next naya la point kara
			return;
		}
		SCLLNode visitor = head.next;      //apan already index 1 chi corner case solve kelya mule visitor node head cha next mhanje 1 index la thevli
		//int count=1;
		for (int i = 0; i < index - 2; i++) {    
			if (visitor == head) {          //jar apan traverse kartana head la pohuchalo yacha artha index ist madhe availabe nahiye mg exception throw keli
				throw new IndexOutOfBoundsException();
			}
			visitor = visitor.next;
		//	count++;
		}
		//if(count!=index-1) {
			
		//}
		naya.next = visitor.next;   //jar havya tya index paryanta pohuchlo tar apla naya node cha next visitor chya next la point kara
		visitor.next = naya;      // ani visitor cha next aplya naya la point kara
	}

	void DeleteAtBeg() {
		if (head == null)
			return;

		SCLLNode visitor = head;
		while (visitor.next != head) {
			visitor = visitor.next;
		}
		head = head.next;
		visitor.next = head;
	}

	void DeleteAtEnd() {
		SCLLNode visitor = head;
		while (visitor.next.next != head) {
			visitor = visitor.next;
		}
		visitor.next = head;
	}

	void DeleteAtMid(int index) {
		SCLLNode visitor = head;
		for (int i = 0; i < index - 1; i++) {
			visitor = visitor.next;
		}
		visitor.next = visitor.next.next;
	}

	void Find(int data) {
		SCLLNode visitor = head;
		int index = 0;
		while (visitor.next != head) {
			if (visitor.data == data) {
				System.out.println(data + " found at index: " + index);
				return;
			}
			visitor = visitor.next;
			index++;
		}
		System.out.println("Element not Found!");
	}

	void FindDelete(int data) {
		if (head == null)
			return;

		if (head.data == data) {
			SCLLNode visitor = head;
			while (visitor.next != head) {
				visitor = visitor.next;
			}
			head = head.next;
			visitor.next = head;
		}

		SCLLNode visitor = head;
		while (visitor.next != head) {
			if (visitor.next.data == data) {
				visitor.next = visitor.next.next;
			}
			visitor = visitor.next;
		}
	}

	void InsertIfNotPresent(int data) {
		SCLLNode naya = new SCLLNode();
		naya.data = data;
		if (head == null) {
			head = naya;
			head.next = head;
			return;
		}

		SCLLNode visitor = head;
		int index = 0;
		do {
			if (visitor.data == data) {
				System.out.println(data + " aready present at index: " + index);
				return;
			}
			visitor = visitor.next;
			index++;
		} while (visitor != head);

		visitor.next.next = naya;
		naya.next = head;
	}

	void reverse() {
		SCLLNode current = head;

		SCLLNode visitor = head;
		while (visitor.next != head) {
			visitor = visitor.next;
		}
		SCLLNode magcha = visitor;

		SCLLNode pudcha = null;

		do {
			pudcha = current.next;
			current.next = magcha;
			magcha = current;
			current = pudcha;
		} while (current != head);
		head = magcha;
	}

	void Display() {
		if (head == null) {
			return;
		}
		SCLLNode visitor = head;
		System.out.print(visitor.data + " ");
		visitor = visitor.next;
		while (visitor != head) {
			System.out.print(visitor.data + " ");
			visitor = visitor.next;
		}
		System.out.println();
	}
}
