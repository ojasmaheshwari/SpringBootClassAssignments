package com.epicman.BYOR;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Robot {
    @Autowired
    private Sensor sensor;

    @Autowired
    private Motor motor;

    @Autowired
    private AIChip aiChip;

    public Robot(Sensor sensor, Motor motor, AIChip aiChip) {
        this.sensor = sensor;
        this.motor = motor;
        this.aiChip = aiChip;
    }

    public void run() {
        sensor.start();
        motor.start();
        aiChip.start();

        System.out.println("Robot started");
    }
}
