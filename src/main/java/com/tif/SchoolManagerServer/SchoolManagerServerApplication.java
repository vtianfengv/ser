package com.tif.SchoolManagerServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.tif.SchoolManagerServer")
public class SchoolManagerServerApplication {
	public static void main(String[] args)
	{
		SpringApplication.run(SchoolManagerServerApplication.class, args);
	}
}