package com.neptune.cba.Investment.Requests;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import setup.ProductOuterClass;
import setup.SetUpServiceGrpc;

import java.util.List;

@Service
public class SetupRequest {

    @Value("${grpc.client.SetupService.uri}")
    private String uri;

    @Value("${grpc.client.SetupService.port}")
    private int port;


    public List<ProductOuterClass.Ledger> getLedgers(){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        ProductOuterClass.GetLedgersResponse getLedgersResponse;

        List<ProductOuterClass.Ledger> ledgers = null;
        try {
            getLedgersResponse = SetUpServiceGrpc.newBlockingStub(channel).getLedgers(ProductOuterClass.GetLedgersRequest.newBuilder().setSize("1000").setPage("1").build());
            ledgers = getLedgersResponse.getLedgersList();

        }catch (Exception e) {
            System.out.println(e);
        }finally {
            channel.shutdown();
        }
        return ledgers;
    }

    public List<ProductOuterClass.Product> getProducts(){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();

        ProductOuterClass.GetProductsResponse getProductResponse;

        List<ProductOuterClass.Product> products = null;
        try {
            getProductResponse = SetUpServiceGrpc.newBlockingStub(channel).getProducts(ProductOuterClass.GetProductsRequest.newBuilder().setSize("1000").setPage("1").build());
            products = getProductResponse.getProductsList();

        }catch (Exception e) {
            System.out.println("======================get product grpc============");
            System.out.println(e);
        }finally {
            channel.shutdown();
        }
        return products;
    }

    public ProductOuterClass.Product getProduct(String pid){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();

        ProductOuterClass.GetProductResponse getProductResponse;

        ProductOuterClass.GetProductRequest getProductRequest = ProductOuterClass.GetProductRequest.newBuilder()
                .setId(pid)
//                .setSignedKey(pid)
                .build();

        ProductOuterClass.Product products = null;
        try {
            getProductResponse = SetUpServiceGrpc.newBlockingStub(channel).getProduct(getProductRequest);
            products = getProductResponse.getProduct();

        }catch (Exception e) {
            System.out.println(e);
        }finally {
            channel.shutdown();
        }
        return products;
    }

    public ProductOuterClass
            .Employee allEmployee(String data){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();

        ProductOuterClass.GetEmployeeResponse getEmployeeResponse;

        ProductOuterClass.Employee employee = null;

        ProductOuterClass.GetEmployeeRequest request = ProductOuterClass.GetEmployeeRequest.newBuilder().setData(data)
                .build();

        try {
            getEmployeeResponse = SetUpServiceGrpc.newBlockingStub(channel).getEmployee(request);
            employee = getEmployeeResponse.getResponse();
            System.out.println(employee.getFirstName() + " " + employee.getLastName());

        }catch (Exception e) {
            System.out.println(e);
        }finally {
            channel.shutdown();
        }
        return employee;
    }

}
