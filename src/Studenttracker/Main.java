package Studenttracker;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        while (n <= 0) {
            System.out.println("Invalid input! Enter at least 1 student.");
            System.out.print("Enter number of students: ");
            n = sc.nextInt();
        }
        sc.nextLine();
        student[] students = new student[n];
        for (int i = 0; i < n; i++) {
            students[i] = new student();
            System.out.println("----- STUDENT GRADE TRACKER -----");
            System.out.print("Enter student name: ");
            students[i].name = sc.nextLine();
            System.out.print("Enter roll number: ");
            students[i].rollNumber = sc.nextInt();
            students[i].marks = new int[5];
            for (int j = 0; j < 5; j++) {
                System.out.print("Enter marks for subject " + (j + 1) + ": ");
                int mark = sc.nextInt();
                while (mark < 0 || mark > 100) {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                    System.out.print("Enter marks again: ");
                    mark = sc.nextInt();
                }
                students[i].marks[j] = mark;
            }
            sc.nextLine();
        }
        for (int i = 0; i < n; i++) {
            System.out.println("================================");
            System.out.println("        STUDENT DETAILS");
            System.out.println("================================");
            System.out.println("Name: " + students[i].name);
            System.out.println("Roll Number: " + students[i].rollNumber);
            for (int j = 0; j < 5; j++) {
                System.out.println("Subject " + (j + 1) + ": " + students[i].marks[j]);
            }
            System.out.println("----- STUDENT RESULT -----");
            System.out.println("Student Name: " + students[i].name);
            System.out.println("Roll Number: " + students[i].rollNumber);
            System.out.println("Total Marks: " + students[i].calculateTotal());
            System.out.println("Average: " + students[i].calculateAverage());
            System.out.println("Percentage: " + students[i].calculatePercentage() + "%");
            System.out.println("Grade: " + students[i].calculateGrade());
            System.out.println("Highest Marks: " + students[i].calculateHighestMark());
            System.out.println("Lowest Marks: " + students[i].calculateLowestMark());
        }
        double totalPercentage = 0;
        double highestPercentage = 0;
        double lowestPercentage = 100;
        String topperName = "";
        String lowestName = "";
        for (int i = 0; i < n; i++) {
            double percentage = students[i].calculatePercentage();
            totalPercentage += percentage;
            if (percentage > highestPercentage) {
                highestPercentage = percentage;
                topperName = students[i].name;
            }
            if (percentage < lowestPercentage) {
                lowestPercentage = percentage;
                lowestName = students[i].name;
            }
        }
        System.out.println("----- CLASS PERFORMANCE SUMMARY -----");
        System.out.println("Total Students: " + n);
        System.out.println("Class Average: " + (totalPercentage / n) + "%");
        System.out.println("Topper: " + topperName);
        System.out.println("Highest Percentage: " + highestPercentage + "%");
        System.out.println("Lowest Student: " + lowestName);
        System.out.println("Lowest Percentage: " + lowestPercentage + "%");

        System.out.println("\n========== SUMMARY REPORT ==========");

        System.out.printf("%-15s %-10s %-10s %-10s %-10s%n",
                "Name", "Roll No.", "Total", "Average", "Grade");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-15s %-10d %-10d %-10.2f %-10s%n",
                    students[i].name,
                    students[i].rollNumber,
                    students[i].calculateTotal(),
                    students[i].calculateAverage(),
                    students[i].calculateGrade());
        }
    }
}

