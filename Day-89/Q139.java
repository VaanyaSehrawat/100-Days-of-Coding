// Q139: Show that enums store integers by printing assigned values.

/*
Sample Test Cases:
Input 1:
No input
Output 1:
SUCCESS=0, FAILURE=1, TIMEOUT=2

*/


public class Q139 {
    enum Status {
        SUCCESS(0), FAILURE(1), TIMEOUT(2);

        int value;

        Status(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        for (Status status : Status.values()) {
            System.out.print(status + "=" + status.value);

            if (status != Status.TIMEOUT) {
                System.out.print(", ");
            }
        }
    }
}

