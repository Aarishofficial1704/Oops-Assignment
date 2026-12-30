package com.OOPS;

public class MethodOverloading_MethodOverriding {
class Calculator {
    // Method Overloading
    int add(int a, int b) {
        return a + b;
    }
    double add(double a, double b) {
        return a + b;
    }
}

// Parent class
class Employee {

    double calculateBonus() {
        return 5000;
    }
}

// Child class
class Developer extends Employee {
    @Override
    double calculateBonus() {
        return 10000;
    }
}

class Manager extends Employee {
	@Override
    double calculateBonus() {
        return 20000;
    }
}

    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Integer Addition: " + c.add(10, 20));
        System.out.println("Decimal Addition: " + c.add(10.5, 20.5));

        Employee e1 = new Developer();
        Employee e2 = new Manager();

        System.out.println("Developer Bonus: " + e1.calculateBonus());
        System.out.println("Manager Bonus: " + e2.calculateBonus());
    }
}


