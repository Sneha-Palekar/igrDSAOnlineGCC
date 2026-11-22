package com.igr.dcll;

public class DCLLTest {
	public static void main(String[] args) {
		DoublyCircularLinkedList dcll = new DoublyCircularLinkedList();
		dcll.InsertAtBeg(1);
		dcll.InsertAtBeg(2);
		dcll.InsertAtBeg(3);
		dcll.InsertAtEnd(4);
		dcll.InsertAtEnd(5);
		
		dcll.InsertAtMid(8, 2);
		
		dcll.deleteAtBeg();
		
		dcll.deleteAtEnd();
		dcll.display();
		
		dcll.reverse();
		
		dcll.display();
		
		dcll.Find(8);
		
		dcll.FindDelete(8);
		
		dcll.display();
		
		dcll.InsertIfNotInList(8);
		dcll.display();
		
	}
}
