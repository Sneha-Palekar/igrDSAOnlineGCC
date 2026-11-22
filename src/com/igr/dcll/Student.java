package com.igr.dcll;

public class Student {
	int Id;
	String name;
	
	public Student(int id, String name) {
		super();
		Id = id;
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Student [Id=" + Id + ", name=" + name + "]";
	}
	
}
