package com.example.demo_es25_10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication(exclude = {
        org.springframework.boot.autoconfigure.jmx.JmxAutoConfiguration.class
})
public class DemoEs2510Application {

	public static void main(String[] args) {
		SpringApplication.run(DemoEs2510Application.class, args);
	}

}
