package rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface BankService extends Remote{

    void addAmount(String account, double amount) throws RemoteException;
    void withdrawAmount(String account, double amount) throws RemoteException;
    void transferAmount(String srcAccount, String destAccount,double amount) throws RemoteException;
    double queryBalance(String account) throws RemoteException;

}
