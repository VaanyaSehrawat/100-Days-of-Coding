// Q150: Use pointer to struct to modify and display data using -> operator.

/*
Sample Test Cases:
Input 1:
Student pointer modifying values: John 106 91
Output 1:
Modified Data: Name: John | Roll: 106 | Marks: 91

*/


import java.util.Scanner;

public class Q150 {

    static class Student {
        String name;
        int roll;
        int marks;
    }

    // Method accepts Student object reference
    static void modifyStudent(Student s, String name, int roll, int marks) {
        s.name = name;
        s.roll = roll;
        s.marks = marks;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        // Read initial details
        s.name = sc.next();
        s.roll = sc.nextInt();
        s.marks = sc.nextInt();

        // Modify student data
        modifyStudent(s, s.name, s.roll, s.marks);

        // Display modified details
        System.out.println("Modified Data: Name: " + s.name +
                           " | Roll: " + s.roll +
                           " | Marks: " + s.marks);

        sc.close();
    }
}
