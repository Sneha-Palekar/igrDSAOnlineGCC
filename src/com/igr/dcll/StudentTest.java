package com.igr.dcll;

public class StudentTest {
	public static void main(String[] args) {
		StudentDoublyCirularLinkedList list = new StudentDoublyCirularLinkedList();
		Student stud1 = new Student(1, "Sneha");
		Student stud2 = new Student(2, "Prerna");
		Student stud3 = new Student(3, "Ruby");
		
		
		list.insertAtBeg(stud1);
		list.insertAtBeg(stud2);
		list.display();
		
		list.insertAtEnd(stud3);
		list.display();
		
		list.insertAtMid(stud3, 1);
		list.display();
		
		list.deleteAtBeg();
		list.display();
		
		list.deleteAtEnd();
		list.display();
		
		list.deleteAtMid(1);
		list.display();
		
		
	}
}
