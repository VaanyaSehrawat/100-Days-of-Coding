// Q144: Write a function that accepts a structure as parameter and prints its members.

/*
Sample Test Cases:
Input 1:
Student: Neha 104 92
Output 1:
Name: Neha | Roll: 104 | Marks: 92

*/


import java.util.Scanner;

public class Q144 {

    static class Student {
        String name;
        int roll;
        int marks;
    }

    // Function accepting Student object as parameter
    static void displayStudent(Student s) {
        System.out.println("Name: " + s.name +
                           " | Roll: " + s.roll +
                           " | Marks: " + s.marks);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        s.name = sc.next();
        s.roll = sc.nextInt();
        s.marks = sc.nextInt();

        displayStudent(s);

        sc.close();
    }
}
