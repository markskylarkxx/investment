package com.neptune.cba.Investment.Requests;


import com.neptune.cba.Investment.Pojo.GetCustomerByAccountResponsePojo;
import customers.CustomerServiceGrpc;

import customers.Customers;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CustomerServiceRequest {
    @Value("${grpc.client.CustomerService.uri}")
    private String uri;

    @Value("${grpc.client.CustomerService.port}")
    private int port;

    public List<Customers.AccountProducts> GetCustomerAccountsByPhone(String phone, String key){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        List<Customers.AccountProducts> accounts =  null;

        Customers.GetCustomerByPhoneRequest getCustomerByPhoneRequest  = Customers.GetCustomerByPhoneRequest.newBuilder()
                .setPhoneNumber(phone)
                .setSignedKey(key)
                .build();
        Customers.GetCustomerResponse getCustomerResponse;


        try {
            getCustomerResponse = CustomerServiceGrpc.newBlockingStub(channel).getCustomerByPhone(getCustomerByPhoneRequest);
            accounts =  getCustomerResponse.getCustomer().getProductsList();
        }catch (Exception e){
            System.out.println(e);
        }finally {
            channel.shutdown();
        }

        return accounts;
    }
    public GetCustomerByAccountResponsePojo GetCustomerByAccount(String account, String key){
        GetCustomerByAccountResponsePojo getCustomerByAccountResponsePojo = new GetCustomerByAccountResponsePojo();
        Customers.GetCustomerByAccountResponse customers_ = null;
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        Customers.GetCustomerByAccountRequest getCustomerByAccountRequest  = Customers.GetCustomerByAccountRequest.newBuilder()
                .setAccountNumber(account)
                .setSignedKey(key)
                .build();

        Customers.GetCustomerByAccountResponse getCustomerResponse;

        try {
            getCustomerResponse = CustomerServiceGrpc.newBlockingStub(channel).getCustomerByAccount(getCustomerByAccountRequest);
            customers_ =  getCustomerResponse;
            getCustomerByAccountResponsePojo.setGetCustomerResponse(customers_);
            getCustomerByAccountResponsePojo.setCode("200");
        }catch (Exception e){
            System.out.println("===================get customer error");
            System.out.println(e);
            if(e.getMessage().contains("UNAVAILABLE")){
                getCustomerByAccountResponsePojo.setGetCustomerResponse(null);
                getCustomerByAccountResponsePojo.setCode("503");
            }else if(e.getMessage().contains("NOT_FOUND")) {
                getCustomerByAccountResponsePojo.setGetCustomerResponse(null);
                getCustomerByAccountResponsePojo.setCode("404");
            }
            System.out.println("===================get customer error");
        }finally {
            channel.shutdown();
        }

        return getCustomerByAccountResponsePojo;

    }

    public Customers.NameEnquiryResponse NameEnquiryByAccount(String account_no){

        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        Customers.NameEnquiryRequest nameEnquiryRequest  = Customers.NameEnquiryRequest.newBuilder()
                .setAccountNumber(account_no)
                .build();

        Customers.NameEnquiryResponse nameEnquiryResponse = null;
        try {
            nameEnquiryResponse = CustomerServiceGrpc.newBlockingStub(channel).nameEnquiry(nameEnquiryRequest);


        }catch (Exception e){
            System.out.println(e);
        } finally {
            channel.shutdown();
        }
        return nameEnquiryResponse;
    }

//    public void getAllAccount(){
////        System.out.println("get all accounts");
////        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
////                .usePlaintext().
////                build();
////        Customers.GetAccountNumbersResponse getAccountNumbersResponse ;
////        try {
////            getAccountNumbersResponse = CustomerServiceGrpc.newBlockingStub(channel).getAccountNumbers(Customers.Empty.newBuilder().build());
////            List<Customers.AccountNumber> accountNumbers  =  getAccountNumbersResponse.getAccountNumbersList();
////
////            for(Customers.AccountNumber account: accountNumbers){
////                System.out.println(account.getAccountNumber());
////            }
////        }catch (Exception e){
////            System.out.println(e);
////        }finally {
////            channel.shutdown();
////        }
//    }





    public GetCustomerByAccountResponsePojo GetCorporateCustomerByAccount(String account, String key){
        GetCustomerByAccountResponsePojo getCustomerByAccountResponsePojo = new GetCustomerByAccountResponsePojo();
        Customers.GetCorporateByAccountResponse customers_ = null;
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        Customers.GetCustomerByAccountRequest getCustomerByAccountRequest  = Customers.GetCustomerByAccountRequest.newBuilder()
                .setAccountNumber(account)
                .setSignedKey(key)
                .build();

        Customers.GetCorporateByAccountResponse getCustomerResponse;

        try {
            getCustomerResponse = CustomerServiceGrpc.newBlockingStub(channel).getCorporateCustomerByAccount(getCustomerByAccountRequest);
            customers_ =  getCustomerResponse;
            getCustomerByAccountResponsePojo.setGetCorporateByAccountResponse(customers_);
            getCustomerByAccountResponsePojo.setCode("200");
        }catch (Exception e){
            System.out.println("===================get customer error");
            System.out.println("account nuber :"+account);
            System.out.println(e);
            if(e.getMessage().contains("UNAVAILABLE")){
                getCustomerByAccountResponsePojo.setGetCustomerResponse(null);
                getCustomerByAccountResponsePojo.setCode("503");
            }else if(e.getMessage().contains("NOT_FOUND")) {
                getCustomerByAccountResponsePojo.setGetCustomerResponse(null);
                getCustomerByAccountResponsePojo.setCode("404");
            }
            System.out.println("===================get customer error");
        }finally {
            channel.shutdown();
        }

        return getCustomerByAccountResponsePojo;

    }


    public String addAccount(String customer_id, String product_id) {

        String acc = "no account";
        System.out.println("==========addAccount=============1");
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        System.out.println("==========addAccount=============2");

        try {
            System.out.println(customer_id);
            System.out.println(product_id);
            Customers.CreateCustomerProductRequest createCustomerProductRequest = Customers.CreateCustomerProductRequest.newBuilder()
                    .setCustomerId(customer_id)
                    .setProductId(product_id)
                    .build();
            System.out.println("==========addAccount=============3");

            System.out.println(createCustomerProductRequest);
            Customers.CreateCustomerProductResponse createCustomerProductResponse;
            createCustomerProductResponse =  CustomerServiceGrpc.newBlockingStub(channel).createCustomerProduct(createCustomerProductRequest);

            acc =createCustomerProductResponse.getAccountNumber();
            System.out.println("here");
            System.out.println(acc);
        }catch (Exception e){
            System.out.println("==============add new product for customer ");
            System.out.println(e);
            System.out.println("==============add new product for customer ");
        }finally {
            channel.shutdown();
        }


        return acc;
    }

    public String addAccountCorporate(String customer_id, String product_id) {

        String acc = "no account";
        System.out.println("==========addAccountCorporate=============1");
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        System.out.println("==========addAccount=============2");

        try {
            System.out.println(customer_id);
            System.out.println(product_id);
            Customers.CreateCustomerProductRequest createCustomerProductRequest = Customers.CreateCustomerProductRequest.newBuilder()
                    .setCustomerId(customer_id)
                    .setProductId(product_id)
                    .build();
            System.out.println("==========addAccount=============3");

            System.out.println(createCustomerProductRequest);
            Customers.CreateCustomerProductResponse createCustomerProductResponse;
            createCustomerProductResponse =  CustomerServiceGrpc.newBlockingStub(channel).createCorporateCustomerProduct(createCustomerProductRequest);

            acc =createCustomerProductResponse.getAccountNumber();
            System.out.println("here");
            System.out.println(acc);
        }catch (Exception e){
            System.out.println("==============add new product for customer ");
            System.out.println(e);
            System.out.println("==============add new product for customer ");
        }finally {
            channel.shutdown();
        }


        return acc;
    }


    public void setAccountInActive(String pid){
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        try {
            Customers.ToggleProductStatusRequest toggleCustomerStatusRequest = Customers.ToggleProductStatusRequest.newBuilder()
                    .setProductId(pid)
                    .build();
            CustomerServiceGrpc.newBlockingStub(channel).toggleProductStatus(toggleCustomerStatusRequest);

        }catch (Exception e){
            System.out.println("==============setAccountInActive====================");
            System.out.println(e);
            System.out.println("==============setAccountInActive====================");
        }finally {
            channel.shutdown();
        }
    }

    public List<customers.Customers.AccountNumber>  getAllAccount(){
        System.out.println("get all accounts");
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri,port)
                .usePlaintext().
                build();
        customers.Customers.GetAccountNumbersResponse getAccountNumbersResponse ;

        getAccountNumbersResponse = CustomerServiceGrpc.newBlockingStub(channel).getAccountNumbers(customers.Customers.Empty.newBuilder().build());

        List<customers.Customers.AccountNumber> accountNumbers  =  getAccountNumbersResponse.getAccountNumbersList();
        return accountNumbers;

    }

    public String getCorporateCustomerAcctNumMig(String customer_id, String product_id, String accountNum){
        String acc = "no account";
        try {
            ManagedChannel channel = ManagedChannelBuilder.forAddress(uri, port).usePlaintext().build();
            CustomerServiceGrpc.CustomerServiceBlockingStub stub = CustomerServiceGrpc.newBlockingStub(channel);
            Customers.CreateCustomerProductRequest request = Customers.CreateCustomerProductRequest.newBuilder().setProductOptions(Customers.ProductOptions.newBuilder().setCreatedAt("").setAccountNumber(accountNum).build()).setProductId(product_id).setCustomerId(customer_id).build();
//            Customers.CreateCustomerProductResponse response = stub.createCorporateCustomerProductMig(request);
            channel.shutdownNow();
//            acc = //response.getAccountNumber();
        }catch (Exception e) {
            System.out.println(e);
        }

        return acc;
    }
    public Customers.CreateCustomerProductResponse getProductAccountNumMig(String customer_id, String product_id, String accountNum){
        System.out.println("customer_id = " + customer_id);
        System.out.println("accountNum = " + accountNum);
        System.out.println("product_id = " + product_id);
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri, port).usePlaintext().build();
        CustomerServiceGrpc.CustomerServiceBlockingStub stub = CustomerServiceGrpc.newBlockingStub(channel);
        Customers.CreateCustomerProductRequest request = Customers.CreateCustomerProductRequest.newBuilder().setProductId(product_id).setProductOptions(Customers.ProductOptions.newBuilder().setCreatedAt("").setAccountNumber(accountNum).build()).setCustomerId(customer_id).build();
//        Customers.CreateCustomerProductResponse response = stub.createCustomerProductMig(request);
        channel.shutdownNow();
        return null;
    }
}
