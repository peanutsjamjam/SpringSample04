package com.example.springsample04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 何も書かないと、このクラスのパッケージ (com.example.springsample04) の下しか探さない。
 * SpringSample03 の部品 (com.example.springsample03 の @Service など) も
 * 見つけてもらうために、scanBasePackages に両方のパッケージを書いている。
 */
@SpringBootApplication(scanBasePackages = { "com.example.springsample04", "com.example.springsample03" })
public class SpringSample04Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringSample04Application.class, args);
	}

}
