public class EmployeeThisDemo {
 //instance variables
    int empid;
    String empname;

//Constructor with some variable names as instance variables
EmployeeThisDemo(int empid,String empname) {

//Use 'this' to refer to a current object variables
    this.empid = empid;
    this.empname = empname;
}
//Display method
void display() {
    System.out.println("Emplyee id : " + empid);
    System.out.println("Emplyee name : " + empname);


}
    public static void main(String[] args) {
        //Creating an object for showing the employee id ad name
        EmployeeThisDemo e1 = new EmployeeThisDemo(201,"Harsh"); 
        e1.display();
        
    }
}
