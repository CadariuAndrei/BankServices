package rmi;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.concurrent.ConcurrentHashMap;

public class BankServiceImpl extends UnicastRemoteObject implements BankService {
    private final ConcurrentHashMap<String, Double> accounts;

    public BankServiceImpl() throws RemoteException {
        super();
        this.accounts = new ConcurrentHashMap<>();
    }

    @Override
    public void addAmount(String account, double amount) throws RemoteException {
        accounts.merge(account, amount, Double::sum);
        System.out.println("Added " + amount + " in account " + account);
    }

    @Override
    public void withdrawAmount(String account, double amount) throws RemoteException {
        double balance = accounts.getOrDefault(account, 0.0);
        if (balance >= amount) {
            accounts.put(account, balance - amount);
            System.out.println("Withdraw " + amount + " from account " + account);
        } else {
            throw new RemoteException("Insufficient funds in account  " + account);
        }
    }

    @Override
    public void transferAmount(String srcAccount, String destAccount, double amount) throws RemoteException {

        withdrawAmount(srcAccount, amount);
        addAmount(destAccount, amount);
        System.out.println("Transfer " + amount + " from " + srcAccount + " to " + destAccount);
    }

    @Override
    public double queryBalance(String accountId) throws RemoteException {
        return accounts.getOrDefault(accountId, 0.0);
    }
}