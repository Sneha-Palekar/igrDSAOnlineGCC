package com.igr.sll;

public class Employee {

    int empId;
    String empName;
    String department;
    double salary;

    public Employee(int empId, String empName, String department, double salary) {

        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {

        return "Employee ID: " + empId
                + "\nEmployee Name: " + empName
                + "\nDepartment: " + department
                + "\nSalary: " + salary;
    }
}