package com.igr.scll;

import java.util.Scanner;

public class EmployeeTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeSinglyCircularLinkedList list = new EmployeeSinglyCircularLinkedList();

        int choice;

        do {
            System.out.println("\n----- Employee Circular Linked List -----");
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Insert at Position");
            System.out.println("4. Delete at Beginning");
            System.out.println("5. Delete at End");
            System.out.println("6. Delete at Position");
            System.out.println("7. Reverse List");
            System.out.println("8. Find Employee");
            System.out.println("9. Find and Delete Employee");
            System.out.println("10. Insert If Not Already Present");
            System.out.println("11. Display List");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                case 10:

                    System.out.print("Enter Employee ID: ");
                    int empId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String empName = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(empId, empName, department, salary);

                    if (choice == 1) {
                        list.insertAtBeg(emp);
                    } else if (choice == 2) {
                        list.insertAtEnd(emp);
                    } else if (choice == 3) {
                        System.out.print("Enter Position: ");
                        int index = sc.nextInt();
                        list.insertAtMid(index, emp);
                    } else {
                        list.InsertIfNotInList(emp);
                    }

                    break;

                case 4:
                    list.deleteAtBeg();
                    break;

                case 5:
                    list.deleteAtEnd();
                    break;

                case 6:
                    System.out.print("Enter Position: ");
                    int deleteIndex = sc.nextInt();
                    list.deleteAtMid(deleteIndex);
                    break;

                case 7:
                    list.reverse();
                    System.out.println("List reversed successfully");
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