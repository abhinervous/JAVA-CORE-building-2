import java.util.Scanner;  // Import Scanner class for user input

public class Student {
    public static void main(String[] args) {

        // Create Scanner object to take input from user
        Scanner sc = new Scanner(System.in);

        // n = number of students, m = number of subjects
        int n = 10, m = 5;

        // Array to store names of students
        String names[] = new String[n];

        // 2D array to store marks of students
        // rows = students, columns = subjects
        int marks[][] = new int[n][m];

        // Taking input of student names
        System.out.println("Enter student names:");
        for (int i = 0; i < n; i++) {
            names[i] = sc.nextLine();  // Read full name (including spaces)
        }

        // Taking input of marks
        System.out.println("Enter marks:");
        for (int i = 0; i < n; i++) {
            System.out.println("Marks for " + names[i] + ":");

            // Loop for each subject
            for (int j = 0; j < m; j++) {
                marks[i][j] = sc.nextInt();  // Input marks
            }
        }

        // Displaying student names with their marks
        System.out.println("\nStudent Marks:");

        for (int i = 0; i < n; i++) {
            System.out.print(names[i] + ": ");

            // Print marks of each subject
            for (int j = 0; j < m; j++) {
                System.out.print(marks[i][j] + " ");
            }

            System.out.println();  // Move to next line for next student
        }

        // Close scanner to prevent memory leak
        sc.close();
    }
}