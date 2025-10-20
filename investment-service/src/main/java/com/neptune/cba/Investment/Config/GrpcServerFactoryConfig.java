//package com.neptune.cba.Investment.Config;
//
//
//import jakarta.annotation.PostConstruct;
//import net.devh.boot.grpc.server.service.GrpcService;
//import org.springframework.beans.factory.config.BeanDefinition;
//import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
//import org.springframework.core.type.filter.AnnotationTypeFilter;
//import org.springframework.stereotype.Component;
//
//import java.util.Set;
//
//@Component
//public class GrpcServerFactoryConfig {
//
//    @PostConstruct
//    public void checkForGrpcServices() {
//        System.out.println("=== CHECKING FOR GRPC SERVICES ===");
//
//        ClassPathScanningCandidateComponentProvider scanner =
//                new ClassPathScanningCandidateComponentProvider(false);
//        scanner.addIncludeFilter(new AnnotationTypeFilter(GrpcService.class));
//
//        Set<BeanDefinition> components = scanner.findCandidateComponents("com.neptune.cba.Investment");
//        System.out.println("=== FOUND " + components.size() + " GRPC SERVICES ===");
//
//        for (BeanDefinition component : components) {
//            System.out.println("=== GRPC SERVICE: " + component.getBeanClassName() + " ===");
//        }
//    }
//}