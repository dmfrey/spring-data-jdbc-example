package com.broadcom.springconsulting.spring_data_jdbc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories;

@SpringBootApplication
public class SpringDataJdbcApplication {

	public static void main( String[] args ) {

		SpringApplication.run( SpringDataJdbcApplication.class, args );

    }

}
