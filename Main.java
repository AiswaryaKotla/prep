
import java.util.Scanner;

// Abstract parent class
abstract class Employee {

    String name;

    // Normal method
    void displayName() {
        System.out.println("Employee Name: " + name);
    }

    // Abstract method
    abstract void calculateSalary();
}

// Child class 1
class FullTimeEmployee extends Employee {

    double monthlySalary = 40000;

    void calculateSalary() {
        System.out.println("Monthly Salary: " + monthlySalary);
    }
}

// Child class 2
class PartTimeEmployee extends Employee {

    int hours = 100;
    double rate = 200;

    void calculateSalary() {
        double salary = hours * rate;
        System.out.println("Part-time Salary: " + salary);
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        FullTimeEmployee f = new FullTimeEmployee();

        f.name = "Aishu";

        f.displayName();
        f.calculateSalary();

        System.out.println();

        PartTimeEmployee p = new PartTimeEmployee();

        p.name = "Rahul";

        p.displayName();
        p.calculateSalary();
    }
}
