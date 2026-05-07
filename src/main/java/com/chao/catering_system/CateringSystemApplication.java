package com.chao.catering_system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

@MapperScan("com.chao.catering_system.mapper")
public class CateringSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(CateringSystemApplication.class, args);
	}
}
