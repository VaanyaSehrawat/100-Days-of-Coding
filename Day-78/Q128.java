// Q128: Read a text file and count how many vowels and consonants are in the file. Ignore digits and special characters.

/*
Sample Test Cases:
Input 1:
File: text.txt (Content: Welcome to C language)
Output 1:
Vowels: 8
Consonants: 10

*/


import java.io.FileReader;
import java.io.IOException;

public class Q128 {
    public static void main(String[] args) {

        int vowels = 0;
        int consonants = 0;

        try {
            FileReader fr = new FileReader("text.txt");

            int ch;

            while ((ch = fr.read()) != -1) {
                char c = Character.toLowerCase((char) ch);

                if (c >= 'a' && c <= 'z') {

                    if (c == 'a' || c == 'e' || c == 'i' ||
                        c == 'o' || c == 'u') {
                        vowels++;
                    } 
                    else {
                        consonants++;
                    }
                }
            }

            fr.close();

            System.out.println("Vowels: " + vowels);
            System.out.println("Consonants: " + consonants);
        }
        catch (IOException e) {
            System.out.println("Error reading the file.");
        }
    }
}
