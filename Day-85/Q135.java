// Q135: Assign explicit values starting from 10 and print them.

/*
Sample Test Cases:
Input 1:
No input
Output 1:
A=10
B=11
C=12

*/


public class Q135 {

    enum Letters {
        A(10), B(11), C(12);

        int value;

        Letters(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {

        for (Letters letter : Letters.values()) {
            System.out.println(letter + "=" + letter.value);
        }
    }
}
