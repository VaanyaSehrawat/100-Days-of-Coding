// Q136: Use enum to represent menu choices (ADD, SUBTRACT, MULTIPLY) and perform operations using switch.

/*
Sample Test Cases:
Input 1:
ADD 10 20
Output 1:
30

*/


import java.util.Scanner;

public class Q136 {

    enum Operation {
        ADD, SUBTRACT, MULTIPLY
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.next().toUpperCase();
        int a = sc.nextInt();
        int b = sc.nextInt();

        Operation choice = Operation.valueOf(input);

        switch (choice) {
            case ADD:
                System.out.println(a + b);
                break;

            case SUBTRACT:
                System.out.println(a - b);
                break;

            case MULTIPLY:
                System.out.println(a * b);
                break;
        }

        sc.close();
    }
}
