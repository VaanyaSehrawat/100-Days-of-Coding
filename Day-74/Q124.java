// Q124: Take two filenames from the user – a source file and a destination file. Copy all the content from the source file to the destination file using fgetc() and fputc().

/*
Sample Test Cases:
Input 1:
Source File: source.txt (Content: Learning C File Handling)
Output 1:
File copied successfully to destination.txt

*/


import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Q124 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter source filename: ");
        String source = sc.nextLine();

        System.out.print("Enter destination filename: ");
        String destination = sc.nextLine();

        try {
            FileInputStream input = new FileInputStream(source);
            FileOutputStream output = new FileOutputStream(destination);

            int ch;

            while ((ch = input.read()) != -1) {
                output.write(ch);
            }

            input.close();
            output.close();

            System.out.println("File copied successfully to " + destination);
        }
        catch (IOException e) {
            System.out.println("Error copying the file.");
        }

        sc.close();
    }
}
