package Studenttracker;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        student s1 = new student();
        System.out.println("----- STUDENT GRADE TRACKER -----");
        System.out.print("Enter student name: ");
        s1.name = sc.nextLine();
        System.out.print("Enter roll number: ");
        s1.rollNumber = sc.nextInt();
        s1.marks = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            int mark = sc.nextInt();
            while (mark < 0 || mark > 100) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
                System.out.print("Enter marks again: ");
                mark = sc.nextInt();
            }
            s1.marks[i] = mark;
        }
        System.out.println("----- STUDENT DETAILS -----");
        System.out.println("Name: " + s1.name);
        System.out.println("Roll Number: " + s1.rollNumber);
        for (int i = 0; i < 5; i++) {
            System.out.println("Subject " + (i + 1) + ": " + s1.marks[i]);
        }
        sc.close();
        System.out.println("----- STUDENT RESULT -----");
        System.out.println("Student Name: " + s1.name);
        System.out.println("Roll Number: " + s1.rollNumber);
        System.out.println("Total Marks: " + s1.calculateTotal());
        System.out.println("Average: " + s1.calculateAverage());
        System.out.println("Percentage: " + s1.calculatePercentage() + "%");
        System.out.println("Grade: " + s1.calculateGrade());
        System.out.println("Highest Marks: " + s1.calculateHighestMark());
        System.out.println("Lowest Marks: " + s1.calculateLowestMark());
    }
}