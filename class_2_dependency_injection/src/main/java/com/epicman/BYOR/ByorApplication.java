package com.epicman.BYOR;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ByorApplication {

    public static void main(String[] args) {
        ApplicationContext applicationContext = SpringApplication.run(ByorApplication.class, args);

        Robot robot = applicationContext.getBean(Robot.class);
        robot.run();
    }

}
