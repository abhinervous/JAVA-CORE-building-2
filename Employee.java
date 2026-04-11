import java.util.Scanner;  // Import Scanner for user input

public class Employee {

    // Instance variables (store employee details)
    int employeeId;
    String employeeName;
    double employeeSalary;

    // Constructor to initialize employee details
    Employee(int id, String name, double salary) {
        employeeId = id;          // assign id
        employeeName = name;      // assign name
        employeeSalary = salary;  // assign salary
    }

    // Method to display employee details
    void displayEmployee() {
        System.out.println("Employee id is " + employeeId);
        System.out.println("Employee name is " + employeeName);
        System.out.println("Employee salary is " + employeeSalary);
    }

    public static void main(String[] args) {

        // Create Scanner object for input
        Scanner sc = new Scanner(System.in); 

        // Taking employee id input
        System.out.println("Enter Employee id : ");
        int id = sc.nextInt();

        // Important: clear buffer after nextInt()
        sc.nextLine();  // consumes leftover newline

        // Taking employee name input
        System.out.println("Enter Employee name : ");
        String name = sc.nextLine();  // reads full name

        // Taking employee salary input
        System.out.println("Enter Employee salary : ");
        double salary = sc.nextDouble();

        // Create Employee object using constructor
        Employee e1 = new Employee(id, name, salary);

        // Display employee details
        e1.displayEmployee();

        // Close scanner to avoid resource leak
        sc.close();
    }
}