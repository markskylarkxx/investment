package com.neptune.cba.Investment.Requests;

import com.neptune.cba.Investment.Entiies.Investment;
import com.neptune.cba.Investment.Helper.Helper;
import com.neptune.cba.Investment.Pojo.GroupProduct;
import com.neptune.cba.Investment.Pojo.ProductAcura;
import com.neptune.cba.Investment.Pojo.SingleAcura;
import com.neptune.cba.Investment.Repositories.InvestmentAccrualsRepository;
import com.neptune.cba.Investment.Repositories.InvestmentRepository;
import com.neptune.cba.transaction.balance.*;
import com.neptune.cba.transaction.investment.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionRequest {

    @Value("${grpc.client.TransactionService.uri}")
    private String uri;

    @Value("${grpc.client.TransactionService.port}")
    private int port;

    @Autowired
    InvestmentRepository investmentRepository;

    @Autowired
    Helper helper;


    public void disburseinvestment(Investment investment, Boolean isDisburse) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri, port)
                .usePlaintext().
                build();
        DisburseInvestmentRequest disburseInvestmentRequest = DisburseInvestmentRequest.newBuilder()
                .setAmount(isDisburse ? investment.getAmount() : investment.getTopUpAmount())
                .setNarration(isDisburse ? "TD " + investment.getAccount_number() + " Disbursed" : "TD " + investment.getAccount_number() + " TopUp")
                .setTdAccount(investment.getAccount_number())
                .setSettlementAccount(investment.getSettlement_account())
                .setExpectedInterest(investment.getExpected_interest())
                .setIsUpFront(investment.isUpfront())
                .build();
        try {
            tdResponse tdResponse = InvestmentServiceGrpc.newBlockingStub(channel).disburseInvestment(disburseInvestmentRequest);
            tdResponse.getCode();
            if (tdResponse.getCode().equals("200")) {
                System.out.println("job well done");
                investment.setStatus(Investment.Status.DISBURSED);
                this.investmentRepository.save(investment);
            }
            tdResponse.getMessage();
        } catch (Exception e) {
            System.out.println(uri);
            System.out.println(port);
            System.out.println(e);
        } finally {
            channel.shutdown();
        }
    }

    public void terminateinvestment(Investment investment) {
        System.out.println("+++++++++++++++++++++++++++++++++");
        System.out.println(investment.getAccount_number());
        System.out.println("+++++++++++++++++++++++++++++++++");
        double accruedInterest = this.helper.accuredInstrest(investment.getAccount_number());
        System.out.println("+++++++++++++++++++++++++++++++++");
        System.out.println("accruedInterest: " + accruedInterest);
        System.out.println("+++++++++++++++++++++++++++++++++");
        double penalty = investment.getPenalRate();
        double penalty_charge = accruedInterest * ((double) penalty / 100);
        double principal = this.investmentBalance(investment).getEffectiveBalance();
        double expected_interest = investment.getExpected_interest();
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri, port)
                .usePlaintext().
                build();
        TerminateInvestmentRequest disburseInvestmentRequest = TerminateInvestmentRequest.newBuilder()
                .setPrincipal(principal)
                .setAccruedInterest(accruedInterest)
                .setPenaltyAmount(penalty_charge)
                .setNarration("TD " + investment.getAccount_number())
                .setTdAccount(investment.getAccount_number())
                .setIsUpFront(investment.isUpfront())
                .setSettlementAccount(investment.getSettlement_account())
                .build();
        try {
            System.out.println(disburseInvestmentRequest);
            tdResponse tdResponse = InvestmentServiceGrpc.newBlockingStub(channel).terminateInvestment(disburseInvestmentRequest);
            tdResponse.getCode();
            if (tdResponse.getCode().equals("200")) {
                System.out.println("job well done");
                investment.setStatus(Investment.Status.TERMINATED);
                this.investmentRepository.save(investment);
            } else {
                System.out.println("=====terminate error from transaction=====");
                System.out.println(tdResponse.getCode());
                System.out.println("=====terminate error from transaction=====");
            }
            tdResponse.getMessage();
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            channel.shutdown();
        }
    }


    public BulkBalanceResponse BulkBal(List<Investment> investments) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri, port)
                .usePlaintext().
                build();

        // Build BulkBalanceRequest with BalanceRequests for each investment
        BulkBalanceRequest.Builder bulkBalanceRequestBuilder = BulkBalanceRequest.newBuilder();
        for (Investment investment : investments) {
            BalanceRequest balanceRequest = BalanceRequest.newBuilder()
                    .setAccountNumber(investment.getAccount_number())
                    .setAccountId(investment.getCustomer_id())
                    .build();
            bulkBalanceRequestBuilder.addBalanceRequest(balanceRequest);
        }
        bulkBalanceRequestBuilder.setAccType("investment");

        BulkBalanceResponse bulkBalanceResponse = null;
        // Set up gRPC stub and make the call
        bulkBalanceResponse = BalanceServiceGrpc.newBlockingStub(channel).bulkBalance(bulkBalanceRequestBuilder.build());


        return bulkBalanceResponse;
    }

    public BalanceResponse investmentBalance(Investment investment) {
//        double balance  = 0.0;
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri, port)
                .usePlaintext().
                build();
        BalanceRequest balanceRequest = BalanceRequest.newBuilder()
                .setAccountNumber(investment.getAccount_number())
                .setAccountId(investment.getCustomer_id()).build();
        BalanceResponse balanceResponse = null;
        try {
            balanceResponse = BalanceServiceGrpc.newBlockingStub(channel).balance(balanceRequest);
//            balance = balanceResponse.();

        } catch (Exception e) {
            System.out.println(e);
        } finally {
            channel.shutdown();
        }
        return balanceResponse;
    }

    public double accountBalance(String accountNumber, String customerId) {
        double balance = 0.0;
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri, port)
                .usePlaintext().
                build();
        BalanceRequest balanceRequest = BalanceRequest.newBuilder()
                .setAccountNumber(accountNumber)
                .setAccountId(customerId).build();

        try {
            BalanceResponse balanceResponse = BalanceServiceGrpc.newBlockingStub(channel).balance(balanceRequest);
            balance = balanceResponse.getEffectiveBalance();
        } catch (Exception e) {

        } finally {
            channel.shutdown();
        }
        return balance;
    }

    public void submitDailyAccural(GroupProduct groupProduct, boolean isEom) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress(uri, port)
                .usePlaintext().
                build();

        // Build the request
        InvestmentAcuraRequest.Builder requestBuilder = InvestmentAcuraRequest.newBuilder();
        requestBuilder.setIsEom(isEom);
        for (ProductAcura productAcura : groupProduct.getGroupProduct()) {
            System.out.println("=============================");
            System.out.println("Code:" + productAcura.getCode());
            System.out.println("=============================");
            AccurudeInvData.Builder accurudeInvDataBuilder = AccurudeInvData.newBuilder();
            accurudeInvDataBuilder.setCode(productAcura.getCode());
            for (SingleAcura accuralList : productAcura.getData().getData()) {
                System.out.println("+++++++++++++++++++++++++++");
                System.out.println(accuralList.getInvestmentId());
                System.out.println(accuralList.getAccurrudeInterest());
                InvCustomerAccurrude.Builder invCustomerAccurrudeBuilder = InvCustomerAccurrude.newBuilder();
                invCustomerAccurrudeBuilder.setInvestmentId(accuralList.getInvestmentId());
                invCustomerAccurrudeBuilder.setAccurrudeInterest(accuralList.getAccurrudeInterest());
                invCustomerAccurrudeBuilder.setAllowTopUp(accuralList.isAllowTopUp());
                invCustomerAccurrudeBuilder.setCanTerminate(accuralList.isCanTerminate());
                invCustomerAccurrudeBuilder.setMaturedInterest(accuralList.getMaturedInterest());
                invCustomerAccurrudeBuilder.setTopUpAmount(accuralList.getTopUpAmount());
                invCustomerAccurrudeBuilder.setPrincipal(accuralList.getPrincipal());
                invCustomerAccurrudeBuilder.setSettleAccount(accuralList.getSettleAccount());
                invCustomerAccurrudeBuilder.setAcrudeYetUnpaid(accuralList.getAccrudeYetUnpaid());
                invCustomerAccurrudeBuilder.setIsUpfront(accuralList.isUpfront());
                invCustomerAccurrudeBuilder.setIsMonthly(accuralList.isMonthly());
                invCustomerAccurrudeBuilder.setCanPayInterest(accuralList.isCanPayInterest());


                accurudeInvDataBuilder.addData(invCustomerAccurrudeBuilder.build());
                System.out.println("+++++++++++++++++++++++++++");
            }
            requestBuilder.addData(accurudeInvDataBuilder.build());
        }

        try {
            System.out.println(requestBuilder);
//            System.exit(0);
            tdResponse tdResponse = InvestmentServiceGrpc.newBlockingStub(channel).investmentAcura(requestBuilder.build());
            System.out.println("sent waiting for response");
            System.out.println(tdResponse.getMessage());
        } catch (Exception e) {
            System.out.println("===================submitDailyAccural================");
            System.out.println(e);
            System.out.println("===================submitDailyAccural================");
        } finally {
            channel.shutdown();
        }

    }
}
