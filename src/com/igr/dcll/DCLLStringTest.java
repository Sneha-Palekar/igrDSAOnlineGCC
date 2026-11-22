package com.igr.dcll;

public class DCLLStringTest {
	public static void main(String[] args) {
		DoublyCircularLinkedListUsingString dclls = new DoublyCircularLinkedListUsingString();
		dclls.InsertAtBeg("Sneha");
		dclls.InsertAtBeg("Nishu");
		dclls.InsertAtBeg("Vishu");
		dclls.InsertAtEnd("Shradha");
		dclls.InsertAtMid("Tanu", 0);
		dclls.display();
		
		dclls.deleteAtBeg();
		dclls.display();
		dclls.deleteAtEnd();
		dclls.display();
		
		dclls.deleteAtMid(1);
		dclls.display();
		
		dclls.Find("Sneha");
		
		dclls.FindDelete("Sneha");
		dclls.display();
		
		dclls.InsertIfNotPresent("Neha");
		dclls.display();
		
		dclls.InsertIfNotPresent("Neha");
		dclls.display();
		
		dclls.reverse();
		dclls.display();
	}
}
