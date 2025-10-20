package com.neptune.cba.Investment.Config;

import com.neptune.cba.Investment.Repositories.*;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.mockito.Mockito;

@Configuration
@ConditionalOnProperty(name = "spring.profiles.active", havingValue = "test")
public class TestConfig {

    @Bean
    @Primary
    public InvestmentRepository investmentRepository() {
        return Mockito.mock(InvestmentRepository.class);
    }

    @Bean
    @Primary
    public InvestmentAccrualsRepository investmentAccrualsRepository() {
        return Mockito.mock(InvestmentAccrualsRepository.class);
    }

    @Bean
    @Primary
    public TransactionRepository transactionRepository() {
        return Mockito.mock(TransactionRepository.class);
    }

    @Bean
    @Primary
    public AccurralRequestRepository accurralRequestRepository() {
        return Mockito.mock(AccurralRequestRepository.class);
    }

    @Bean
    @Primary
    public DisburseRequestRepository disburseRequestRepository() {
        return Mockito.mock(DisburseRequestRepository.class);
    }

    @Bean
    @Primary
    public TerminateRequestRepository terminateRequestRepository() {
        return Mockito.mock(TerminateRequestRepository.class);
    }

    @Bean
    @Primary
    public TopUpInvestmentRepository topUpInvestmentRepository() {
        return Mockito.mock(TopUpInvestmentRepository.class);
    }

    @Bean
    @Primary
    public UpdateInvestmentRepository updateInvestmentRepository() {
        return Mockito.mock(UpdateInvestmentRepository.class);
    }

}