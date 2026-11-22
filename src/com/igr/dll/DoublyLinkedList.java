package com.igr.dll;

public class DoublyLinkedList {

    // head/ first/ front
    // tail/ last/ rear

    DLLNode head;

    // Insert at Beginning
    void insertAtBeg(int data) {

        DLLNode naya = new DLLNode();

        naya.data = data;

        naya.next = head;

        naya.prev = null;

        if (head != null) {
            head.prev = naya;
        }

        head = naya;
    }

    // Insert at End
    void insertAtEnd(int data) {

        DLLNode navin = new DLLNode();

        navin.data = data;

        if (head == null) {
            head = navin;
            return;
        }

        DLLNode traveller = head;

        while (traveller.next != null) {
            traveller = traveller.next;
        }

        traveller.next = navin;

        navin.prev = traveller;
    }

    // Insert at Middle
    void insertAtMid(int index, int data) {

        DLLNode navin = new DLLNode();

        navin.data = data;

        if (index < 1) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 1) {
            insertAtBeg(data);
            return;
        }

        DLLNode visitor = head;

        while (index > 2 && visitor != null) {
            visitor = visitor.next;
            index--;
        }

        if (visitor == null) {
            System.out.println("Invalid index");
            return;
        }

        navin.next = visitor.next;
        navin.prev = visitor;

        if (visitor.next != null) {
            visitor.next.prev = navin;
        }

        visitor.next = navin;
    }

    // Delete at Beginning
    void deleteAtBeg() {

        if (head == null)
            return;

        head = head.next;

        if (head != null) {
            head.prev = null;
        }
    }

    // Delete at End
    void deleteAtEnd() {

        if (head == null)
            return;

        DLLNode visitor = head;

        while (visitor.next != null) {
            visitor = visitor.next;
        }

        if (visitor.prev == null) {
            head = null;
        } else {
            visitor.prev.next = null;
        }
    }

    // Delete at Middle
    void deleteAtMid(int index) {

        if (head == null || index < 1) {
            System.out.println("Invalid index");
            return;
        }

        DLLNode visit = head;

        while (index > 1 && visit != null) {
            visit = visit.next;
            index--;
        }

        if (visit == null) {
            System.out.println("Invalid index");
            return;
        }

        if (visit.prev != null) {
            visit.prev.next = visit.next;
        } else {
            head = visit.next;
        }

        if (visit.next != null) {
            visit.next.prev = visit.prev;
        }
    }

    // Reverse Doubly Linked List
    void reverse() {

        DLLNode current = head;
        DLLNode magcha = null;
        DLLNode pudcha = null;

        while (current != null) {

            pudcha = current.next;

            current.next = magcha;
            current.prev = pudcha;

            magcha = current;

            current = pudcha;
        }

        head = magcha;
    }

    // Find
    void Find(int data) {

        DLLNode visitor = head;

        int index = 0;

        while (visitor != null) {

            if (visitor.data == data) {
                System.out.println(data + " Found at index " + index);
            }

            visitor = visitor.next;

            index++;
        }
    }

    // Find and Delete
    void FindDelete(int data) {

        DLLNode visitor = head;

        while (visitor != null) {

            if (visitor.data == data) {

                if (visitor.prev == null) {
                    head = visitor.next;
                } else {
                    visitor.prev.next = visitor.next;
                }

                if (visitor.next != null) {
                    visitor.next.prev = visitor.prev;
                }

                System.out.println(data + " Deleted Successfully ");
                return;
            }

            visitor = visitor.next;
        }

        System.out.println(data + " Not Found ");
    }

    // Insert If Not Present
    void InsertIfNotInList(int data) {

        DLLNode visitor = head;

        while (visitor != null) {

            if (visitor.data == data) {
                System.out.println(data + " Already Present ");
                return;
            }

            visitor = visitor.next;
        }

        insertAtEnd(data);
    }

    // Display List
    void displayList() {

        if (head == null)
            return;

        DLLNode visitor = head;

        while (visitor != null) {

            System.out.print(visitor.data + "  ");

            visitor = visitor.next;
        }

        System.out.println();
    }

    // Display List in Reverse
    void displayReverse() {

        if (head == null)
            return;

        DLLNode visitor = head;

        while (visitor.next != null) {
            visitor = visitor.next;
        }

        while (visitor != null) {

            System.out.print(visitor.data + "  ");

            visitor = visitor.prev;
        }

        System.out.println();
    }
}
