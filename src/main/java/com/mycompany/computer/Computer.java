/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computer;

/**
 *
 * @author mansor
 */
public class Computer {
    private Cpu cpu;
    private Ram ram;
    private Storage storage;
    private String model;
    private boolean powerstate;

    public Computer() {
    this.cpu = new Cpu();
    this.ram = new Ram();
    this.storage = new Storage();
}

    public Computer(Cpu cpu, Ram ram, Storage storage, String model) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.model = model;
    }
    
    public void on(){this.powerstate = true;};
    public void off(){this.powerstate = false;};
    public void discom()
    {
        System.out.println("cpu :"+cpu.getModel());
        System.out.println("ram :"+ram.getCapacity());
        System.out.println("storage"+storage.getCapacity());
        if(powerstate == true){
        System.out.println("computer is ON");}
        else System.out.println("computer is OFF");
        
    }

    public Cpu getCpu() {
        return cpu;
    }
    public Ram getRam() {
    return ram;
    }

    public Storage getStorage() {
    return storage;
    }

    public String getModel() {
        return model;
    }

    public boolean isPowerstate() {
        return powerstate;
    }
    
    
}
