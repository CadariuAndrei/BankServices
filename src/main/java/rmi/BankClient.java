package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BankClient {
    public static void main(String[] args) {
        try {

            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            BankService bankService = (BankService) registry.lookup("BankService");


            bankService.addAmount("Account3", 3000.0);
            bankService.addAmount("Account7", 7000.0);
            System.out.println("Account3 balance: " + bankService.queryBalance("Account3"));
            System.out.println("Account7 balance: " + bankService.queryBalance("Account7"));


            bankService.transferAmount("Account3", "Account7", 1000.0);

            System.out.println("Account3 balance after transfer: " + bankService.queryBalance("Account3"));
            System.out.println("Account7 balance after transfer: " + bankService.queryBalance("Account7"));


            bankService.withdrawAmount("Account7", 2000);
            System.out.println("Account7 balance after withdraw: " + bankService.queryBalance("Account7"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}