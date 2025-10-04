package com.example.scaler.LLD1;

public class BankAccount {

    double balance;
    String ownerName;

    BankAccount(double balance,String ownerName){
        this.balance=balance;
        this.ownerName = ownerName;
    }
    BankAccount(){


    }

    void withdraw(String ownerName,double amount){
        if(amount<balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn successfully");
        }
        else{
            System.out.println("Not suffient Balance");
        }
    }

    void deposit(String ownerName,double amount){
        balance =  balance+amount;
        System.out.print("Amount deposit successfully");
    }
}
