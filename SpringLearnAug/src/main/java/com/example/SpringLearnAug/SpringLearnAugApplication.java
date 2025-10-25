package com.example.SpringLearnAug;

import  org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.SpringLearnAug")
@EntityScan(basePackages = "com.example.SpringLearnAug")

public class SpringLearnAugApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringLearnAugApplication.class, args);



	}
}
