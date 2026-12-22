// Q145: Return a structure containing top student's details from a function.

/*
Sample Test Cases:
Input 1:
3 students: Riya 101 89, Karan 102 96, Meena 103 92
Output 1:
Top Student: Karan | Roll: 102 | Marks: 96

*/


import java.util.Scanner;

public class Q145 {

    static class Student {
        String name;
        int roll;
        int marks;
    }

    // Function that returns the topper Student object
    static Student findTopper(Student[] students) {
        Student topper = students[0];

        for (int i = 1; i < students.length; i++) {
            if (students[i].marks > topper.marks) {
                topper = students[i];
            }
        }

        return topper;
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

        // Receive the returned topper object
        Student top = findTopper(students);

        System.out.println("Top Student: " + top.name +
                           " | Roll: " + top.roll +
                           " | Marks: " + top.marks);

        sc.close();
    }
}
