package com.igr.scll;

public class SinglyCircularLinkedListUsingString {

    SCLLNode head;

    void insertAtBeg(String strData) {

        SCLLNode naya = new SCLLNode();
        naya.strData = strData;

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

    void insertAtEnd(String strData) {

        SCLLNode navin = new SCLLNode();
        navin.strData = strData;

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

    void insertAtMid(int index, String strData) {

        if (index < 1) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 1) {
            insertAtBeg(strData);
            return;
        }

        if (head == null) {
            System.out.println("Invalid index");
            return;
        }

        SCLLNode navin = new SCLLNode();
        navin.strData = strData;

        SCLLNode visitor = head;

        while (index > 2 && visitor.next != head) {
            visitor = visitor.next;
            index--;
        }

        if (index > 2) {
            System.out.println("Invalid index");
            return;
        }

        navin.next = visitor.next;
        visitor.next = navin;
    }

    void deleteAtBeg() {

        if (head == null)
            return;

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

    void deleteAtEnd() {

        if (head == null)
            return;

        if (head.next == head) {
            head = null;
            return;
        }

        SCLLNode visitor = head;

        while (visitor.next.next != head) {
            visitor = visitor.next;
        }

        visitor.next = head;
    }

    void deleteAtMid(int index) {

        if (head == null || index < 1) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 1) {
            deleteAtBeg();
            return;
        }

        SCLLNode visit = head;

        while (index > 2 && visit.next != head) {
            visit = visit.next;
            index--;
        }

        if (index > 2 || visit.next == head) {
            System.out.println("Invalid index");
            return;
        }

        visit.next = visit.next.next;
    }

    void reverse() {

        if (head == null || head.next == head)
            return;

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

    void Find(String strData) {

        if (head == null)
            return;

        SCLLNode visitor = head;
        int index = 0;

        do {
            if (visitor.strData.equals(strData)) {
                System.out.println(strData + " Found at index " + index);
            }

            visitor = visitor.next;
            index++;

        } while (visitor != head);
    }

    void FindDelete(String strData) {

        if (head == null) {
            System.out.println(strData + " Not Found ");
            return;
        }

        SCLLNode visitor = head;
        SCLLNode prev = null;

        do {
            if (visitor.strData.equals(strData)) {

                if (prev == null) {
                    deleteAtBeg();
                } else {
                    prev.next = visitor.next;
                }

                System.out.println(strData + " Deleted Successfully ");
                return;
            }

            prev = visitor;
            visitor = visitor.next;

        } while (visitor != head);

        System.out.println(strData + " Not Found ");
    }

    void InsertIfNotInList(String strData) {

        if (head != null) {

            SCLLNode visitor = head;

            do {
                if (visitor.strData.equals(strData)) {
                    System.out.println(strData + " Already Present ");
                    return;
                }

                visitor = visitor.next;

            } while (visitor != head);
        }

        insertAtEnd(strData);
    }

    void displayList() {

        if (head == null)
            return;

        SCLLNode visitor = head;

        do {
            System.out.print(visitor.strData + "  ");
            visitor = visitor.next;

        } while (visitor != head);

        System.out.println();
    }
}