// Q148: Take two structs as input and check if they are identical.

/*
Sample Test Cases:
Input 1:
Student1: Asha 101 90
Student2: Asha 101 90
Output 1:
Same

*/


import java.util.Scanner;

public class Q148 {

    static class Student {
        String name;
        int roll;
        int marks;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        Student s2 = new Student();

        // Read first student
        s1.name = sc.next();
        s1.roll = sc.nextInt();
        s1.marks = sc.nextInt();

        // Read second student
        s2.name = sc.next();
        s2.roll = sc.nextInt();
        s2.marks = sc.nextInt();

        // Compare both students
        if (s1.name.equals(s2.name) &&
            s1.roll == s2.roll &&
            s1.marks == s2.marks) {

            System.out.println("Same");
        } else {
            System.out.println("Different");
        }

        sc.close();
    }
}
