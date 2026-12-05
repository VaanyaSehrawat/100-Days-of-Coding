// Q129: A file numbers.txt contains a list of integers separated by spaces. Read all integers, compute their sum and average, and print both.

/*
Sample Test Cases:
Input 1:
File: numbers.txt (Content: 10 20 30 40 50)
Output 1:
Sum = 150
Average = 30.00

*/


import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Q129 {
    public static void main(String[] args) {

        int sum = 0;
        int count = 0;

        try {
            Scanner sc = new Scanner(new File("numbers.txt"));

            while (sc.hasNextInt()) {
                int num = sc.nextInt();

                sum += num;
                count++;
            }

            sc.close();

            if (count > 0) {
                double average = (double) sum / count;

                System.out.println("Sum = " + sum);
                System.out.printf("Average = %.2f", average);
            }
            else {
                System.out.println("File contains no integers.");
            }
        }
        catch (IOException e) {
            System.out.println("Error reading the file.");
        }
    }
}
