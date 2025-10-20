package com.neptune.cba.Investment.Services;

import com.neptune.cba.Investment.Entiies.*;
import com.neptune.cba.Investment.Entiies.Investment;
import com.neptune.cba.Investment.Helper.Helper;
import com.neptune.cba.Investment.Pojo.*;
import com.neptune.cba.Investment.Repositories.*;
import com.neptune.cba.Investment.Requests.CustomerServiceRequest;
import com.neptune.cba.Investment.Requests.NotificationServiceRequest;
import com.neptune.cba.Investment.Requests.SetupRequest;
import com.neptune.cba.Investment.Requests.TransactionRequest;
import com.neptune.cba.investment.*;
import com.neptune.cba.transaction.balance.BalanceResponse;
import customers.Customers;
import io.grpc.protobuf.StatusProto;
import io.grpc.stub.StreamObserver;
//import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import setup.ProductOuterClass;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;


//@GrpcService
@Service
public class InvestmentServiceImpl extends InvestmentServiceGrpc.InvestmentServiceImplBase {

    private final RabbitTemplate rabbitTemplate;

    @Autowired NotificationServiceRequest notificationServiceRequest;
    private TransactionRequest transactionRequest;

    SetupRequest setupRequest;

    @Autowired
    TransactionRepository transactionRepository;

    @Autowired
    AccurralRequestRepository accurralRequestRepository;

    @Autowired
    Helper helper;
    @Autowired
    InvestmentRepository investmentRepository;
    @Autowired
    TopUpInvestmentRepository topUpInvestmentRepository;
    @Autowired
    UpdateInvestmentRepository updateInvestmentRepository;

    @Autowired
    InvestmentAccrualsRepository investmentAccrualsRepository;
    @Autowired
    DisburseRequestRepository disburseRequestRepository;

    private CustomerServiceRequest customerServiceRequest;

    @Autowired
    TerminateRequestRepository terminateRequestRepository;

    @Autowired
    public InvestmentServiceImpl(RabbitTemplate rabbitTemplate, CustomerServiceRequest customerServiceRequest, SetupRequest setupRequest, TransactionRequest transactionRequest) {
        this.rabbitTemplate = rabbitTemplate;
        this.transactionRequest = transactionRequest;
        this.setupRequest = setupRequest;
        this.customerServiceRequest = customerServiceRequest;
        System.out.println("=== INVESTMENT GRPC SERVICE CONSTRUCTOR CALLED ===");

    }

    @Override
    public void allCustomerInvestment(CustomerInvestmentRequest request, StreamObserver<HistoryResponse> responseObserver) {
        HistoryResponse.Builder b = HistoryResponse.newBuilder();
        try {
            int pageNo = (request.getPage() > 0) ? request.getPage() : 0;
            int pageSize = (request.getPageSize() > 0) ? request.getPageSize() : 5;
//          String sortBy ="id", sortDirection = "DESC";
            Pageable paging = PageRequest.of(pageNo, pageSize, Sort.by(Sort.Direction.DESC, "id"));
            String from_date = request.getFromdate();
            String to_date = request.getTodate();
            Page<Investment> investment;
            if (!(from_date.isBlank() || to_date.isBlank())) {
                investment = investmentRepository.findByCustomerIdAndTrandateBetween(request.getCustomerId(), new SimpleDateFormat("yyyy-MM-dd").parse(from_date), new SimpleDateFormat("yyyy-MM-dd").parse(to_date), paging);
            } else if (!request.getNarration().isBlank()) {
                investment = investmentRepository.findByCustomerIdAndInvestmentReason(request.getCustomerId(), request.getNarration(), paging);
            } else if ((!from_date.isBlank() && !to_date.isBlank()) && !request.getNarration().isBlank()) {
                investment = investmentRepository.findByCustomerIdAndAndInvestmentReasonAndTrandateBetween(request.getCustomerId(), request.getNarration(), new SimpleDateFormat("yyyy-MM-dd").parse(from_date), new SimpleDateFormat("yyyy-MM-dd").parse(to_date), paging);
            } else {
                investment = investmentRepository.findByCustomerId(request.getCustomerId(), paging);
            }

            b.setTotalItems(investment.getTotalElements());
            b.setTotalPages(investment.getTotalPages());
            b.setCurrentPages(investment.getNumber());

            for (Investment inv : investment.getContent()) {
                b.addHistory(
                        Investment_history.newBuilder()
                                .setAccountNumber(inv.getAccount_number())
                                .setInvestmentReason(inv.getInvestment_reason())
                                .setInterestRate(inv.getInterest_rate())
                                .setCustomerId(inv.getCustomer_id())
                                .setSettlementAccount(inv.getSettlement_account())
                                .setFullName(inv.getFullname())
                                .setProductName(inv.getProduct_name())
                                .setPrincipalDuel(inv.getAmount())
                                .setStatus(inv.getStatus().toString())
                                .setStartDate(inv.getStart_date())
                                .setMaturityDate(inv.getMaturity_date())
                                .setInterestDue(inv.getInterest_due())
                                .setProductCode(inv.getProduct_code())
                                .build()
                );
            }
//            if(investment.getTotalPages()==0){
//                com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
//                        .setCode(com.google.rpc.Code.NOT_FOUND.getNumber())
//                        .setMessage("investment not found")
//                        .build();
//                responseObserver.onError(StatusProto.toStatusRuntimeException(status));
//            }else {
//                b.setCode("200");
//                b.setMessage("investment found");
//                HistoryResponse historyResponse = b.build();
//                responseObserver.onNext(historyResponse);
//                responseObserver.onCompleted();
//            }

            b.setCode("200");
            b.setMessage("investment found");
            HistoryResponse historyResponse = b.build();
            responseObserver.onNext(historyResponse);
            responseObserver.onCompleted();


        } catch (Exception e) {
            com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                    .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                    .setMessage("Something went wrong")
                    .build();
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
            System.out.println("===================================");
            System.out.println(e.getMessage());
            System.out.println("===================================");
            System.out.println(e);
        }

    }

    @Override
    public void allInvestment(AllInvestmentRequest request, StreamObserver<HistoryResponse> responseObserver) {
        HistoryResponse.Builder b = HistoryResponse.newBuilder();
        try {
            int pageNo = (request.getPage() > 0) ? request.getPage() : 0;
            int pageSize = (request.getPageSize() > 0) ? request.getPageSize() : 5;
//          String sortBy ="id", sortDirection = "DESC";
            Pageable paging = PageRequest.of(pageNo, pageSize, Sort.by(Sort.Direction.DESC, "id"));
            String from_date = request.getFromdate();
            String to_date = request.getTodate();
            String identify = request.getIdentifier();
            Page<Investment> pageInvestment = null;
            if (!(from_date.isBlank() || from_date.isEmpty())) {
                System.out.println("with date");
                pageInvestment = investmentRepository.findByTrandateBetween(new SimpleDateFormat("yyyy-MM-dd").parse(from_date), new SimpleDateFormat("yyyy-MM-dd").parse(to_date), paging);
            } else if (!identify.isEmpty()) {
                String wildcardPattern = "%" + identify + "%";
                pageInvestment = investmentRepository.findBySettlementAccountLikeOrFullnameLikeOrAccountNumberLike(wildcardPattern, wildcardPattern, wildcardPattern, paging);
            } else {
                System.out.println("without date: " + from_date);
                pageInvestment = investmentRepository.findAll(paging);
            }


            b.setTotalItems(pageInvestment.getTotalElements());
            b.setTotalPages(pageInvestment.getTotalPages());
            b.setCurrentPages(pageInvestment.getNumber());
            for (Investment inv : pageInvestment.getContent()) {
                b.addHistory(
                        Investment_history.newBuilder()
                                .setAccountNumber(inv.getAccount_number())
                                .setInvestmentReason(inv.getInvestment_reason())
                                .setInterestRate(inv.getInterest_rate())
                                .setCustomerId(inv.getCustomer_id())
                                .setSettlementAccount(inv.getSettlement_account())
                                .setFullName(inv.getFullname())
                                .setProductName(inv.getProduct_name())
                                .setPrincipalDuel(inv.getAmount())
                                .setStatus(inv.getStatus().toString())
                                .setStartDate(inv.getStart_date())
                                .setMaturityDate(inv.getMaturity_date())
                                .setInterestDue(inv.getInterest_due())
                                .setProductCode(inv.getProduct_code())
                                .setTdAmount(inv.getAmount())
                                .build()
                );
            }
//            if(pageInvestment.getTotalPages()==0){
//                com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
//                        .setCode(com.google.rpc.Code.NOT_FOUND.getNumber())
//                        .setMessage("investment not found")
//                        .build();
//                responseObserver.onError(StatusProto.toStatusRuntimeException(status));
//            }else {
//                b.setCode("200");
//                b.setMessage("investment found");
//                HistoryResponse historyResponse = b.build();
//                responseObserver.onNext(historyResponse);
//                responseObserver.onCompleted();
//            }
            b.setCode("200");
            b.setMessage("investment found");
            HistoryResponse historyResponse = b.build();
            responseObserver.onNext(historyResponse);
            responseObserver.onCompleted();


        } catch (Exception e) {
            com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                    .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                    .setMessage("Something went wrong")
                    .build();
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
            System.out.println("===================================");
            System.out.println(e.getMessage());
            System.out.println("===================================");
        }
    }

    @Override
    public void bookInvestment(BookInvestmentRequest request, StreamObserver<GeneralResponse> responseObserver) {
        System.out.println("==================payload===============================");
        System.out.println(request);
        System.out.println("==================payload===============================");

        try {
            String response = "ok";
            String code = "200";

            ProductOuterClass.Product product1 = this.setupRequest.getProduct(request.getProductCode());
            System.out.println(product1);
            double balance = this.transactionRequest.accountBalance(request.getSettlementAccount(), "");

            Date start_date = new SimpleDateFormat("yyyy-MM-dd").parse(request.getStartDate());
            Date maturity_date = new SimpleDateFormat("yyyy-MM-dd").parse(request.getMaturityDate());
            long diffInMillis = Math.abs(start_date.getTime() - maturity_date.getTime());
            long group_days = TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS) + 1;


            String account_id = "";
            String request_code = "";
            String pid = "";
            String contact_phone = "";
            String td_pid = "";
            String td_acc_id = "";
            String td_name = "";
            String full_name = "";
            String term_deposit_acc = "";
            if (request.getSettlementAccount().startsWith("2")) {
                System.out.println("personal");
                GetCustomerByAccountResponsePojo settlement_account_request = this.customerServiceRequest.GetCustomerByAccount(request.getSettlementAccount(), "");
                customers.Customers.GetCustomerByAccountResponse settlement_account_p = settlement_account_request.getGetCustomerResponse();
                account_id = settlement_account_p.getId();
                request_code = settlement_account_request.getCode();
                pid = settlement_account_p.getProductsList().get(0).getProductId();
                contact_phone = settlement_account_request.getGetCustomerResponse().getContactPhoneNumber();

//                GetCustomerByAccountResponsePojo td_account_request = this.customerServiceRequest.GetCustomerByAccount(request.getAccountNumber(), "");
//                customers.Customers.GetCustomerByAccountResponse td_account = td_account_request.getGetCustomerResponse();
//                td_name =  td_account.getProductsList().get(0).getProductName().toLowerCase();
//                td_acc_id = td_account.getId();
//                td_pid = td_account.getProductsList().get(0).getProductId();
                full_name = (settlement_account_request.getGetCustomerResponse().getLastName() + " " + settlement_account_request.getGetCustomerResponse().getFirstName() + " " + settlement_account_request.getGetCustomerResponse().getMiddleName());
            } else {
                System.out.println("corporate");
                GetCustomerByAccountResponsePojo settlement_account_request1 = this.customerServiceRequest.GetCorporateCustomerByAccount(request.getSettlementAccount(), "");
                Customers.GetCorporateByAccountResponse settlement_account_c = settlement_account_request1.getGetCorporateByAccountResponse();
                account_id = settlement_account_c.getId();
                request_code = settlement_account_request1.getCode();
                pid = settlement_account_c.getProductsList().get(0).getProductId();
                contact_phone = settlement_account_request1.getGetCorporateByAccountResponse().getContactInfo().getContactPhoneNumber();

                System.out.println("==================get here==============");

//                GetCustomerByAccountResponsePojo loan_account_request = this.customerServiceRequest.GetCorporateCustomerByAccount(request.getAccountNumber(), "");
//                customers.Customers.GetCorporateByAccountResponse td_account = loan_account_request.getGetCorporateByAccountResponse();
//                td_name =  td_account.getProductsList().get(0).getProductName().toLowerCase();
//                td_acc_id = td_account.getId();
//                td_pid = td_account.getProductsList().get(0).getProductId();
//                System.out.println("td name: "+td_name);

                full_name = settlement_account_request1.getGetCorporateByAccountResponse().getCompanyName();
            }

            if (pid.isEmpty() || pid.isBlank()) {
                response = "invalid term deposit product";
                code = "400";
            } else if (request.getAmount() < Double.parseDouble(product1.getProductConfig().getMinimumDeposit())) {
                response = "amount less than minimum deposit";
                code = "400";
            } else if (balance < request.getAmount()) {
                response = "insufficient fund";
                code = "400";
            }
//        else if(!this.helper.doesCustomerExit(request.getCustomerId(),request.getSettlementAccount())) { //check if the customer exist
//            response = "customer doesn't exit1";
//            code = "404";
//        }
            else {

                String interest = "";
                System.out.println("product1.getProductConfig().getAllowLockIncrease(): s" + product1.getProductConfig().getAllowLockIncrease());
                if (product1.getProductConfig().getAllowLockIncrease().equals("TRUE") || product1.getProductConfig().getAllowLockIncrease().equals("true")) {
                    if (request.getLockinvestment()) {
                        System.out.println("the user has requested to lock" + request.getInterestRate() + "===" + product1.getProductConfig().getDefaultRate() + "====" + (Integer.parseInt(product1.getProductConfig().getDefaultRate()) + 1));
                        interest = request.getInterestRate().isEmpty() ? (Integer.parseInt(product1.getProductConfig().getDefaultRate()) + 1) + "" : (Integer.parseInt(request.getInterestRate()) + 1) + "";
                    } else {
                        interest = request.getInterestRate().isEmpty() ? product1.getProductConfig().getDefaultRate() : request.getInterestRate();
                    }
                } else {
                    interest = request.getInterestRate().isEmpty() ? product1.getProductConfig().getDefaultRate() : request.getInterestRate();
                }


                double expected_interest = request.getAmount() - this.helper.calculateBookPrincipal(request.getAmount(), Double.parseDouble(interest), group_days);

                Investment investment = new Investment();
                //save the investment
                investment.setInvestment_reason(request.getInvestmentReason());
                investment.setAmount(request.getAmount());
                investment.setCustomer_id(request.getCustomerId());
                investment.setFullname(request.getFullName());
                investment.setInterest_rate(interest);
                investment.setProduct_name(request.getProductName());
                investment.setProduct_terms(request.getProductTerms());
                investment.setSettlement_account(request.getSettlementAccount());
                investment.setStart_date(request.getStartDate());
                investment.setMaturity_date(request.getMaturityDate());
                investment.setTop_up_frequency(request.getTopUpFrequency());
                investment.setProduct_code(request.getProductCode());
                investment.setAllowTopup(product1.getProductConfig().getAutoTopUp().equalsIgnoreCase("true"));
                investment.setBranch(request.getBranch());
                investment.setPayment_mode(request.getPaymentMode());
                investment.setMandate_option(request.getMandateOption());
                investment.setIsechannel(request.getIsechannel());
                investment.setRsm(request.getEmployeeId().isBlank() ? "nVAULT" : request.getEmployeeId());
                investment.setLockinvestment(request.getLockinvestment());
                investment.setInterest_margin(Double.parseDouble(investment.getInterest_rate()) - Double.parseDouble(product1.getProductConfig().getDefaultRate()));
                investment.setStatus(Investment.Status.INIT);
                investment.setUpfront(request.getIsUpFront());
                investment.setAllow_monthly_interest(request.getAllowMonthlyInterest());
                investment.setExpected_interest(expected_interest);
                investment.setPer_day(expected_interest / group_days);
                investmentRepository.save(investment);
                investment.setCustomer_id(account_id);
                investment.setFullname(full_name);
                investment.setInterest_rate(interest);
                investment.setProduct_name(product1.getProductName());
                investment.setMinDeposit(Double.parseDouble(product1.getProductConfig().getMinimumDeposit()));
                investment.setPenalRate(Integer.parseInt(product1.getProductConfig().getPenalRate()));
                investment.setAllowTopup(Boolean.parseBoolean(product1.getProductConfig().getAutoTopUp()));
                investment.setNextTopDate(helper.findNNextDate(new Date(), investment.getTop_up_frequency()));
                investment.setTopUpAmount(request.getAmount());
                System.out.println("sending booking request");
                System.out.println(investment.getCustomer_id());
                System.out.println(investment.getProduct_code());


                if (request.getSettlementAccount().startsWith("2") || request.getSettlementAccount().startsWith("701")) {
                    term_deposit_acc = this.customerServiceRequest.addAccount(investment.getCustomer_id(), investment.getProduct_code());
                } else {
                    term_deposit_acc = this.customerServiceRequest.addAccountCorporate(investment.getCustomer_id(), investment.getProduct_code());
                }
//
                response = term_deposit_acc;
                investment.setAccount_number(term_deposit_acc);
                investment.setStatus(Investment.Status.PROCESS);
                investmentRepository.save(investment);

                if(!request.getEmployeeId().isEmpty()){
                    ProductOuterClass.Employee employee = setupRequest.allEmployee(request.getEmployeeId());
                    boolean isEmployee = (employee != null);
                    EmployeeDetails employeeDetails = isEmployee ? this.helper.extractEmployeeDetails(employee) : null;

                    assert employeeDetails != null;
                    investment.setEid(request.getEmployeeId());
                    investmentRepository.save(investment);

                    notificationServiceRequest.sendCustomNotification(
                            "Investment",
                            employeeDetails.supervisorId,
                            employee.getId(),
                            "Approval Request for investment: "+term_deposit_acc+"/"+request.getCustomerId(),
                            term_deposit_acc,
                            employeeDetails.supervisorEmail
                    );

                }

            }
            GeneralResponse generalResponse = GeneralResponse.newBuilder()
                    .setMessage(response)
                    .setCode(code)
                    .build();

            if (!code.equals("200")) {
                System.out.println(code);
                System.out.println(response);
                com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                        .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                        .setMessage(response)
                        .build();
                responseObserver.onError(StatusProto.toStatusRuntimeException(status));
            } else {
                responseObserver.onNext(generalResponse);
                responseObserver.onCompleted();
            }

        } catch (Exception e) {
            System.out.println(e);
            com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                    .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                    .setMessage("Something went wrong")
                    .build();
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
        }
    }

    @Override
    public void terminateInvestment(TerminateInvestmentRequest request, StreamObserver<GeneralResponse> responseObserver) {
        String response = "ok";
        String code = "200";

        Investment investment = !request.getIsechannel() ? this.investmentRepository
                .findBySettlementAccountAndAccountNumber(
                        request.getSettlementAccount(),
                        request.getTdAccount()
                ) : this.investmentRepository.findByAccountNumber(request.getTdAccount());


//        System.out.println(investment.getStatus().toString());
        if (investment == null) {
            response = "invalid investment";
            code = "400";
        } else if (investment.getStatus().equals(Investment.Status.TERMINATED)) {
            response = "investment has been previously terminated";
            code = "400";
        } else if (investment.getStatus().equals(Investment.Status.PROCESS)) {
            response = "investment has not been disused";
            code = "400";
        } else if (investment.getStatus().equals(Investment.Status.REJECTED)) {
            response = "investment has been previously rejected";
            code = "400";
        } else if (investment.isLockinvestment()) {
            response = "You cannot terminate a locked investment";
            code = "400";
        } else {

            TerminateRequest terminateRequest = new TerminateRequest();
            terminateRequest.setCustomer_id(request.getCustomerId());
            terminateRequest.setSettlement_account(request.getSettlementAccount());
            terminateRequest.setTd_account(request.getTdAccount());
            terminateRequest.setStatus(Investment.Status.INIT);
            terminateRequestRepository.save(terminateRequest);

            rabbitTemplate.convertAndSend("", "terminate-investment", terminateRequest);
            System.out.println("sending terminate request");
        }

        GeneralResponse generalResponse = GeneralResponse.newBuilder()
                .setMessage(response)
                .setCode(code)
                .build();

        if (!code.equals("200")) {
            com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                    .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                    .setMessage(response)
                    .build();
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
        } else {
            responseObserver.onNext(generalResponse);
            responseObserver.onCompleted();
        }


    }

    @Override
    public void updateInvestment(UpdateInvestmentRequest request, StreamObserver<GeneralResponse> responseObserver) {
        //check if the person wana top or wana change topup freq
        String td_account = request.getTdAccount();

        String response = "ok";
        String code = "200";

        Investment investment = this.investmentRepository.findByAccountNumber(td_account);
        if (investment == null) {
            response = "invalid investment";
            code = "400";
        }
        assert investment != null;
        Product product = this.helper.isProductTermDeposit(investment.getProduct_code());
        double amount = request.getAmount();
        String freq = request.getTopUpFrequency();

        if (freq.isEmpty()) { // the is amount top up
            GetCustomerByAccountResponsePojo getCustomerByAccountResponsePojo = this.customerServiceRequest.GetCustomerByAccount(investment.getSettlement_account(), "");
            double balance = this.transactionRequest.accountBalance(investment.getSettlement_account(), getCustomerByAccountResponsePojo.getGetCustomerResponse().getId());
            System.out.println(balance);
            if (request.getAmount() < product.getMinimunDeposit()) {
                response = "amount less than minimum deposit";
                code = "400";
            } else if (balance < request.getAmount()) {
                response = "insufficient fund";
                code = "400";
            } else {
                // book the topup
                TopUpInvestment topUpInvestment = new TopUpInvestment();
                topUpInvestment.setAmount(request.getAmount());
                topUpInvestment.setTdAccount(request.getTdAccount());
                topUpInvestment.setSettlement_account(investment.getSettlement_account());
                topUpInvestment.setStatus(Investment.Status.INIT);
                investment.setTopUpAmount(request.getAmount());
                investmentRepository.save(investment);
                topUpInvestmentRepository.save(topUpInvestment);
                rabbitTemplate.convertAndSend("", "top-up-investment", topUpInvestment);
                System.out.println("sending top-up investment request");

            }
        } else { // this is freq upddate

            UpdateInvestment updateInvestment = new UpdateInvestment();
            updateInvestment.setFreq(request.getTopUpFrequency());
            updateInvestment.setTdAccount(request.getTdAccount());
            updateInvestment.setStatus(Investment.Status.INIT);
            updateInvestmentRepository.save(updateInvestment);
            rabbitTemplate.convertAndSend("", "update-freq-investment", investment);
            System.out.println("sending top-up investment request");


        }

        GeneralResponse generalResponse = GeneralResponse.newBuilder()
                .setMessage(response)
                .setCode(code)
                .build();

        if (!code.equals("200")) {
            com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                    .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                    .setMessage(response)
                    .build();
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
        } else {
            responseObserver.onNext(generalResponse);
            responseObserver.onCompleted();
        }


    }

    @Override
    public void getPeriodList(PeriodListRequest request, StreamObserver<PeriodListResponse> responseObserver) {
        PeriodListResponse.Builder p = PeriodListResponse.newBuilder();
        p.addPeriods(period.newBuilder().setCode("001").setFrequency("Day(s)").build());
        p.addPeriods(period.newBuilder().setCode("002").setFrequency("Week(s)").build());
        p.addPeriods(period.newBuilder().setCode("003").setFrequency("Forthnight").build());
        p.addPeriods(period.newBuilder().setCode("004").setFrequency("Month(s)").build());
        PeriodListResponse periodListResponse = p.build();
        responseObserver.onNext(periodListResponse);
        responseObserver.onCompleted();
    }

    @Override
    public void investmentDetails(InvestmentDetailsRequest request, StreamObserver<InvestmentDetailsResponse> responseObserver) {

        try {
            Investment investment = investmentRepository.findByAccountNumber(request.getTdAccount());
            if (investment == null) {
                System.out.println("this is null invsment ");
                InvestmentDetailsResponse response = InvestmentDetailsResponse.newBuilder()
                        .setAccountNumber(request.getTdAccount())
                        .build();
                responseObserver.onNext(response);
                responseObserver.onCompleted();
            } else {
                Double accruedInterest = investmentAccrualsRepository.accruedInterest(investment.getAccount_number());
                System.out.println("=========accured=============");
                System.out.println(accruedInterest + " =>" + investment.getAccount_number());
                System.out.println("======================+++++++");

                List<InvestmentAccruals> accruals = investmentAccrualsRepository.findByTdaccount(request.getTdAccount());

                System.out.println("======================+++++++1");

                BalanceResponse investmentBal = this.transactionRequest.investmentBalance(investment);
//            daily_accural =



                InvestmentDetailsResponse response = InvestmentDetailsResponse.newBuilder()
                        .setAccountNumber(investment.getAccount_number())
                        .setCustomerId(investment.getCustomer_id())
                        .setInvestmentReason(investment.getInvestment_reason())
                        .setFullName(investment.getFullname())
                        .setCurrentBal(investmentBal.getEffectiveBalance())
                        .setInterestRate(investment.getInterest_rate())
                        .setProductName(investment.getProduct_name())
                        .setProductTerms(investment.getProduct_terms())
                        .setTopUpFrequency(investment.getTop_up_frequency())
                        .setStartDate(investment.getStart_date().trim())
                        .setMaturityDate(investment.getMaturity_date())
                        .setPrincipalDuel(investmentBal.getEffectiveBalance())
                        .setInterestDue(accruedInterest != null ? accruedInterest : 0)
                        .setLastDepositAmount(investmentBal.getLastCreditAmount())
                        .setLastDepositDate(investmentBal.getLastCreditDate())
                        .setContract(investment.getStart_date().trim())
                        .setLockstatus(investment.isLockinvestment() ? "locked" : "unlock")
                        .setMargin(investment.getInterest_margin())
                        .setHolds(investmentBal.getHoldBal())
                        .setRsm(investment.getRsm() != null ? investment.getRsm() : "")
                        .setAccuruedThrough(accruals.size() > 0 ? (accruals.get(accruals.size() - 1).getTrandate() + "") : "None")
                        .setPerdiem(investmentBal.getEffectiveBalance() * ((double) 1 / 365) * ((double) Double.parseDouble(investment.getInterest_rate()) / 100))
                        .setIsUpfront(investment.isUpfront())
                        .setWithholdingTax((accruedInterest != null ? accruedInterest : 0) * ((double) 10 / 100))
                        .setTotalPayout(investmentBal.getEffectiveBalance() + (accruedInterest != null ? accruedInterest : 0) - (accruedInterest != null ? accruedInterest : 0) * ((double) 10 / 100))
                        .build();
                responseObserver.onNext(response);
                responseObserver.onCompleted();
            }


        } catch (Exception e) {
            com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                    .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                    .setMessage("Something went wrong")
                    .build();
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
            System.out.println("===============++====================");
            System.out.println(e.getMessage());
            System.out.println("===============++===================");
            System.out.println(e);
        }

    }

    @Override
    public void calInterest(CalInterestRequest request, StreamObserver<CalInterestResponse> responseObserver) {

        double daily_interest = 0;
        double acrude_interest = 0;
        double amount = request.getAmount();
        System.out.println("=============Top up ==============");
        System.out.println(request);
        System.out.println("=============Top up ==============");
        try {


            boolean is_echannel = request.getIsechannel();
            long group_days = request.getProductGroupDays();

            Date start_date = new SimpleDateFormat("yyyy-MM-dd").parse(request.getStartDate());
            Date maturity_date = new SimpleDateFormat("yyyy-MM-dd").parse(request.getMaturityDate());

            long diffInMillis = Math.abs(start_date.getTime() - maturity_date.getTime());
            long diff = TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS) + 1;

            System.out.println("==============date diff============");
            System.out.println(diff);
            if (is_echannel) {
                group_days = request.getTopUpFrequency() == 1 ? diff - 1 : diff;
            }
            System.out.println("==============date diff============");
            int interest = request.getInterestRate();
            boolean has_freq = request.getHasFreq();
            double res []= this.helper.InterestCalculation(has_freq, request.getAmount(), interest, group_days, request.getTopUpFrequency());
            acrude_interest = res[0];
            if (acrude_interest == 0) {
                daily_interest = amount * ((double) 1 / 365) * ((double) interest / 100);
                acrude_interest = daily_interest * group_days;
            }

            if (request.getIsUpfront()) {
                System.out.println("");
                acrude_interest = request.getAmount() - this.helper.calculateBookPrincipal(request.getAmount(), interest, group_days);
            }
            amount =res[1];
            System.out.println("amount: "+amount);

        } catch (Exception e) {
            com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                    .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                    .setMessage("Something went wrong")
                    .build();
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
            System.out.println("===================================");
            System.out.println(e.getMessage());
            System.out.println("===================================");
            System.out.println(e);
        }

        CalInterestResponse calInterestResponse = CalInterestResponse.newBuilder()
                .setInterest(acrude_interest)
                .setDateDue(request.getMaturityDate())
                .setMaturityAmt(request.getIsUpfront() ? amount : (amount + acrude_interest))
                .setTotalInvestmentAmt(amount)
                .setWithholdTax((0.1 * acrude_interest))
                .setPayoutAmt(request.getIsUpfront() ? amount : amount + acrude_interest - (0.1 * acrude_interest))
                .build();

        responseObserver.onNext(calInterestResponse);
        responseObserver.onCompleted();
    }

    @Override
    public void disburseInvestment(DisburseInvestmentRequest request, StreamObserver<GeneralResponse> responseObserver) {
        String response = "ok";
        String code = "200";


        System.out.println("here==================");
        //check investment
        Investment investment = investmentRepository.findByAccountNumber(request.getTdAccount());

        String eid = request.getEid();


        if (investment == null) {
            response = "invalid investment";
            code = "400";
        } else if (investment.getStatus().equals(Investment.Status.TERMINATED)) {
            response = "investment has been  terminated";
            code = "400";
        } else if (investment.getStatus().equals(Investment.Status.REJECTED)) {
            response = "investment has been previously rejected";
            code = "400";
        } else if (investment.getStatus().equals(Investment.Status.DISBURSED)) {
            response = "investment has been previously disbursed";
            code = "400";
        } else if (!investment.getRsm().equals("nVAULT") && investment.getRsm().equals(request.getEid())){
            response = "Initiator cannot approve";
            code = "400";
        } else if(eid.equals(investment.getEid()) && !investment.getEid().isEmpty()){
            response = "Initiator cannot approve";
            code = "400";
        }

        GeneralResponse generalResponse = GeneralResponse.newBuilder()
                .setMessage(response)
                .setCode(code)
                .build();

        if (!code.equals("200")) {
            com.google.rpc.Status status = com.google.rpc.Status.newBuilder()
                    .setCode(com.google.rpc.Code.INTERNAL.getNumber())
                    .setMessage(response)
                    .build();
            responseObserver.onError(StatusProto.toStatusRuntimeException(status));
        } else {
            DisburstRequest disburstRequest = new DisburstRequest();
            disburstRequest.setIsechannel(request.getIsechannel());
            disburstRequest.setAmount(investment.getAmount());
            disburstRequest.setCustomer_id(request.getCustomerId());
            disburstRequest.setSettlement_account(request.getSettlementAccount());
            disburstRequest.setStatus(DisburstRequest.Status.INIT);
            disburstRequest.setTd_account(request.getTdAccount());

            disburseRequestRepository.save(disburstRequest);
            rabbitTemplate.convertAndSend("", "disburse-investment", disburstRequest);
            System.out.println("sending disburse request");
            responseObserver.onNext(generalResponse);
            responseObserver.onCompleted();

        }


    }


    @Override
    public void investmentAccruals(investmentAccrualsRequest request, StreamObserver<investmentAccrualsResponse> responseObserver) {
        System.out.println("==========investmentAccrualsRequest=========");
        System.out.println(request);
        AccurralRequest accurralRequest = new AccurralRequest();
        accurralRequest.setStatus(AccurralRequest.Status.INIT);
        accurralRequest.setRequestId((System.currentTimeMillis() * 1000) + "");
        accurralRequest.setEod(request.getEod());
        accurralRequest.setEom(request.getIsEom());
        accurralRequestRepository.save(accurralRequest);

        rabbitTemplate.convertAndSend("", "init-accural", accurralRequest);

        System.out.println("submitted request for " + accurralRequest.getRequestId());
        investmentAccrualsResponse response = investmentAccrualsResponse.newBuilder()
                .setMessage(accurralRequest.getRequestId())
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();

    }

    @Override
    public void migrage(migrateRequest request, StreamObserver<migrateResponse> responseObserver) {


    }


    @Override
    public void invAccuralStatus(AccuralStatusRequest request, StreamObserver<Response> responseObserver) {
        String message = "";
        try {
            message =
                    accurralRequestRepository.findByRequestId(request.getRequestId()).getStatus().toString();

        } catch (Exception exception) {
            System.out.println(exception.toString());
            Response response = Response.newBuilder().setMessage(exception.toString()).setCode("400").build();
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        }
        Response response = Response.newBuilder().setMessage(message).setCode("200").build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getAccrualsByDate(AccrualsByDateRequest request, StreamObserver<AccrualsByDateResponse> responseObserver) {
        try {
            // Parse date from request
            String inputDate = request.getDate();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date valueDate = sdf.parse(inputDate);

            // Pagination
            int page = request.getPage();
            int pageSize = request.getPageSize();
            Pageable pageable = PageRequest.of(page, pageSize);

            // Query DB
            Page<InvestmentAccruals> accrualsPage = investmentAccrualsRepository.findByValuedate(valueDate, pageable);

            // Build response
            AccrualsByDateResponse.Builder responseBuilder = AccrualsByDateResponse.newBuilder()
                    .setTotalItems(accrualsPage.getTotalElements())
                    .setTotalPages(accrualsPage.getTotalPages())
                    .setCurrentPages(accrualsPage.getNumber());

            // Map to proto objects
            accrualsPage.getContent().forEach(accrual -> {
                Accrual accrualProto = Accrual.newBuilder()
                        .setTdAccount(accrual.getTdaccount())
                        .setInterest(accrual.getAmount())
                        .build();
                responseBuilder.addAccruals(accrualProto);
            });

            // Send response
            responseObserver.onNext(responseBuilder.build());
            responseObserver.onCompleted();

        } catch (ParseException e) {
            responseObserver.onError(new IllegalArgumentException("Invalid date format. Expected yyyy-MM-dd."));
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }
}
