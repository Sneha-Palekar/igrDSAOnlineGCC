package com.igr.dll;

public class DoublyLinkedListUsingString {

    DLLNode head;

    void insertAtBeg(String strData) {
        DLLNode naya = new DLLNode();
        naya.strData = strData;

        if (head == null) {
            head = naya;
            return;
        }

        naya.next = head;
        head.prev = naya;
        head = naya;
    }

    void insertAtEnd(String strData) {
        DLLNode navin = new DLLNode();
        navin.strData = strData;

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

    void insertAtMid(int index, String strData) {
        if (index < 1) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 1) {
            insertAtBeg(strData);
            return;
        }

        DLLNode visitor = head;

        if (visitor == null) {
            System.out.println("Invalid index");
            return;
        }

        while (index > 2 && visitor.next != null) {
            visitor = visitor.next;
            index--;
        }

        if (index > 2) {
            System.out.println("Invalid index");
            return;
        }

        DLLNode navin = new DLLNode();
        navin.strData = strData;

        navin.next = visitor.next;
        navin.prev = visitor;

        if (visitor.next != null) {
            visitor.next.prev = navin;
        }

        visitor.next = navin;
    }

    void deleteAtBeg() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        head = head.next;
        head.prev = null;
    }

    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        DLLNode visitor = head;

        while (visitor.next != null) {
            visitor = visitor.next;
        }

        visitor.prev.next = null;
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

        DLLNode visitor = head;

        while (index > 1 && visitor != null) {
            visitor = visitor.next;
            index--;
        }

        if (visitor == null) {
            System.out.println("Invalid index");
            return;
        }

        visitor.prev.next = visitor.next;

        if (visitor.next != null) {
            visitor.next.prev = visitor.prev;
        }
    }

    void reverse() {
        if (head == null || head.next == null) {
            return;
        }

        DLLNode current = head;
        DLLNode temp = null;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            current = current.prev;
        }

        if (temp != null) {
            head = temp.prev;
        }
    }

    void Find(String strData) {
        DLLNode visitor = head;
        int index = 1;

        while (visitor != null) {
            if (visitor.strData.equals(strData)) {
                System.out.println(strData + " Found at index " + index);
            }
            visitor = visitor.next;
            index++;
        }
    }

    void FindDelete(String strData) {
        DLLNode visitor = head;

        while (visitor != null) {
            if (visitor.strData.equals(strData)) {

                if (visitor.prev == null) {
                    deleteAtBeg();
                } else if (visitor.next == null) {
                    deleteAtEnd();
                } else {
                    visitor.prev.next = visitor.next;
                    visitor.next.prev = visitor.prev;
                }

                System.out.println(strData + " Deleted Successfully");
                return;
            }

            visitor = visitor.next;
        }

        System.out.println(strData + " Not Found");
    }

    void InsertIfNotInList(String strData) {
        DLLNode visitor = head;

        while (visitor != null) {
            if (visitor.strData.equals(strData)) {
                System.out.println(strData + " Already Present");
                return;
            }

            visitor = visitor.next;
        }

        insertAtEnd(strData);
    }

    void displayList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        DLLNode visitor = head;

        while (visitor != null) {
            System.out.print(visitor.strData + "  ");
            visitor = visitor.next;
        }

        System.out.println();
    }
}
