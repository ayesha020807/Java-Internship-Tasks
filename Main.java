import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double m1, m2, m3, average;
    String grade;

    Student(String name, double m1, double m2, double m3) {
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;

        average = (m1 + m2 + m3) / 3.0;

        if (average >= 90)
            grade = "A";
        else if (average >= 80)
            grade = "B";
        else if (average >= 70)
            grade = "C";
        else if (average >= 60)
            grade = "D";
        else
            grade = "F";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("================================");
        System.out.println("     STUDENT GRADE TRACKER");
        System.out.println("================================");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Invalid number of students!");
            sc.close();
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            double m1, m2, m3;

            do {
                System.out.print("Enter mark 1 (0-100): ");
                m1 = sc.nextDouble();
            } while (m1 < 0 || m1 > 100);

            do {
                System.out.print("Enter mark 2 (0-100): ");
                m2 = sc.nextDouble();
            } while (m2 < 0 || m2 > 100);

            do {
                System.out.print("Enter mark 3 (0-100): ");
                m3 = sc.nextDouble();
            } while (m3 < 0 || m3 > 100);

            sc.nextLine();

            students.add(new Student(name, m1, m2, m3));
        }

        double total = 0;
        double highest = students.get(0).average;
        double lowest = students.get(0).average;

        System.out.println("\n================================");
        System.out.println("       STUDENT GRADE REPORT");
        System.out.println("================================");

        for (Student s : students) {
            System.out.println("\nName: " + s.name);
            System.out.printf("Average: %.2f%n", s.average);
            System.out.println("Grade: " + s.grade);

            total += s.average;
            highest = Math.max(highest, s.average);
            lowest = Math.min(lowest, s.average);
        }

        System.out.println("\n================================");
        System.out.printf("Class Average: %.2f%n", total / n);
        System.out.printf("Highest Average: %.2f%n", highest);
        System.out.printf("Lowest Average: %.2f%n", lowest);
        System.out.println("================================");

        sc.close();
    }
}