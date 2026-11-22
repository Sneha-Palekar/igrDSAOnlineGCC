package com.igr.scll;

import java.util.Scanner;

public class SCLLStringTest {

    public static void main(String[] args) {

        SinglyCircularLinkedListUsingString scll = new SinglyCircularLinkedListUsingString();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n------- SINGLY CIRCULAR LINKED LIST OPERATIONS -------");

            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Middle");
            System.out.println("4. Delete at Beginning");
            System.out.println("5. Delete at End");
            System.out.println("6. Delete at Middle");
            System.out.println("7. Reverse List");
            System.out.println("8. Find Data");
            System.out.println("9. Find and Delete Data");
            System.out.println("10. Insert Data Only If Not Present");
            System.out.println("11. Display List");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1: {

                System.out.print("Enter the value to insert: ");

                String value = sc.next();

                scll.insertAtBeg(value);

                break;
            }

            case 2: {

                System.out.print("Enter the value to insert: ");

                String value = sc.next();

                scll.insertAtEnd(value);

                break;
            }

            case 3: {

                System.out.print("Enter the value to insert: ");

                String value = sc.next();

                System.out.print("Enter the index: ");

                int index = sc.nextInt();

                scll.insertAtMid(index, value);

                break;
            }

            case 4:

                scll.deleteAtBeg();

                break;

            case 5:

                scll.deleteAtEnd();

                break;

            case 6: {

                System.out.print("Enter the index to delete: ");

                int index = sc.nextInt();

                scll.deleteAtMid(index);

                break;
            }

            case 7:

                scll.reverse();

                System.out.println("List reversed successfully.");

                break;

            case 8: {

                System.out.print("Enter the data to find: ");

                String data = sc.next();

                scll.Find(data);

                break;
            }

            case 9: {

                System.out.print("Enter the data to find and delete: ");

                String data = sc.next();

                scll.FindDelete(data);

                break;
            }

            case 10: {

                System.out.print("Enter the value to insert if not present: ");

                String data = sc.next();

                scll.InsertIfNotInList(data);

                break;
            }

            case 11:

                scll.displayList();

                break;

            case 0:

                System.out.println("Exiting program....");

                break;

            default:

                System.out.println("Invalid choice! Please enter a number between 0 and 11.");

                break;
            }

        } while (choice != 0);

        sc.close();
    }
}
