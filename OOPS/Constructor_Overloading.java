package com.OOPS;

public class Constructor_Overloading {

    String name;
    int age;
    Constructor_Overloading(String name) {
        this.name = name;
    }
    Constructor_Overloading(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

    	Constructor_Overloading s1 = new Constructor_Overloading("Aarish");
    	Constructor_Overloading s2 = new Constructor_Overloading("Manoj", 20);

        s1.display();
        System.out.println();
        s2.display();
    }
}
