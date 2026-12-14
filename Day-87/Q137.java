// Q137: Create an enum for user roles (ADMIN, USER, GUEST) and display messages based on role.

/*
Sample Test Cases:
Input 1:
GUEST
Output 1:
Welcome Guest!

*/


import java.util.Scanner;

public class Q137 {
    enum Role {
        ADMIN, USER, GUEST
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.next().toUpperCase();
        Role role = Role.valueOf(input);

        switch (role) {
            case ADMIN:
                System.out.println("Welcome Admin!");
                break;

            case USER:
                System.out.println("Welcome User!");
                break;

            case GUEST:
                System.out.println("Welcome Guest!");
                break;
        }

        sc.close();
    }
}
