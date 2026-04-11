// Program to demonstrate use of arrays and loop in Java

public class EasyStudent {

    public static void main(String[] args) {

        // Declare and initialize an array with marks of 5 students
        int marks[] = {80, 90, 60, 70, 50};

        // Loop through the array using 'for' loop
        // marks.length gives the total number of elements in array
        for (int i = 0; i < marks.length; i++) {

            // Print student number (i+1 because index starts from 0)
            // Print corresponding marks stored at index i
            System.out.println("Student " + (i + 1) + " marks : " + marks[i]);
        }
    }
}