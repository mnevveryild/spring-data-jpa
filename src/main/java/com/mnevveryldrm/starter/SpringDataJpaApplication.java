package com.mnevveryldrm.starter;

import com.mnevveryldrm.configuration.GlobalProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = {"com.mnevveryldrm"})
@ComponentScan(basePackages = {"com.mnevveryldrm"})
@EnableJpaRepositories(basePackages = {"com.mnevveryldrm"})
@EnableConfigurationProperties(value = GlobalProperties.class)
public class SpringDataJpaApplication {


	public static void main(String[] args) {
		SpringApplication.run(SpringDataJpaApplication.class, args);
	}

}