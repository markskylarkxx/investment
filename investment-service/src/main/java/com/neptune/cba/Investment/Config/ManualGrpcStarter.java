package com.neptune.cba.Investment.Config;

import com.neptune.cba.Investment.Services.InvestmentServiceImpl;
import com.neptune.cba.investment.InvestmentServiceGrpc;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.protobuf.services.ProtoReflectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.SmartLifecycle;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ManualGrpcStarter implements SmartLifecycle {

    @Value("${grpc.server.port:9091}")
    private int port;

    @Autowired  // Remove (required = false) - make it required
    private InvestmentServiceImpl investmentService;

    private Server server;
    private boolean running = false;

    @Override
    public void start() {
        System.out.println("=== MANUAL GRPC SERVER STARTING ON PORT " + port + " ===");

        if (investmentService == null) {
            System.out.println("=== INVESTMENT SERVICE IS NULL - CANNOT START GRPC SERVER ===");
            return;
        }

        try {
            // Force the FileDescriptor to be loaded before starting server
            System.out.println("=== LOADING FILE DESCRIPTOR ===");
            try {
                InvestmentServiceGrpc.getServiceDescriptor();
                System.out.println("=== FILE DESCRIPTOR LOADED SUCCESSFULLY ===");
            } catch (Exception e) {
                System.out.println("=== ERROR LOADING FILE DESCRIPTOR: " + e.getMessage() + " ===");
            }

            server = ServerBuilder.forPort(port)
                    .addService(investmentService)
                    .addService(ProtoReflectionService.newInstance())
                    .build()
                    .start();
            running = true;
            System.out.println("=== MANUAL GRPC SERVER STARTED SUCCESSFULLY ON PORT " + port + " ===");

            Runtime.getRuntime().addShutdownHook(new Thread(() -> {
                System.out.println("=== SHUTTING DOWN MANUAL GRPC SERVER ===");
                ManualGrpcStarter.this.stop();
            }));

        } catch (IOException e) {
            System.out.println("=== FAILED TO START MANUAL GRPC SERVER: " + e.getMessage() + " ===");
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        if (server != null) {
            server.shutdown();
            running = false;
            System.out.println("=== MANUAL GRPC SERVER STOPPED ===");
        }
    }

    @Override
    public boolean isRunning() {
        return running;
    }
}