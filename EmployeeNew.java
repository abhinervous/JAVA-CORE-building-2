// Program to demonstrate use of static variable in Java

public class EmployeeNew {
   
    // Instance variable (different for each object)
    int empid;

    // Static variable (common for all objects)
    static String company = "Delloite";

    // Constructor to initialize employee ID
    EmployeeNew(int id) {
        empid = id;   // assigning value to instance variable
    }

    // Method to display employee details
    void display() {
        System.out.println("Employee ID : " + empid);
        System.out.println("Company name : " + company);
    }

    public static void main(String[] args) {

        // Creating objects of EmployeeNew class
        EmployeeNew e1 = new EmployeeNew(7);
        EmployeeNew e2 = new EmployeeNew(6);

        // Calling display method for each object
        e1.display();
        e2.display();

        // Demonstrating that static variable is shared
        System.out.println("---- Changing company name ----");

        // Change static variable using one object
        e1.company = "Infosys";

        // Both objects reflect the change
        e1.display();
        e2.display();
    }
}