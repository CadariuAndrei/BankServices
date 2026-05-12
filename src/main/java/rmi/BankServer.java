package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BankServer {
    public static void main(String[] args) {
        try {
            BankService bankService = new BankServiceImpl();

            Registry registry = LocateRegistry.createRegistry(1099);

            if (registry == null) {
                System.out.println("No RMI registry available -  PROGRAM TERMINATED");
                return;
            }

            registry.rebind("BankService", bankService);
            System.out.println("BankService is running and bound to registry.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}