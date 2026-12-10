// Q134: Define an enum with SUCCESS, FAILURE, and TIMEOUT, and print messages accordingly.

/*
Sample Test Cases:
Input 1:
FAILURE
Output 1:
Operation failed

*/


import java.util.Scanner;

public class Q134 {

    enum Status {
        SUCCESS, FAILURE, TIMEOUT
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine().toUpperCase();

        Status status = Status.valueOf(input);

        switch (status) {
            case SUCCESS:
                System.out.println("Operation successful");
                break;

            case FAILURE:
                System.out.println("Operation failed");
                break;

            case TIMEOUT:
                System.out.println("Operation timed out");
                break;
        }

        sc.close();
    }
}

