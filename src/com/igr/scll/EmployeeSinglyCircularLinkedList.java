package com.igr.scll;

public class EmployeeSinglyCircularLinkedList {

    class SCLLNode {
        Employee EmployeeData;
        SCLLNode next;
    }

    SCLLNode head;

    // Insert at Beginning
    void insertAtBeg(Employee data) {
        SCLLNode naya = new SCLLNode();
        naya.EmployeeData = data;

        if (head == null) {
            head = naya;
            naya.next = head;
            return;
        }

        SCLLNode traveller = head;

        while (traveller.next != head) {
            traveller = traveller.next;
        }

        naya.next = head;
        traveller.next = naya;
        head = naya;
    }

    // Insert at End
    void insertAtEnd(Employee data) {
        SCLLNode navin = new SCLLNode();
        navin.EmployeeData = data;

        if (head == null) {
            head = navin;
            navin.next = head;
            return;
        }

        SCLLNode traveller = head;

        while (traveller.next != head) {
            traveller = traveller.next;
        }

        traveller.next = navin;
        navin.next = head;
    }

    // Insert at Middle / Position
    void insertAtMid(int index, Employee data) {
        if (index < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (index == 1) {
            insertAtBeg(data);
            return;
        }

        if (head == null) {
            System.out.println("Invalid position");
            return;
        }

        SCLLNode traveller = head;
        int count = 1;

        while (count < index - 1 && traveller.next != head) {
            traveller = traveller.next;
            count++;
        }

        if (count != index - 1) {
            System.out.println("Invalid position");
            return;
        }

        SCLLNode naya = new SCLLNode();
        naya.EmployeeData = data;

        naya.next = traveller.next;
        traveller.next = naya;
    }

    // Delete at Beginning
    void deleteAtBeg() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        SCLLNode traveller = head;

        while (traveller.next != head) {
            traveller = traveller.next;
        }

        head = head.next;
        traveller.next = head;
    }

    // Delete at End
    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == head) {
            head = null;
            return;
        }

        SCLLNode traveller = head;

        while (traveller.next.next != head) {
            traveller = traveller.next;
        }

        traveller.next = head;
    }

    // Delete at Middle / Position
    void deleteAtMid(int index) {
        if (head == null || index < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (index == 1) {
            deleteAtBeg();
            return;
        }

        SCLLNode traveller = head;
        int count = 1;

        while (count < index - 1 && traveller.next != head) {
            traveller = traveller.next;
            count++;
        }

        if (count != index - 1 || traveller.next == head) {
            System.out.println("Invalid position");
            return;
        }

        traveller.next = traveller.next.next;
    }

    // Reverse Circular Linked List
    void reverse() {
        if (head == null || head.next == head) {
            return;
        }

        SCLLNode current = head;
        SCLLNode magcha = head;
        SCLLNode pudcha;

        do {
            pudcha = current.next;
            current.next = magcha;
            magcha = current;
            current = pudcha;

        } while (current != head);

        head.next = magcha;
        head = magcha;
    }

    // Find Employee
    void Find(int empId) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        SCLLNode visitor = head;
        int index = 1;

        do {
            if (visitor.EmployeeData.empId == empId) {
                System.out.println("Employee found at position: " + index);
                System.out.println(visitor.EmployeeData);
                return;
            }

            visitor = visitor.next;
            index++;

        } while (visitor != head);

        System.out.println("Employee not found");
    }

    // Find and Delete Employee
    void FindDelete(int empId) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        SCLLNode visitor = head;
        SCLLNode prev = null;

        do {
            if (visitor.EmployeeData.empId == empId) {
                if (visitor == head) {
                    deleteAtBeg();
                } else {
                    prev.next = visitor.next;
                }

                System.out.println("Employee deleted successfully");
                return;
            }

            prev = visitor;
            visitor = visitor.next;

        } while (visitor != head);

        System.out.println("Employee not found");
    }

    // Insert Only If Employee Does Not Exist
    void InsertIfNotInList(Employee data) {
        if (head != null) {
            SCLLNode visitor = head;

            do {
                if (visitor.EmployeeData.empId == data.empId) {
                    System.out.println("Employee already exists");
                    return;
                }

                visitor = visitor.next;

            } while (visitor != head);
        }

        insertAtEnd(data);
        System.out.println("Employee inserted successfully");
    }

    // Display List
    void displayList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        SCLLNode visitor = head;

        do {
            System.out.println(visitor.EmployeeData);
            System.out.println("--------------------");

            visitor = visitor.next;

        } while (visitor != head);
    }
}