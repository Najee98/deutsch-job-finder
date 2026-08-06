package com.najee.deutsch_job_finder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DeutschJobFinderApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeutschJobFinderApplication.class, args);
	}

}
