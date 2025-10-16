package com.neptune.cba.Investment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InvestmentApplication {

	@Value("${spring.datasource.url}")
	private static String  datasource;
	public static void main(String[] args) {
		SpringApplication.run(InvestmentApplication.class, args);
		System.out.println("==============datasource===================");
		System.out.println(datasource);
		System.out.println("its about to start cbainvestment:v2.6.5");
	}

}
	