// Q130: Store multiple student records (name, roll number, marks) into a file using fprintf(). Then read them using fscanf() and display each record.

/*
Sample Test Cases:
Input 1:
Student 1 → Name: Asha, Roll: 101, Marks: 85; Student 2 → Name: Ravi, Roll: 102, Marks: 92
Output 1:
Name: Asha | Roll: 101 | Marks: 85
Name: Ravi | Roll: 102 | Marks: 92

*/



import java.util.Scanner;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;

public class Q130 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        try {
            FileWriter fw = new FileWriter("students.txt");

            for (int i = 1; i <= n; i++) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter roll number: ");
                int roll = sc.nextInt();

                System.out.print("Enter marks: ");
                int marks = sc.nextInt();
                sc.nextLine();

                fw.write(name + " " + roll + " " + marks + "\n");
            }

            fw.close();

            Scanner fileReader = new Scanner(new File("students.txt"));

            while (fileReader.hasNext()) {
                String name = fileReader.next();
                int roll = fileReader.nextInt();
                int marks = fileReader.nextInt();

                System.out.println("Name: " + name +
                    " | Roll: " + roll +
                    " | Marks: " + marks);
            }

            fileReader.close();
        }
        catch (IOException e) {
            System.out.println("Error handling the file.");
        }

        sc.close();
    }
}
