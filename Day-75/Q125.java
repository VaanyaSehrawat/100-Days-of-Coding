// Q125: Open an existing file in append mode and allow the user to enter a new line of text. Append the text at the end without overwriting existing content.

/*
Sample Test Cases:
Input 1:
Existing File: data.txt (Content before execution: Hello world)
User Input: This is appended text.
Output 1:
File updated successfully with appended text.

*/


import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Q125 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text to append: ");
        String text = sc.nextLine();

        try {
            FileWriter fw = new FileWriter("data.txt", true);

            fw.write("\n" + text);

            fw.close();

            System.out.println("File updated successfully with appended text.");
        }
        catch (IOException e) {
            System.out.println("Error updating the file.");
        }

        sc.close();
    }
}

