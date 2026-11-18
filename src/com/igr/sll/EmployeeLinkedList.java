package com.igr.sll;

public class EmployeeLinkedList {

    // head / first / front
    SLLNode head;

    void insertAtBeg(Employee data) {

        SLLNode naya = new SLLNode(); // allocate memory to node

        naya.EmployeeData = data; // assign employee object to newly created node

        naya.next = head; // assign next part with existing first node's address

        head = naya; // update head to point to the latest first node
    }

    void insertAtEnd(Employee data) {

        SLLNode navin = new SLLNode();

        navin.EmployeeData = data;

        if (head == null) {
            head = navin;
            return;
        }

        SLLNode traveller = head;

        while (traveller.next != null) {
            traveller = traveller.next;
        }

        traveller.next = navin;
    }

    void insertAtMid(int index, Employee data) {

        SLLNode navin = new SLLNode();

        navin.EmployeeData = data;

        if (index == 1) {
            navin.next = head;
            head = navin;
            return;
        }

        SLLNode visitor = head;

        while (index > 2 && visitor != null) {
            visitor = visitor.next;
            index--;
        }

        if (visitor == null) {
            System.out.println("Invalid index");
            return;
        }

        navin.next = visitor.next;
        visitor.next = navin;
    }

    void deleteAtBeg() {

        if (head == null)
            return;

        head = head.next;
    }

    void deleteAtEnd() {

        if (head == null)
            return;

        if (head.next == null) {
            head = null;
            return;
        }

        SLLNode visitor = head;

        while (visitor.next.next != null) {
            visitor = visitor.next;
        }

        visitor.next = null;
    }

    void deleteAtMid(int index) {

        if (head == null || index < 1) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 1) {
            head = head.next;
            return;
        }

        SLLNode visit = head;

        while (index > 2 && visit.next != null) {
            visit = visit.next;
            index--;
        }

        if (visit.next == null) {
            System.out.println("Invalid index");
            return;
        }

        visit.next = visit.next.next;
    }

    void reverse() {

        SLLNode current = head;

        SLLNode magcha = null;

        SLLNode pudcha = null;

        while (current != null) {

            pudcha = current.next;

            current.next = magcha;

            magcha = current;

            current = pudcha;
        }

        head = magcha;
    }

    void Find(int empId) {

        SLLNode visitor = head;

        int index = 0;

        while (visitor != null) {

            if (visitor.EmployeeData.empId == empId) {

                System.out.println(
                    "Employee ID " + empId + " Found at index " + index
                );

                System.out.println(visitor.EmployeeData);
            }

            visitor = visitor.next;

            index++;
        }
    }

    void FindDelete(int empId) {

        SLLNode visitor = head;

        SLLNode prev = null;

        while (visitor != null) {

            if (visitor.EmployeeData.empId == empId) {

                if (prev == null) {
                    head = visitor.next;
                } else {
                    prev.next = visitor.next;
                }

                System.out.println(empId + " Deleted Successfully");

                return;
            }

            prev = visitor;

            visitor = visitor.next;
        }

        System.out.println(empId + " Not Found");
    }

    void InsertIfNotInList(Employee data) {

        if (head == null) {
            insertAtBeg(data);
            return;
        }

        SLLNode navin = new SLLNode();

        navin.EmployeeData = data;

        SLLNode visitor = head;

        while (visitor != null) {

            if (visitor.EmployeeData.empId == data.empId) {

                System.out.println(data.empId + " Already Present");

                return;
            }

            if (visitor.next == null) {
                break;
            }

            visitor = visitor.next;
        }

        visitor.next = navin;
    }

    void displayList() {

        if (head == null) {
            System.out.println("Employee list is empty");
            return;
        }

        SLLNode visitor = head;

        while (visitor != null) {

            System.out.println(visitor.EmployeeData);

            System.out.println("-------------------------");

            visitor = visitor.next;
        }

        System.out.println();
    }

}