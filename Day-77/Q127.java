// Q127: Write a program that reads text from input.txt, converts all lowercase letters to uppercase, and writes the result to output.txt.

/*
Sample Test Cases:
Input 1:
Input File (input.txt): Hello World\nC programming
Output 1:
Output File (output.txt): HELLO WORLD\nC PROGRAMMING

*/


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Q127 {
    public static void main(String[] args) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("input.txt"));
            FileWriter fw = new FileWriter("output.txt");

            String line;

            while ((line = br.readLine()) != null) {
                fw.write(line.toUpperCase());
                fw.write("\n");
            }

            br.close();
            fw.close();

            System.out.println("File converted successfully!");
        }
        catch (IOException e) {
            System.out.println("Error processing the file.");
        }
    }
}
