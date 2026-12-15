// Q138: Print all enum names and integer values using a loop.

/*
Sample Test Cases:
Input 1:
No input
Output 1:
RED=0
YELLOW=1
GREEN=2

*/


public class Q138 {
    enum Color {
        RED, YELLOW, GREEN
    }

    public static void main(String[] args) {
        for (Color color : Color.values()) {
            System.out.println(color + "=" + color.ordinal());
        }
    }
}
