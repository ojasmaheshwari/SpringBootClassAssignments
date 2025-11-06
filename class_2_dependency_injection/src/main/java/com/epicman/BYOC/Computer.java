package com.epicman.BYOC;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Computer {

    @Autowired
    private CPU cpu;

    @Autowired
    private RAM ram;

    @Autowired
    private Storage storage;

    public Computer(CPU cpu, RAM ram, Storage storage) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public void run() {
        cpu.start();
        ram.start();
        storage.start();

        System.out.println("Computer started");
    }
}
