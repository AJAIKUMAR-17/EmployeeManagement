
package org.example;

// Interface
interface Workable {
    void doWork();
}

// Parent class
class Employee implements Workable {
    // Encapsulation: private data
    private String name;
    private double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getter
    public String getName() {
        return name;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public double calculateSalary() {
        return salary;
    }

    // Interface method
    public void doWork() {
        System.out.println(name + " is working.");
    }
}

// Child class 1: Inheritance
class FullTimeEmployee extends Employee {

    FullTimeEmployee(String name, double salary) {
        super(name, salary);
    }

    // Polymorphism: method overriding
    @Override
    public double calculateSalary() {
        return super.calculateSalary() + 5000;
    }
}

// Child class 2: Inheritance
class PartTimeEmployee extends Employee {

    PartTimeEmployee(String name, double salary) {
        super(name, salary);
    }

    // Polymorphism: method overriding
    @Override
    public double calculateSalary() {
        return super.calculateSalary() * 0.5;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        Employee emp1 = new FullTimeEmployee("Arun", 20000);
        Employee emp2 = new PartTimeEmployee("Ravi", 12000);

        emp1.doWork();
        System.out.println("Employee: " + emp1.getName());
        System.out.println("Salary: " + emp1.calculateSalary());

        System.out.println();

        emp2.doWork();
        System.out.println("Employee: " + emp2.getName());
        System.out.println("Salary: " + emp2.calculateSalary());
    }
}
