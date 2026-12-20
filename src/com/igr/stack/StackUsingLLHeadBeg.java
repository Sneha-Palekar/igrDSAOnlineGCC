package com.igr.stack;

public class StackUsingLLHeadBeg {
	StackNode top = null;
	
	void push(int data) {
		StackNode navin = new StackNode();
		navin.data = data;
		if(top == null) {
			top = navin;
		}else {
			navin.next = top;
			top = navin;
		}
	}
	
	void pop() {
		if(top == null) {
			System.out.println("Stack is Empty");
			return;
		}
		System.out.println("Deleted Element: " + top.data);
		top = top.next;
	}
	
	void peek() {
		if(top == null) {
			System.out.println("Stack is Empty");
			return;
		}
		System.out.println("Top element: " + top.data);
	}
	
	void isEmpty() {
		if(top == null) {
			System.out.println("Stack is Empty");
		}else {
			System.out.println("Stack is not Empty");
		}
	}
	
	void display() {
		if(top == null) {
			System.out.println("Stack is Empty");
			return;
		}
		StackNode visitor = top;
		while(visitor != null) {
			System.out.println(visitor.data );
			visitor = visitor.next;
		}
	}
	
}
