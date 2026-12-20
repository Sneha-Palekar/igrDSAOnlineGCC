package com.igr.stack;

import java.util.Scanner;

public class StackTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StackUsingLLHeadBeg stack = new StackUsingLLHeadBeg();
		int choice;
		do {
			System.out.println("\n1. Push");
			System.out.println("2. Pop");
			System.out.println("3. Peek");
			System.out.println("4. Display");
			System.out.println("5. Is Empty");
			System.out.println("6. Exit");
			
			System.out.println("Enter your choice: ");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter data: ");
				int data = sc.nextInt();
				stack.push(data);
				break;
			case 2:
				stack.pop();
				break;
			case 3:
				stack.peek();
				break;
			case 4:
				stack.display();
				break;
			case 5:
				stack.isEmpty();
				break;
			case 6:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid Choice");
			}
		}while(choice != 6);
	}
}
