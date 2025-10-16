#!/bin/bash

# Generate application.properties file

# Run the Spring Boot application
#java -jar /usr/src/app/transaction-service/target/transaction-0.0.1-SNAPSHOT.jar
java -jar /usr/src/app/investment-service/target/Investment-0.0.1-SNAPSHOT.jar \
    --spring.datasource.url=jdbc:mysql://${DB_HOST}:${DB_PORT}/${DB_NAME} \
    --spring.datasource.username=${DB_USER} \
    --spring.datasource.password=${DB_PASSWORD} \
    --spring.rabbitmq.addresses=${rabbitmq} \
    --grpc.client.CustomerService.uri=${customer_uri}  \
    --grpc.client.CustomerService.port=${customer_port} \
    --grpc.client.NotificationService.uri=${notification_uri} \
    --grpc.client.NotificationService.port=${notification_port} \
    --grpc.client.BridgeService.uri=${bridge_uri} \
    --grpc.client.BridgeService.port=${bridge_port} \
    --grpc.client.SetupService.uri=${setup_uri} \
    --grpc.client.SetupService.port=${setup_port} \
    --grpc.client.TransactionService.uri=${transaction_uri} \
    --grpc.client.TransactionService.port=${transaction_port} \
    --BIN=${bin}


