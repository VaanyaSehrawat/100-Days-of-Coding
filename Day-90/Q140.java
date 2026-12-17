// Q140: Define a struct with enum Gender and print person's gender.

/*
Sample Test Cases:
Input 1:
Gender=MALE
Output 1:
Male

*/


import java.util.Scanner;

public class Q140 {

    enum Gender {
        MALE, FEMALE, OTHER
    }

    static class Person {
        Gender gender;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Person person = new Person();

        String input = sc.nextLine();
        String value = input.split("=")[1].trim();

        person.gender = Gender.valueOf(value.toUpperCase());

        String result = person.gender.toString().toLowerCase();
        result = Character.toUpperCase(result.charAt(0)) + result.substring(1);

        System.out.println(result);

        sc.close();
    }
}
