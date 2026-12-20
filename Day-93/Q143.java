// Q143: Find and print the student with the highest marks.

/*
Sample Test Cases:
Input 1:
3 students: Ravi 101 95, Sita 102 85, Aman 103 88
Output 1:
Topper: Ravi (Marks: 95)

*/


import java.util.Scanner;

public class Q143 {

    static class Student {
        String name;
        int roll;
        int marks;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student[] students = new Student[3];

        // Read student details
        for (int i = 0; i < 3; i++) {
            students[i] = new Student();

            students[i].name = sc.next();
            students[i].roll = sc.nextInt();
            students[i].marks = sc.nextInt();
        }

        // Assume first student is the topper
        Student topper = students[0];

        // Compare marks
        for (int i = 1; i < 3; i++) {
            if (students[i].marks > topper.marks) {
                topper = students[i];
            }
        }

        System.out.println("Topper: " + topper.name +
                           " (Marks: " + topper.marks + ")");

        sc.close();
    }
}
