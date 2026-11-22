package com.igr.dll;

public class StudentDoublyLinkedList {

    class DLLNode {
        Student StudentData;
        DLLNode next;
        DLLNode prev;
    }

    DLLNode head;

    void insertAtBeg(Student data) {

        DLLNode navin = new DLLNode();
        navin.StudentData = data;

        if(head == null) {
            head = navin;
            return;
        }

        navin.next = head;
        head.prev = navin;
        head = navin;
    }

    void insertAtEnd(Student data) {

        DLLNode navin = new DLLNode();
        navin.StudentData = data;

        if(head == null) {
            head = navin;
            return;
        }

        DLLNode visitor = head;

        while(visitor.next != null) {
            visitor = visitor.next;
        }

        visitor.next = navin;
        navin.prev = visitor;
    }

    void insertAtMid(Student data, int index) {

        if(index < 1) {
            System.out.println("Invalid Index");
            return;
        }

        if(head == null) {
            System.out.println("List is empty");
            return;
        }

        DLLNode navin = new DLLNode();
        navin.StudentData = data;

        DLLNode visitor = head;

        for(int i = 0; i < index - 1; i++) {
            if(visitor.next == null) {
                System.out.println("Invalid Index");
                return;
            }
            visitor = visitor.next;
        }

        navin.next = visitor.next;
        navin.prev = visitor;

        if(visitor.next != null) {
            visitor.next.prev = navin;
        }

        visitor.next = navin;
    }

    void deleteAtBeg() {

        if(head == null) return;

        head = head.next;

        if(head != null) {
            head.prev = null;
        }
    }

    void deleteAtEnd() {

        if(head == null) return;

        if(head.next == null) {
            head = null;
            return;
        }

        DLLNode visitor = head;

        while(visitor.next != null) {
            visitor = visitor.next;
        }

        visitor.prev.next = null;
    }

    void deleteAtMid(int index) {

        if(index < 1) {
            System.out.println("Invalid Index");
            return;
        }

        if(head == null) return;

        DLLNode visitor = head;

        for(int i = 0; i < index - 1; i++) {
            if(visitor.next == null) {
                System.out.println("Invalid Index");
                return;
            }
            visitor = visitor.next;
        }

        if(visitor.prev == null || visitor.next == null) {
            System.out.println("Invalid Index");
            return;
        }

        visitor.prev.next = visitor.next;
        visitor.next.prev = visitor.prev;
    }

    void reverse() {

        if(head == null) return;

        DLLNode current = head;
        DLLNode temp = null;

        while(current != null) {

            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            current = current.prev;
        }

        if(temp != null) {
            head = temp.prev;
        }
    }

    void Find(int id) {

        if(head == null) {
            System.out.println("List is empty");
            return;
        }

        DLLNode visitor = head;
        int index = 0;

        while(visitor != null) {

            if(visitor.StudentData.Id == id) {
                System.out.println("Element Found at Index: " + index);
                System.out.println(visitor.StudentData);
                return;
            }

            visitor = visitor.next;
            index++;
        }

        System.out.println("Student not Found");
    }

    void FindDelete(int id) {

        if(head == null) {
            System.out.println("List is empty");
            return;
        }

        DLLNode visitor = head;
        int index = 0;

        while(visitor != null) {

            if(visitor.StudentData.Id == id) {

                if(visitor == head) {
                    deleteAtBeg();
                }
                else if(visitor.next == null) {
                    deleteAtEnd();
                }
                else {
                    visitor.prev.next = visitor.next;
                    visitor.next.prev = visitor.prev;
                }

                System.out.println("Student found at index: " + index +
                                   " and deleted successfully");
                return;
            }

            visitor = visitor.next;
            index++;
        }

        System.out.println("Student not Found");
    }

    void InsertIfNotPresent(Student data) {

        if(head != null) {

            DLLNode visitor = head;

            while(visitor != null) {

                if(visitor.StudentData.equals(data)) {
                    System.out.println("Student already exists..");
                    return;
                }

                visitor = visitor.next;
            }
        }

        insertAtEnd(data);
        System.out.println("Student Inserted Successfully!");
    }

    void display() {

        DLLNode visitor = head;

        while(visitor != null) {
            System.out.println(visitor.StudentData.toString());
            visitor = visitor.next;
        }

        System.out.println();
    }

}
