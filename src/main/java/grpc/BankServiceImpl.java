package grpc;

import grpc.generated.*;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import java.util.concurrent.ConcurrentHashMap;

public class BankServiceImpl extends BankServiceGrpc.BankServiceImplBase {

    private final ConcurrentHashMap<String, Double> accounts = new ConcurrentHashMap<>();

    @Override
    public void addAmount(AmountRequest request, StreamObserver<EmptyResponse> responseObserver) {
        String account = request.getAccountId();
        double amount = request.getAmount();

        accounts.merge(account, amount, Double::sum);
        System.out.println("gRPC: Added " + amount + " in account " + account);

        responseObserver.onNext(EmptyResponse.newBuilder().build());
        responseObserver.onCompleted();
    }

    @Override
    public void withdrawAmount(AmountRequest request, StreamObserver<EmptyResponse> responseObserver) {
        String account = request.getAccountId();
        double amount = request.getAmount();
        double currentBalance = accounts.getOrDefault(account, 0.0);

        if (currentBalance >= amount) {
            accounts.put(account, currentBalance - amount);
            System.out.println("gRPC: Withdraw " + amount + " from account " + account);
            responseObserver.onNext(EmptyResponse.newBuilder().build());
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(Status.FAILED_PRECONDITION
                    .withDescription("Insufficient funds in account " + account)
                    .asRuntimeException());
        }
    }

    @Override
    public void transferAmount(TransferRequest request, StreamObserver<EmptyResponse> responseObserver) {
        String fromAccount = request.getFromAccountId();
        String toAccount = request.getToAccountId();
        double amount = request.getAmount();
        double currentBalance = accounts.getOrDefault(fromAccount, 0.0);

        if (currentBalance >= amount) {
            accounts.put(fromAccount, currentBalance - amount);
            accounts.merge(toAccount, amount, Double::sum);
            System.out.println("gRPC: Transfer " + amount + " from " + fromAccount + " to " + toAccount);

            responseObserver.onNext(EmptyResponse.newBuilder().build());
            responseObserver.onCompleted();
        } else {
            responseObserver.onError(Status.FAILED_PRECONDITION
                    .withDescription("Insufficient funds for transfer in " + fromAccount)
                    .asRuntimeException());
        }
    }

    @Override
    public void queryBalance(BalanceRequest request, StreamObserver<BalanceResponse> responseObserver) {
        double balance = accounts.getOrDefault(request.getAccountId(), 0.0);
        responseObserver.onNext(BalanceResponse.newBuilder().setBalance(balance).build());
        responseObserver.onCompleted();
    }
}