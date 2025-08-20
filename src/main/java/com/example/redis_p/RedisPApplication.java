package com.example.redis_p;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class RedisPApplication {

	public static void main(String[] args) {
		SpringApplication.run(RedisPApplication.class, args);
	}

}
