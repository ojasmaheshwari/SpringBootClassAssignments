package com.epicman.BYOC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ByocApplication {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(ByocApplication.class, args);

        Computer computer = applicationContext.getBean(Computer.class);
        computer.run();
	}

}
