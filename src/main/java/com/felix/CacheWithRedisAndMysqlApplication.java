package com.felix;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CacheWithRedisAndMysqlApplication {

	public static void main(String[] args) {
		SpringApplication.run(CacheWithRedisAndMysqlApplication.class, args);
	}

}
