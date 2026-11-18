package com.igr.sll;

import java.util.Scanner;

public class EmployeeTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeLinkedList list = new EmployeeLinkedList();

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE LINKED LIST =====");
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Position");
            System.out.println("4. Delete at Beginning");
            System.out.println("5. Delete at End");
            System.out.println("6. Delete at Position");
            System.out.println("7. Reverse List");
            System.out.println("8. Find Employee");
            System.out.println("9. Find and Delete Employee");
            System.out.println("10. Insert Employee if Not Present");
            System.out.println("11. Display List");
            System.out.println("12. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                case 10:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee data = new Employee(id, name, department, salary);

                    if (choice == 1) {
                        list.insertAtBeg(data);
                    } else if (choice == 2) {
                        list.insertAtEnd(data);
                    } else if (choice == 3) {

                        System.out.print("Enter position: ");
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

                    System.out.print("Enter position to delete: ");
                    int position = sc.nextInt();

                    list.deleteAtMid(position);
                    break;

                case 7:

                    list.reverse();
                    System.out.println("Employee list reversed.");
                    break;

                case 8:

                    System.out.print("Enter Employee ID to find: ");
                    int searchId = sc.nextInt();

                    list.Find(searchId);
                    break;

                case 9:

                    System.out.print("Enter Employee ID to delete: ");
                    int deleteId = sc.nextInt();

                    list.FindDelete(deleteId);
                    break;

                case 11:

                    list.displayList();
                    break;

                case 12:

                    System.out.println("Exiting Employee Linked List.");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 12);

        sc.close();
    }
}