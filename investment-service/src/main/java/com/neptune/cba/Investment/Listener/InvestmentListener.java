package com.neptune.cba.Investment.Listener;

import com.neptune.cba.Investment.Entiies.*;
import com.neptune.cba.Investment.Helper.Helper;
import com.neptune.cba.Investment.Pojo.*;
import com.neptune.cba.Investment.Repositories.*;
import com.neptune.cba.Investment.Requests.CustomerServiceRequest;
import com.neptune.cba.Investment.Requests.SetupRequest;
import com.neptune.cba.Investment.Requests.TransactionRequest;
import com.neptune.cba.investment.investmentAccrualsRequest;
import com.neptune.cba.investment.investmentAccrualsResponse;
import com.neptune.cba.transaction.balance.BalanceResponse;
import com.neptune.cba.transaction.balance.BulkBalanceResponse;
import com.rabbitmq.client.Channel;
import io.grpc.protobuf.StatusProto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;
import setup.ProductOuterClass;

import java.text.SimpleDateFormat;
import java.util.*;

@Service
@Slf4j
public class InvestmentListener {

    private CustomerServiceRequest customerServiceRequest;
    private TransactionRequest transactionRequest;

    private SetupRequest setupRequest;

    @Autowired
    Helper helper;

    @Autowired
    InvestmentRepository investmentRepository;

    @Autowired
    AccurralRequestRepository accurralRequestRepository;

    @Autowired
    InvestmentAccrualsRepository investmentAccrualsRepository;

    @Autowired
    DisburseRequestRepository disburseRequestRepository;

    @Autowired
    TopUpInvestmentRepository topUpInvestmentRepository;
    @Autowired
    UpdateInvestmentRepository updateInvestmentRepository;

    public InvestmentListener(
            CustomerServiceRequest customerServiceRequest,
            TransactionRequest transactionRequest,
            SetupRequest setupRequest

    ){
        this.customerServiceRequest =  customerServiceRequest;
        this.transactionRequest = transactionRequest;
        this.setupRequest = setupRequest;
    }
    @RabbitListener(queues = {"book-investment"})
    public void onBookInvestment(Investment request, Channel channel,
                                 @Header(AmqpHeaders.DELIVERY_TAG) long tag) {
        System.out.println("about to book investment");
        // get account number for the investment
        System.out.println(request);
        try {
            if(request.isIsechannel()){ //get customer details
                System.out.println("this is from  eChannel");
                GetCustomerByAccountResponsePojo getCustomerByAccountResponsePojo =  this.customerServiceRequest.GetCustomerByAccount(request.getSettlement_account(),"");
                request.setCustomer_id(getCustomerByAccountResponsePojo.getGetCustomerResponse().getId());
                request.setFullname(getCustomerByAccountResponsePojo.getGetCustomerResponse().getLastName() + " "+getCustomerByAccountResponsePojo.getGetCustomerResponse().getFirstName()+ " "+getCustomerByAccountResponsePojo.getGetCustomerResponse().getMiddleName());
//                this.setupRequest.getProduct()

                ProductOuterClass.Product product = this.setupRequest.getProduct(request.getProduct_code());
                System.out.println("==========pid======"+product.getId()+"==========pid======"+product.getInterestRate()+"======"+product.getProductName());;
                request.setInterest_rate(product.getProductConfig().getDefaultRate());
                request.setProduct_name(product.getProductName());
//                request.setPid(product.getId());
                request.setMinDeposit(Double.parseDouble(product.getProductConfig().getMinimumDeposit()));
                request.setPenalRate(Integer.parseInt(product.getProductConfig().getPenalRate()));
                request.setAllowTopup(Boolean.parseBoolean(product.getProductConfig().getAutoTopUp()));
                request.setNextTopDate(helper.findNNextDate(new Date(),request.getTop_up_frequency()));
                request.setTopUpAmount(request.getAmount());
                System.out.println(product);
                this.investmentRepository.save(request);
            }

            // get product

            String term_deposit_acc = this.customerServiceRequest.addAccount(request.getCustomer_id(), request.getProduct_code());
            request.setAccount_number(term_deposit_acc);
            request.setStatus(Investment.Status.PROCESS);
            this.investmentRepository.save(request);

        }catch (Exception e){
            System.out.println(e);
        }
    }
    @RabbitListener(queues = {"terminate-investment"})
    public void onTerminateInvestment(TerminateRequest request, Channel channel,
                                      @Header(AmqpHeaders.DELIVERY_TAG) long tag) {
        try {
            if(request.isIsechannel()){ //get customer details
                System.out.println("this is from  eChannel");
                GetCustomerByAccountResponsePojo getCustomerByAccountResponsePojo =  this.customerServiceRequest.GetCustomerByAccount(request.getSettlement_account(),"");
                request.setCustomer_id(getCustomerByAccountResponsePojo.getGetCustomerResponse().getId());
//                this.setupRequest.getProduct()
            }
            Investment investment = this.investmentRepository.findByAccountNumber(request.getTd_account());
            this.transactionRequest.terminateinvestment(investment);
            this.customerServiceRequest.setAccountInActive(investment.getAccount_number());
        }catch (Exception e){
            System.out.println("========================terminate-investment listen error======================");
            System.out.println(e.getMessage());
            System.out.println("========================terminate-investment listen error======================");
        }finally {
//            channel
        }
    }

    @RabbitListener(queues = {"top-up-investment"})
    public void onTopUpInvestment(TopUpInvestment request, Channel channel,
                                  @Header(AmqpHeaders.DELIVERY_TAG) long tag) {
        try {
            request.setStatus(Investment.Status.PROCESS);
            Investment investment = investmentRepository.findByAccountNumber(request.getTdAccount());
            this.transactionRequest.disburseinvestment(investment,false);
            request.setStatus(Investment.Status.APPROVED);
            topUpInvestmentRepository.save(request);

            System.out.println(request);
        }catch (Exception e){

        }
    }

    @RabbitListener(queues = {"update-freq-investment"})
    public void onUpdateFreqInvestment(UpdateInvestment request, Channel channel,
                                       @Header(AmqpHeaders.DELIVERY_TAG) long tag) {
        try {
            request.setStatus(Investment.Status.PROCESS);
            Investment investment = investmentRepository.findByAccountNumber(request.getTdAccount());
            investment.setNextTopDate(helper.findNNextDate(new Date(),request.getFreq()));
            investment.setTop_up_frequency(request.getFreq());
            request.setStatus(Investment.Status.APPROVED);
            updateInvestmentRepository.save(request);
            investmentRepository.save(investment);
            System.out.println(request);
        }catch (Exception e){
            System.out.println(e);
        }
    }

    @RabbitListener(queues = {"disburse-investment"})
    public void onDisburseInvestment(DisburstRequest request,Channel channel,
                                     @Header(AmqpHeaders.DELIVERY_TAG) long tag ){

        try {
            System.out.println("processing disburse-investment...");
            Investment investment = investmentRepository.findByAccountNumber(request.getTd_account());
            if(investment.getStatus().equals(Investment.Status.PROCESS)) {
                this.transactionRequest.disburseinvestment(investment,true);
                investment.setStatus(Investment.Status.DISBURSED);
                System.out.println("===============investment has been disbursed========");
                this.investmentRepository.save(investment);
                System.out.println("===============investment has been disbursed========");
                request.setStatus(DisburstRequest.Status.APPROVED);
                disburseRequestRepository.save(request);
            }else if(investment.getStatus().equals(Investment.Status.DISBURSED)){
                System.out.println("already disbursed");
            }
        }catch (Exception e){
            System.out.println(e);
        }

    }




    @RabbitListener(queues = {"init-accural"})
    public void onAccural (AccurralRequest request, Channel channel,
                           @Header(AmqpHeaders.DELIVERY_TAG) long tag){
        try {
            System.out.println("init-accural" +request.getRequestId());
            AccurralRequest accurralRequest = accurralRequestRepository.findByRequestId(request.getRequestId());
            accurralRequest.setStatus(AccurralRequest.Status.PROCESS);
            accurralRequestRepository.save(accurralRequest);

            List<Investment> investments =  investmentRepository.findByStatus(Investment.Status.DISBURSED);
            //select all investment
            //check each if investment is active, drop accural
            System.out.println("about to call bulk transaction");
            BulkBalanceResponse bulkBal = this.transactionRequest.BulkBal(investments);
            System.out.println("finished bulk transaction");

            Map<String, Double> invBalances=  this.helper.getAccountEffectiveBalanceMap(bulkBal);

            double daily_accural  = 0.0;
            System.out.println("investmentAccruals");
            System.out.println(investments);
            GroupProduct groupProduct = new GroupProduct();
            groupProduct.setGroupProduct(null);

            Calendar calendar = Calendar.getInstance();

            // Get year, month, and day
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1; // Months are 0-based
            int day = calendar.get(Calendar.DAY_OF_MONTH);
            String today = request.getEod();  //= (year+"-"+(month>9?month:"0"+month)+"-"+(day>9?day:"0"+day));

//            BalanceResponse bal = this.transactionRequest.investmentBalance(investments.get(0));
            if(!investments.isEmpty()){
                System.out.println("==========================");
                System.out.println("Investment is not null");
                System.out.println("==========================");
                for(Investment inv : investments){
//                    BalanceResponse bal = this.transactionRequest.investmentBalance(inv);
//                    daily_accural =  bal.getEffectiveBalance() *((double) 1 /365) *( Double.parseDouble(inv.getInterest_rate()) /100);
                    double balance = invBalances.getOrDefault(inv.getAccount_number(),0.0);
                    daily_accural = inv.isUpfront()? inv.getPer_day() :  balance *((double) 1 /365) *( Double.parseDouble(inv.getInterest_rate()) /100);
                    InvestmentAccruals investmentAccruals = new InvestmentAccruals();
                    investmentAccruals.setAmount(daily_accural);
                    investmentAccruals.setTdaccount(inv.getAccount_number().trim());
                    investmentAccruals.setAccount(inv.getAccount_number().trim());
                    investmentAccruals.setProductCode(inv.getProduct_code());
                    investmentAccruals.setTrandate(new Date());
                    investmentAccruals.setValuedate(new SimpleDateFormat("yyyy-MM-dd").parse(accurralRequest.getEod()));
                    System.out.println("NextTopUp: "+inv.getNextTopDate());
                    System.out.println("allow top up"+inv.isAllowTopup()+" "+inv.getProduct_code());
                    investmentAccrualsRepository.save(investmentAccruals);
                    System.out.println("===============dates=================");


                    System.out.println(today);
                    System.out.println(inv.getStart_date());

                    System.out.println("....................................");
                    System.out.println(inv.getAccount_number());
                    System.out.println(balance);
                    System.out.println(inv.getStatus());
                    System.out.println("....................................");


                    SingleAcura singleAcura = new SingleAcura();
                    singleAcura.setInvestmentId(inv.getAccount_number());
                    singleAcura.setAccurrudeInterest(daily_accural);
                    singleAcura.setSettleAccount(inv.getSettlement_account());
                    singleAcura.setPrincipal(balance);
                    singleAcura.setUpfront(inv.isUpfront());
                    singleAcura.setMonthly(inv.isAllow_monthly_interest());

                    System.out.println("================Eod Date=================");
                    System.out.println(inv.getMaturity_date());
                    String date_arry [] =  inv.getMaturity_date().split("/");
                    System.out.println(date_arry.length);
                    System.out.println(inv.getNextTopDate().toString());
                    String matured_date = "";
                    String next_top_up = (inv.getNextTopDate().toString().split(" "))[0];
                    if(date_arry.length==3){
                        matured_date = date_arry[2]+"-"+date_arry[0]+"-"+date_arry[1];
                    }else {
                        matured_date =inv.getMaturity_date();
                    }

                    if(matured_date.contains("T")){
                        matured_date = (matured_date.split("T"))[0];
                    }

                    System.out.println("today:"+today);
                    System.out.println("matured_date:"+matured_date);
                    System.out.println("matured_date_before:"+helper.DateBefore(matured_date));
                    System.out.println("matured_date_before:"+helper.DateNow(matured_date));
                    System.out.println("=================matured_date==============");
                    long days_diff = this.helper.findDaysBetween(inv.getStart_date(),today);
                    System.out.println("days_diff: "+days_diff + (days_diff % 30));
                    if(days_diff % 30 ==29  &&  days_diff>0  && inv.isAllow_monthly_interest()){
                        singleAcura.setCanPayInterest(true);
                        System.out.println("Monthly interest Yet unpaid: "+investmentAccrualsRepository.accruedInterest(singleAcura.getInvestmentId()));
                        singleAcura.setAccrudeYetUnpaid(investmentAccrualsRepository.accruedInterest(singleAcura.getInvestmentId()));
                        InvestmentAccruals MonthlyInterestPaid = new InvestmentAccruals();
                        MonthlyInterestPaid.setAmount(investmentAccrualsRepository.accruedInterest(singleAcura.getInvestmentId())*-1);
                        MonthlyInterestPaid.setTdaccount(inv.getAccount_number().trim());
                        MonthlyInterestPaid.setAccount(inv.getAccount_number().trim());
                        MonthlyInterestPaid.setProductCode(inv.getProduct_code());
                        MonthlyInterestPaid.setTrandate(new Date());
                        MonthlyInterestPaid.setValuedate(new SimpleDateFormat("yyyy-MM-dd").parse(accurralRequest.getEod()));
                        investmentAccrualsRepository.save(MonthlyInterestPaid);
                    }
                    if(today.equals((helper.DateNow(matured_date)))){
                        System.out.println("===================today=======================");
                        singleAcura.setCanTerminate(true);
                        inv.setStatus(Investment.Status.TERMINATED);
                        singleAcura.setMaturedInterest(investmentAccrualsRepository.accruedInterest(inv.getAccount_number()));
                        investmentRepository.save(inv);
                        this.customerServiceRequest.setAccountInActive(inv.getAccount_number());

                    }else if(today.equals((next_top_up))){
                        singleAcura.setAllowTopUp(inv.isAllowTopup());
                        singleAcura.setTopUpAmount(inv.getTopUpAmount());
                        inv.setNextTopDate(helper.findNNextDate(new Date(),inv.getTop_up_frequency()));
                        investmentRepository.save(inv);
                        System.out.println("===================Not Today=======================");
                    }
                    System.out.println("=============dates===================");
                    ProductAcura newproductAcuraExist =null;
                    boolean isProductCodeExist =false;
                    if(groupProduct.getGroupProduct()!=null){
                        for (ProductAcura productAcura: groupProduct.getGroupProduct()) {
                            if (productAcura.getCode().equals(inv.getProduct_code())) {
                                isProductCodeExist = true;
                                newproductAcuraExist =productAcura;
                                break;
                            }
                        }
                    }

                    if(!isProductCodeExist){
                        //create a new product accurral
                        ProductAcura newproductAcura = new ProductAcura();
                        AccuralList accuralList= new AccuralList();
                        List<SingleAcura> singleAcuras = new ArrayList<>();
                        singleAcuras.add(singleAcura);
                        accuralList.setData(singleAcuras);
                        newproductAcura.setData(accuralList);
                        newproductAcura.setCode(inv.getProduct_code());
                        if(groupProduct.getGroupProduct()==null){
                            List<ProductAcura> productAcuras = new ArrayList<>();
                            productAcuras.add(newproductAcura);
                            groupProduct.setGroupProduct(productAcuras);
                        }else{
                            groupProduct.getGroupProduct().add(newproductAcura);
                        }
                    }else{
                        newproductAcuraExist.getData().getData().add(singleAcura);
                    }
                }

                for (ProductAcura productAcura: groupProduct.getGroupProduct()) {
                    System.out.println("+=============================+");
                    System.out.println("Code:"+productAcura.getCode());
                    System.out.println("+=============================+");
                    for ( SingleAcura accuralList : productAcura.getData().getData()) {
                        System.out.println("+++++++++++++++++++++++++++");
                        System.out.println(accuralList.getInvestmentId());
                        System.out.println(accuralList.getAccurrudeInterest());
                        System.out.println("+++++++++++++++++++++++++++");
                    }
                }

                System.out.println("about submitted all");
                this.transactionRequest.submitDailyAccural(groupProduct,request.isEom());
                System.out.println("submitted all");
                accurralRequest.setStatus(AccurralRequest.Status.APPROVED);
                accurralRequestRepository.save(accurralRequest);
            }


        }catch (Exception e){
            System.out.println("============investmentAccruals==============");
            System.out.println(e);
            System.out.println("============investmentAccruals==============");

        }
    }

}
