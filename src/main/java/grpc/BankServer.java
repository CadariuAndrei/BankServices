package grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class BankServer {
    public static void main(String[] args) {
        try {

            Server server = ServerBuilder
                    .forPort(50051)
                    .addService(new BankServiceImpl())
                    .build();

            server.start();
            System.out.println("Server started on port 50051");


            server.awaitTermination();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}