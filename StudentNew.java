// Program to demonstrate constructor usage in Java
// and initializing object properties using 'this' keyword

public class StudentNew {
    
    // Instance variables (properties of object)
    int rollno;
    String name;

    // Parameterized constructor
    // Used to initialize object values at the time of creation
    StudentNew(int rollno, String name) {
        this.rollno = rollno;   // 'this' refers to current object
        this.name = name;
    }

    // Method to display student details
    void display() {
        System.out.println("Roll No: " + rollno + ", Name: " + name);
    }

    // Method to update student name (extra functionality)
    void updateName(String newName) {
        this.name = newName;
    }

    // Main method - entry point of program
    public static void main(String[] args) {

        // Creating objects using constructor
        StudentNew s1 = new StudentNew(40, "ABHI");
        StudentNew s2 = new StudentNew(60, "AMAR");

        // Display initial details
        System.out.println("Initial Student Details:");
        s1.display();
        s2.display();

        System.out.println("--------------------------");

        // Updating name of first student
        s1.updateName("ABHINAV");

        // Display updated details
        System.out.println("After Updating Name:");
        s1.display();
        s2.display();
    }
}