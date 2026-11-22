package com.igr.dll;

import java.util.Scanner;

public class DLLTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DoublyLinkedList list = new DoublyLinkedList();

        int choice;

        do {

            System.out.println("\n----- Doubly Linked List -----");
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Middle");
            System.out.println("4. Delete at Beginning");
            System.out.println("5. Delete at End");
            System.out.println("6. Delete at Middle");
            System.out.println("7. Reverse List");
            System.out.println("8. Find Element");
            System.out.println("9. Find and Delete");
            System.out.println("10. Insert If Not Present");
            System.out.println("11. Display List");
            System.out.println("12. Display Reverse");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                case 10:

                    System.out.print("Enter data: ");
                    int data = sc.nextInt();

                    if (choice == 1) {
                        list.insertAtBeg(data);
                    } else if (choice == 2) {
                        list.insertAtEnd(data);
                    } else if (choice == 3) {
                        System.out.print("Enter index: ");
                        int index = sc.nextInt();
                        list.insertAtMid(index, data);
                    } else {
                        list.InsertIfNotInList(data);
                    }

                    break;

                case 4:
                    list.deleteAtBeg();
                    break;

                case 5:
                    list.deleteAtEnd();
                    break;

                case 6:
                    System.out.print("Enter index: ");
                    int deleteIndex = sc.nextInt();
                    list.deleteAtMid(deleteIndex);
                    break;

                case 7:
                    list.reverse();
                    System.out.println("List reversed successfully");
                    break;

                case 8:
                    System.out.print("Enter data to find: ");
                    int searchData = sc.nextInt();
                    list.Find(searchData);
                    break;

                case 9:
                    System.out.print("Enter data to delete: ");
                    int deleteData = sc.nextInt();
                    list.FindDelete(deleteData);
                    break;

                case 11:
                    list.displayList();
                    break;

                case 12:
                    list.displayReverse();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }
}
