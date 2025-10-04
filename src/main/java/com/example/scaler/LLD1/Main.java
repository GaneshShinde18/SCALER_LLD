package com.example.scaler.LLD1;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args){

        BankAccount b1 = new BankAccount();
        b1.ownerName="Ganesh";
        b1.balance= 10000;

        System.out.println("Balance of ganesh "+b1.balance);
        b1.withdraw("Ganesh",5000);

        System.out.println("Balance of ganesh "+b1.balance);

        b1.withdraw("Ganesh",6000);

        System.out.println("Balance of ganesh "+b1.balance);

        b1.deposit("Ganesh",2000);


        System.out.println("Balance of ganesh "+b1.balance);

        b1.withdraw("Ganesh",6000);

        System.out.println("Balance of ganesh "+b1.balance);


        BankAccount b2 = new BankAccount(20000.00,"Suresh");
        System.out.println("Balance of ganesh "+b2.ownerName);
        System.out.println("Balance of ganesh "+b2.balance);

        List<String> tranHist = new ArrayList<>();



    }
}
