
package com.igr.dcll;

import java.util.Scanner;

public class StudentTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDoublyCirularLinkedList list =
                new StudentDoublyCirularLinkedList();

        int choice;

        do {

            System.out.println("\n===== STUDENT DOUBLY CIRCULAR LINKED LIST =====");
            System.out.println("1. Insert At Beginning");
            System.out.println("2. Insert At End");
            System.out.println("3. Insert At Middle");
            System.out.println("4. Delete At Beginning");
            System.out.println("5. Delete At End");
            System.out.println("6. Delete At Middle");
            System.out.println("7. Reverse List");
            System.out.println("8. Find Student");
            System.out.println("9. Find And Delete Student");
            System.out.println("10. Insert If Not Present");
            System.out.println("11. Display List");
            System.out.println("12. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1: {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    Student stud = new Student(id, name);

                    list.insertAtBeg(stud);

                    System.out.println("Student Inserted Successfully!");
                    break;
                }

                case 2: {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    Student stud = new Student(id, name);

                    list.insertAtEnd(stud);

                    System.out.println("Student Inserted Successfully!");
                    break;
                }

                case 3: {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Index: ");
                    int index = sc.nextInt();

                    Student stud = new Student(id, name);

                    list.insertAtMid(stud, index);
                    break;
                }

                case 4: {
                    list.deleteAtBeg();

                    System.out.println("First Student Deleted!");
                    break;
                }

                case 5: {
                    list.deleteAtEnd();

                    System.out.println("Last Student Deleted!");
                    break;
                }

                case 6: {
                    System.out.print("Enter Index: ");
                    int index = sc.nextInt();

                    list.deleteAtMid(index);
                    break;
                }

                case 7: {
                    list.reverse();

                    System.out.println("List Reversed Successfully!");
                    break;
                }

                case 8: {
                    System.out.print("Enter Student ID to Find: ");
                    int id = sc.nextInt();

                    list.Find(id);
                    break;
                }

                case 9: {
                    System.out.print("Enter Student ID to Delete: ");
                    int id = sc.nextInt();

                    list.FindDelete(id);
                    break;
                }

                case 10: {
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    Student stud = new Student(id, name);

                    list.InsertIfNotPresent(stud);
                    break;
                }

                case 11: {
                    System.out.println("\n===== STUDENT LIST =====");

                    list.display();
                    break;
                }

                case 12: {
                    System.out.println("Exiting Program...");
                    break;
                }

                default: {
                    System.out.println("Invalid Choice! Please Try Again.");
                }
            }

        } while(choice != 12);

        sc.close();
    }
}
