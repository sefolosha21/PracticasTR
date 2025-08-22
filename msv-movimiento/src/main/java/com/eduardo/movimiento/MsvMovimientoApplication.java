package com.eduardo.movimiento;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication(scanBasePackages = {"com.eduardo.movimiento","com.eduardo.commonp"})
public class MsvMovimientoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvMovimientoApplication.class, args);
	}

}
