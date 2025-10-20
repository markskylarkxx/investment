package com.neptune.cba.Investment;

import com.neptune.cba.Investment.Services.InvestmentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication


//@SpringBootApplication(
//		exclude = {
//				DataSourceAutoConfiguration.class,
//				HibernateJpaAutoConfiguration.class,
//				JpaRepositoriesAutoConfiguration.class
//		}
//)
public class InvestmentApplication {

	@Value("${spring.datasource.url}")
	private static String  datasource;
	@Autowired
	private ApplicationContext context;
	public static void main(String[] args) {
		SpringApplication.run(InvestmentApplication.class, args);
		System.out.println("==============datasource===================");
		System.out.println(datasource);
		System.out.println("its about to start cbainvestment:v2.6.5");
	}


	@Bean
	public String checkInvestmentServiceBean() {
		try {
			InvestmentServiceImpl service = context.getBean(InvestmentServiceImpl.class);
			System.out.println("=== INVESTMENT SERVICE BEAN FOUND: " + (service != null) + " ===");
			return "checked";
		} catch (Exception e) {
			System.out.println("=== INVESTMENT SERVICE BEAN NOT FOUND: " + e.getMessage() + " ===");
			return "not-found";
		}
	}

}
	