//package com.neptune.cba.Investment.Config;
////
//
//import io.grpc.ServerBuilder;
//import net.devh.boot.grpc.server.serverfactory.GrpcServerConfigurer;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.concurrent.TimeUnit;
//
//@Configuration
//public class GrpcServerConfig {
//
//    @Bean
//    public GrpcServerConfigurer grpcServerConfigurer() {
//        return serverBuilder -> {
//            System.out.println("=== GRPC SERVER CONFIGURER CALLED ===");
//            System.out.println("=== SERVER BUILDER CLASS: " + serverBuilder.getClass().getName() + " ===");
//            serverBuilder
//                    .maxInboundMessageSize(16 * 1024 * 1024)
//                    .keepAliveTime(30, TimeUnit.SECONDS)
//                    .keepAliveTimeout(5, TimeUnit.SECONDS);
//        };
//    }
//}