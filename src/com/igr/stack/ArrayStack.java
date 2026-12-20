package com.igr.stack;

import java.util.EmptyStackException;

public class ArrayStack {
	private Book[] arr;
	private int top;
	private int capacity;
	
	public ArrayStack(int size) {
		this.capacity = size;
		this.arr = new Book[size];
		this.top = -1;
	}
	
	public void push(Book item) {
		if (top == capacity - 1) 
			throw new StackOverflowError("Stack is full");
		arr[++top] = item;
	}
	
	public Book pop() {
		if (top == -1) 
			throw new EmptyStackException();
		return arr[top--];
	}
	
	public Book peek() {
		if (top == -1)
			throw new EmptyStackException();
		return arr[top];
	}
	
	public int size() {
		return top + 1;
	}
	
	public static void main(String[] args) {
		ArrayStack as = new ArrayStack(10);
		
		String color = "green";
		Book book = new Book(color);
        as.push(book);
        
        String color1 = "yellow";
		Book book1 = new Book(color1);
        as.push(book1);
        
        System.out.println(as.peek());
        
        as.pop();
        
        System.out.println(as.peek());
		
        System.out.println(as.size());
	}
}

