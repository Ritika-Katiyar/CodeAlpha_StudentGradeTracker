
package Studenttracker;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        student s1 = new student();

        System.out.println("===== STUDENT GRADE TRACKER =====");

        System.out.print("Enter student name: ");
        s1.name = sc.nextLine();

        System.out.print("Enter roll number: ");
        s1.rollNumber = sc.nextInt();

        s1.marks = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            s1.marks[i] = sc.nextInt();
        }

        System.out.println("\n===== STUDENT DETAILS =====");

        System.out.println("Name: " + s1.name);
        System.out.println("Roll Number: " + s1.rollNumber);

        for (int i = 0; i < 5; i++) {
            System.out.println("Subject " + (i + 1) + ": " + s1.marks[i]);
        }

        sc.close();
    }
}
