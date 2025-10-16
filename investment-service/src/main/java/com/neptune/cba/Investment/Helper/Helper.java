package com.neptune.cba.Investment.Helper;

import com.neptune.cba.Investment.Entiies.Investment;
import com.neptune.cba.Investment.Pojo.*;
import com.neptune.cba.Investment.Repositories.InvestmentAccrualsRepository;
import com.neptune.cba.Investment.Requests.CustomerServiceRequest;
import com.neptune.cba.Investment.Requests.SetupRequest;
import com.neptune.cba.transaction.balance.BalanceResponse;
import com.neptune.cba.transaction.balance.BulkBalanceResponse;
import customers.Customers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import setup.ProductOuterClass;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class Helper {

    private static final long MILLIS_IN_A_DAY = 1000 * 60 * 60 * 24;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final SetupRequest setupRequest;
    @Autowired
    InvestmentAccrualsRepository investmentAccrualsRepository;
    private final CustomerServiceRequest customerServiceRequest;
    public Helper(SetupRequest setupRequest, CustomerServiceRequest customerServiceRequest){
        this.setupRequest = setupRequest;
        this.customerServiceRequest = customerServiceRequest;
    }

    public Product isProductTermDeposit(String p_code){
            System.out.println("p_code:"+p_code);
            String response = "no_id" ;
            ProductOuterClass.Product single_prod =null;
            Product newproduct = new Product();
            try {
                List<ProductOuterClass.Product> products = this.setupRequest.getProducts();

                for (ProductOuterClass.Product product: products){
                    System.out.println(product.getProductCode()+"====="+p_code);
                    if(product.getProductCode().equals(p_code)){
                        if(this.setupRequest.getProduct(product.getId()).getLedgersList().get(0).getGlClass().getClassName().contains("TERM DEPOSIT")){
                           response = product.getId();
                            single_prod =product;
                        }
                        if(this.setupRequest.getProduct(product.getId()).getLedgersList().get(1).getGlClass().getClassName().contains("TERM DEPOSIT")){
                            response = product.getId();
                            single_prod =product;
                        }
                        if(this.setupRequest.getProduct(product.getId()).getLedgersList().get(2).getGlClass().getClassName().contains("TERM DEPOSIT")){
                            response = product.getId();
                            single_prod =product;
                        }
                    }

                }
                newproduct.setProduct_id(response);
                newproduct.setMinimunDeposit(Double.parseDouble(single_prod.getProductConfig().getMinimumDeposit()));
            }catch (Exception e){
                System.out.println("==============get product =============");
                System.out.println(e);
                return newproduct;
            }


            return newproduct;
    }

    public boolean doesCustomerExit(String customer_id, String account){
        System.out.println(customer_id);
        System.out.println(account);
        boolean response = false;
        GetCustomerByAccountResponsePojo settlement_account_request = this.customerServiceRequest.GetCustomerByAccount(account,"");;
        Customers.GetCustomerByAccountResponse settlement_account =  settlement_account_request.getGetCustomerResponse();
        System.out.println(settlement_account.getId());
        if(settlement_account.getId().equals(customer_id)){
            response = true;
        }
        return response;
    }

    public Date findNNextDate(Date date, String freq)
    {
        int N=0;
        switch (freq){
            case "001":
                N =1;
                break;
            case "002":
                N=7;
                break;
            case "003":
                N=14;
                break;
            case "004":
                N=30;
                break;
        }
        return new Date(date.getTime() + MILLIS_IN_A_DAY*N);
    }


    public String DateBefore(String dateString){
        // Define the date format of the input string

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // Parse the string into a LocalDate object
        LocalDate currentDate = LocalDate.parse(dateString, dateFormatter);
        // Set the number of days to subtract
        System.out.println(currentDate);
        int daysToSubtract = 1; // For example
        // Subtract the specified number of days
        LocalDate dateBefore = currentDate.minusDays(daysToSubtract);
        // Print the date before
        System.out.println("Date before ====> " + daysToSubtract + " days: " + dateBefore +"==="+currentDate);
        return dateBefore.toString();
    }
    public String DateNow(String dateString){
        // Define the date format of the input string

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // Parse the string into a LocalDate object
        LocalDate currentDate = LocalDate.parse(dateString, dateFormatter);
        // Set the number of days to subtract
        System.out.println(currentDate);
        int daysToSubtract = 0; // For example
        // Subtract the specified number of days
        LocalDate dateBefore = currentDate.minusDays(daysToSubtract);
        // Print the date before
        System.out.println("Date before ====> " + daysToSubtract + " days: " + dateBefore +"==="+currentDate);
        return dateBefore.toString();
    }
    public  long findDaysBetween(String date1, String date2) {
        LocalDate d1 = LocalDate.parse(date1, FORMATTER);
        LocalDate d2 = LocalDate.parse(date2, FORMATTER);

        return Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }


    public ProductAcura findorCreateProductAcura(List<ProductAcura> groupProduct, String code){
        ProductAcura newproductAcura = null;
        if(groupProduct!=null){
            for (ProductAcura productAcura: groupProduct) {
                System.out.println("code1: "+productAcura.getCode() +" code2: "+code);
                if(productAcura.getCode().equals(code)){
                    newproductAcura=productAcura;
                }
            }
        }else{
            System.out.println("groupProduct is null");
        }

        if(newproductAcura==null){
            newproductAcura = new ProductAcura();
            newproductAcura.setCode(code);
            AccuralList accuralList= new AccuralList();
            List<SingleAcura> singleAcuras = new ArrayList<>();
            accuralList.setData(singleAcuras);
            newproductAcura.setData(accuralList);
        }
        return  newproductAcura;
    }

    public double accuredInstrest(String accountNo){
        double accruedInterest =0;
        try {
              accruedInterest  = investmentAccrualsRepository.accruedInterest(accountNo);
        }catch (Exception e){
            return accruedInterest;
        }
        return accruedInterest;

    }

    public String getNewAccount(String oldAccount, List<customers.Customers.AccountNumber> accountNumbers){
        System.out.println("old account"+ oldAccount);

        for(customers.Customers.AccountNumber account: accountNumbers){
            if(account.getOldAccountNo().equals("00"+oldAccount)){
                return account.getAccountNumber();
            }
        }
        return "not found";
    }

    public Map<String, Double> getAccountEffectiveBalanceMap(BulkBalanceResponse bulkBalanceResponse) {
        // Initialize a map to hold account numbers and their effective balances
        Map<String, Double> accountBalanceMap = new HashMap<>();

        if (bulkBalanceResponse != null) {
            // Iterate through each BalanceResponse and add to the map
            for (BalanceResponse balanceResponse : bulkBalanceResponse.getBalanceResponseList()) {
                accountBalanceMap.put(balanceResponse.getAccountNumber(), balanceResponse.getEffectiveBalance());
            }
        } else {
            System.out.println("BulkBalanceResponse is null, unable to create account balance map.");
        }

        return accountBalanceMap;
    }

    public String ConvertDate(String date){
        String new_date = "";
        String [] date_split = date.split(" ");

        new_date = "20"+date_split[2]+"-"+month2num(date_split[1])+"-"+(Integer.parseInt(date_split[0])<10? ("0"+date_split[0]):date_split[0]);

        return new_date;

    }
    public Date findNextDay(Date date) {
        return new Date(date.getTime() + MILLIS_IN_A_DAY);
    }

    public String month2num(String month){
        String num = "";
        if(month.equals("Jan")){
            num ="01";
        }
        if(month.equals("Feb")){
            num ="02";
        }
        if(month.equals("Mar")){
            num ="03";
        }
        if(month.equals("Apr")){
            num ="04";
        }
        if(month.equals("May")){
            num ="05";
        }
        if(month.equals("Jun")){
            num ="06";
        }


        if(month.equals("Jul")){
            num ="07";
        }
        if(month.equals("Aug")){
            num ="08";
        }
        if(month.equals("Sep")){
            num ="09";
        }
        if(month.equals("Oct")){
            num ="10";
        }
        if(month.equals("Nov")){
            num ="11";
        }
        if(month.equals("Dec")){
            num ="12";
        }
        return num;
    }


    public static String generateTransactionId(String senderBankCode) {
        // Get current date and time
        LocalDateTime now = LocalDateTime.now();
        // Format the date and time according to the specified format
        String formattedDateTime = now.format(DateTimeFormatter.ofPattern("yyMMddHHmmss"));
        System.out.println("=========formattedDateTime=============");
        System.out.println(formattedDateTime);
        System.out.println("=========formattedDateTime=============");

        // Generate a random 12-character unique number
        String uniqueNumber = generateRandomNumber();
        System.out.println("=========uniqueNumber=============");
        System.out.println(uniqueNumber);
        System.out.println("=========uniqueNumber=============");

        // Construct the transaction ID
        StringBuilder transactionIdBuilder = new StringBuilder();
        transactionIdBuilder.append(
                senderBankCode.substring(
                        0,
                        Math.min(
                                senderBankCode.length(),
                                6))); // Ensure sender bank code is not longer than 6 characters
        //        transactionIdBuilder.append(formattedDateTime.substring(0, 8)); // Take only the first
        // 8 characters of the formatted date and time
        transactionIdBuilder.append(
                formattedDateTime); // Take only the first 8 characters of the formatted date and time
        transactionIdBuilder.append(
                uniqueNumber.substring(
                        0,
                        Math.min(
                                uniqueNumber.length(),
                                12))); // Ensure unique number is not longer than 12 characters

        return transactionIdBuilder.toString();
    }

    private static String generateRandomNumber() {
        Random random = new Random();
        StringBuilder randomNumber = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            randomNumber.append(random.nextInt(10)); // Generate random digit (0-9)
        }
        return randomNumber.toString();
    }

    public double[] InterestCalculation(Boolean has_freq, double amount, double interest, long group_days, int topUpFreq){
        double acrude_interest = 0;
        double daily_interest = 0;
        double principal = amount; // Initial principal amount
        double [] res = new double[2];


        if(!has_freq){
            System.out.println("has no freq");
            daily_interest =  amount *((double) 1 /365) * ((double) interest /100);
            acrude_interest = daily_interest * group_days;
        }else {
            int updatePeriod = 1; // Period in days to update the principal
            int maxMultiplier = 0; // Maximum multiplier for principal

            if (topUpFreq == 2) {
                updatePeriod = 7; // Period in days to update the principal
                maxMultiplier = 52; // Maximum multiplier for principal
            }else if (topUpFreq == 3) {
                updatePeriod = 14; // Period in days to update the principal
                maxMultiplier = 26; // Maximum multiplier for principal
            }else if (topUpFreq ==4){
                updatePeriod = 30; // Period in days to update the principal
                maxMultiplier = 12; // Maximum multiplier for principal
            }


            if(topUpFreq == 1){
                System.out.println("get there 1111");
                for(int day = 1; day <= group_days; day++){
                    System.out.println("using princpal: "+ principal );
                    acrude_interest += principal * ((double) interest / 100) * (1.0 / 365);
                    System.out.println("acrude_interest: "+ acrude_interest);
                    principal = principal+amount;
                }
                System.out.println("get there 1111b");
            }else{
                System.out.println("get there 2222");
                for (int day = 1; day <= group_days; day++) {
                    // Update principal every 'updatePeriod' days, but skip the first day
                    if ((day - 1) % updatePeriod == 0 && (day - 1) != 0 ) {
                        // Cap the principal at incrementAmount * maxMultiplier
                        principal = Math.min(principal + amount, amount * maxMultiplier);
                    }
                    // Accumulate daily interest
                    acrude_interest += principal * ((double) interest / 100) * (1.0 / 365);
                }

                System.out.println("get there 2222b");
            }


            // Final accumulated interest after 365 days
            System.out.printf("Total Interest: %.2f%n", acrude_interest);
        }

        res[0]= acrude_interest;
        res[1]= (has_freq && topUpFreq ==1  ||  has_freq && topUpFreq ==2 )?principal-amount: principal;
        return res;
    }

    public  double calculateBookPrincipal(double principal, double annualRate, long tenorInDays) {
        double rateFraction = (annualRate * tenorInDays) / (100.0 * 365);
        return principal / (1 + rateFraction);
    }

    public EmployeeDetails extractEmployeeDetails(ProductOuterClass.Employee employee) {
        String super_phone;
        String super_email;
        String super_id;
        System.out.println("employee.getIsAvailable() " + "/"+ employee.getSupervisionsList().get(0).getSupervisor().getEmail()+"/" +employee.getSupervisionsList().get(0).getSupervisor().getIsAvailable());
        if(!employee.getSupervisionsList().get(0).getSupervisor().getIsAvailable()){
            // get the supervisor of the supervisor
            ProductOuterClass.Employee Supper = setupRequest.allEmployee(employee.getSupervisionsList().get(0).getSupervisor().getId());
            System.out.println("===================supper=====================");
            System.out.println(Supper);
            System.out.println("===================supper=====================");
            super_phone = Supper.getSupervisionsList().get(0).getSupervisor().getPhoneNumber();
            super_email = Supper.getSupervisionsList().get(0).getSupervisor().getEmail();
            super_id = Supper.getSupervisionsList().get(0).getSupervisor().getId();

        }else{
            super_phone = employee.getSupervisionsList().get(0).getSupervisor().getPhoneNumber();
            super_email = employee.getSupervisionsList().get(0).getSupervisor().getEmail();
            super_id = employee.getSupervisionsList().get(0).getSupervisor().getId();
        }
        System.out.println(super_phone+"/"+super_email+"/"+super_id);
        return new EmployeeDetails(
                employee.getAuthorizationLevel(),
                super_phone,
                super_email,
                super_id,
                this.safeParseDouble(employee.getLimit().getDepositDebitLimit()),
                this.safeParseDouble(employee.getLimit().getDepositCreditLimit()),
                this.safeParseDouble(employee.getLimit().getGlCreditLimit()),
                employee.getCanForcePost(),
                employee.getHasPostingRight()


        );
    }
    private double safeParseDouble(String value) {
        try {
            return (value != null && !value.isEmpty()) ? Double.parseDouble(value) : 0.0;
        } catch (NumberFormatException e) {
            return 0.0; // Default value if parsing fails
        }
    }

}
