package com.example.springsample04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * このクラスのパッケージ (com.example.springsample04) の下にある
 * @Controller や @Service を Spring が探して使ってくれる。
 */
@SpringBootApplication
public class SpringSample04Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringSample04Application.class, args);
	}

}
