// Q141: Define a structure Student with name, roll_no, and marks, then read and print one student's data.

/*
Sample Test Cases:
Input 1:
Name: Asha
Roll: 101
Marks: 90
Output 1:
Name: Asha | Roll: 101 | Marks: 90

*/


import java.util.Scanner;

public class Q141 {

    static class Student {
        String name;
        int roll_no;
        int marks;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.print("Name: ");
        s.name = sc.nextLine();

        System.out.print("Roll: ");
        s.roll_no = sc.nextInt();

        System.out.print("Marks: ");
        s.marks = sc.nextInt();

        System.out.println("Name: " + s.name +
                           " | Roll: " + s.roll_no +
                           " | Marks: " + s.marks);

        sc.close();
    }
}
