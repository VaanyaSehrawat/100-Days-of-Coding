// Q149: Use malloc() to allocate structure memory dynamically and print details.

/*
Sample Test Cases:
Input 1:
Student allocated dynamically with details: Tina 105 88
Output 1:
Name: Tina | Roll: 105 | Marks: 88

*/


import java.util.Scanner;

public class Q149 {

    static class Student {
        String name;
        int roll;
        int marks;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Dynamically create Student object
        Student s = new Student();

        // Read student details
        s.name = sc.next();
        s.roll = sc.nextInt();
        s.marks = sc.nextInt();

        // Display student details
        System.out.println("Name: " + s.name +
                           " | Roll: " + s.roll +
                           " | Marks: " + s.marks);

        sc.close();
    }
}
