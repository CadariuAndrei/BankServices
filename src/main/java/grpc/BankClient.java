package grpc;

import grpc.generated.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class BankClient {
    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        BankServiceGrpc.BankServiceBlockingStub stub = BankServiceGrpc.newBlockingStub(channel);

        try {
            stub.addAmount(AmountRequest.newBuilder().setAccountId("Account3").setAmount(3000.0).build());
            stub.addAmount(AmountRequest.newBuilder().setAccountId("Account7").setAmount(7000.0).build());

            System.out.println("Account3 balance: " + stub.queryBalance(BalanceRequest.newBuilder().setAccountId("Account3").build()).getBalance());
            System.out.println("Account7 balance: " + stub.queryBalance(BalanceRequest.newBuilder().setAccountId("Account7").build()).getBalance());

            stub.transferAmount(TransferRequest.newBuilder()
                    .setFromAccountId("Account3")
                    .setToAccountId("Account7")
                    .setAmount(1000.0).build());

            System.out.println("Account3 balance after transfer: " + stub.queryBalance(BalanceRequest.newBuilder().setAccountId("Account3").build()).getBalance());
            System.out.println("Account7 balance after transfer: " + stub.queryBalance(BalanceRequest.newBuilder().setAccountId("Account7").build()).getBalance());

            stub.withdrawAmount(AmountRequest.newBuilder().setAccountId("Account7").setAmount(2000.0).build());
            System.out.println("Account7 balance after withdraw: " + stub.queryBalance(BalanceRequest.newBuilder().setAccountId("Account7").build()).getBalance());

        } catch (Exception e) {
            System.err.println("gRPC Error: " + e.getMessage());
        } finally {
            channel.shutdown();
        }
    }
}