/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computer;

/**
 *
 * @author mansor
 */
public class Cpu {
     private String model;
    private int cores;
    private double ClockSpeed;
    private int Accumulator;
    private int ProgramC;

    public Cpu(String model, int cores, double ClockSpeed, int Accumulator, int ProgramC) {
        if (cores >0&&ClockSpeed>0&&Accumulator>=0&&ProgramC>=0){
        this.model = model;
        this.cores = cores;
        this.ClockSpeed = ClockSpeed;
        this.Accumulator = Accumulator;
        this.ProgramC = ProgramC;
        }
        else System.out.println("invlid input");
    }

    public Cpu() {
    }

    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeed() {
        return ClockSpeed;
    }

    public int getAccumulator() {
        return Accumulator;
    }

    public int getProgramC() {
        return ProgramC;
    }

   public void resetRegisters(){
    Accumulator = 0;
    ProgramC = 0;
}

   
    
    public void discpu()
    {
        System.out.println("model :"+model);
        System.out.println("cores :"+cores);
        System.out.println("clock speed : "+ClockSpeed);
        System.out.println("Accumulator :"+Accumulator);
        System.out.println("ProgramCounter :"+ProgramC);
    }
}
