package com.eduardo.region;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.eduardo.region","com.eduardo.commonp"})
public class MsvRegionApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvRegionApplication.class, args);
	}

}
