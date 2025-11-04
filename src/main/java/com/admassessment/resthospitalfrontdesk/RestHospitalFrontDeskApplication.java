package com.admassessment.resthospitalfrontdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
@ConfigurationPropertiesScan("specialist.yml")
public class RestHospitalFrontDeskApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestHospitalFrontDeskApplication.class, args);
	}

}
