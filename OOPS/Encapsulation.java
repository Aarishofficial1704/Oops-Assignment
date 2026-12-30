package com.OOPS;

public class Encapsulation {
    private String accountHolder;
    private double balance;

    Encapsulation(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    public String getAccountHolder() {
        return accountHolder;
    }
    public double getBalance() {
        return balance;
    }
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        }else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    public static void main(String[] args) {
    	Encapsulation account = new Encapsulation("Aarish", 10000);
        System.out.println("Account Holder: " + account.getAccountHolder());

        System.out.println("Balance: " + account.getBalance());
        account.withdraw(3000);

        System.out.println("Remaining Balance: " + account.getBalance());
        account.withdraw(15000);
    }
}

