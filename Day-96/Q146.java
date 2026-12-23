// Q146: Create Employee structure with nested Date structure for joining date and print details.

/*
Sample Test Cases:
Input 1:
Employee: Raj | ID: 11 | Joining Date: 12 05 2020
Output 1:
Name: Raj | ID: 11 | Joining Date: 12/05/2020

*/


import java.util.Scanner;

public class Q146 {

    static class Date {
        int day;
        int month;
        int year;
    }

    static class Employee {
        String name;
        int id;
        Date joiningDate;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee emp = new Employee();
        emp.joiningDate = new Date();

        emp.name = sc.next();
        emp.id = sc.nextInt();

        emp.joiningDate.day = sc.nextInt();
        emp.joiningDate.month = sc.nextInt();
        emp.joiningDate.year = sc.nextInt();

        System.out.println("Name: " + emp.name +
                           " | ID: " + emp.id +
                           " | Joining Date: " +
                           String.format("%02d/%02d/%04d",
                           emp.joiningDate.day,
                           emp.joiningDate.month,
                           emp.joiningDate.year));

        sc.close();
    }
}
