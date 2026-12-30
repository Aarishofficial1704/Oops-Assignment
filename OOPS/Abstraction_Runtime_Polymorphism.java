package com.OOPS;

abstract class Payment {

    abstract void processPayment();
}

// UPI Payment
class UPIPayment extends Payment {
    @Override
    void processPayment() {
        System.out.println("Processing payment through UPI");
    }
}

// Credit Card Payment
class CreditCardPayment extends Payment {
    @Override
    void processPayment() {
        System.out.println("Processing payment through Credit Card");
    }
}

public class Abstraction_Runtime_Polymorphism {
    public static void main(String[] args) {
        Payment p;
        p = new UPIPayment();
        p.processPayment();

        p = new CreditCardPayment();
        p.processPayment();
    }
}

