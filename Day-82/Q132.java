// Q132: Define an enum for traffic lights (RED, YELLOW, GREEN) and print 'Stop', 'Wait', or 'Go' based on its value.

/*
Sample Test Cases:
Input 1:
GREEN
Output 1:
Go

*/


import java.util.Scanner;

public class Q132 {

    enum TrafficLight {
        RED, YELLOW, GREEN
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine().toUpperCase();

        TrafficLight light = TrafficLight.valueOf(input);

        switch (light) {
            case RED:
                System.out.println("Stop");
                break;

            case YELLOW:
                System.out.println("Wait");
                break;

            case GREEN:
                System.out.println("Go");
                break;
        }

        sc.close();
    }
}
