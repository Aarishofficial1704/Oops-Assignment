package com.OOPS;

class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
    }

    void responsibility() {
        System.out.println("General Employee Responsibilities");
    }
}

// Developer class
class Developer extends Employee {

    Developer(String name, int id) {
        super(name, id);
    }

    @Override
    void responsibility() {
        System.out.println("Developer: Writing and Testing Code");
    }
}

// Manager class
class Manager extends Employee {

    Manager(String name, int id) {
        super(name, id);
    }

    @Override
    void responsibility() {
        System.out.println("Manager: Managing Team and Projects");
    }
}

public class Inheritance_Method_Overriding {
    public static void main(String[] args) {
        Developer d = new Developer("Aarish", 101);
        Manager m = new Manager("Manoj", 102);

        d.displayDetails();
        d.responsibility();

        System.out.println();

        m.displayDetails();
        m.responsibility();
    }
}

