import java.util.Scanner;  // Import Scanner class for user input

public class Meth {

    // Method to perform multiplication
    public static int multiplication(int a, int b) {
        return a * b;   // returns product of a and b
    }

    // Method to perform subtraction
    public static int subtraction(int a, int b) {
        return a - b;   // returns difference of a and b
    }

    // Method to perform addition
    public static int addition(int a, int b) {
        return a + b;   // returns sum of a and b
    }

    // Method to perform division
    public static int division(int a, int b) {
        // Check for division by zero to avoid runtime error
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed!");
            return 0;
        }
        return a / b;   // returns quotient
    }

    // Main method (execution starts here)
    public static void main(String[] args) {

        // Create Scanner object to take input from user
        Scanner sc = new Scanner(System.in);

        // Taking input values from user
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        // Calling methods and printing results
        System.out.println("Addition is : " + addition(a, b));
        System.out.println("Subtraction is : " + subtraction(a, b));
        System.out.println("Multiplication is : " + multiplication(a, b));
        System.out.println("Division is : " + division(a, b));

        // Close scanner to prevent memory leak
        sc.close();
    }
}
