/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computer;

/**
 *
 * @author mansor
 */
public class Ram {
    private int Capacity;
    private int UsedMemory;
    public Ram(int Capacity) {
        if (Capacity >0){
        this.Capacity = Capacity;
        UsedMemory = 0;
        }
        else System.out.println("invalid capacity!");
    }

    public Ram() {
    }

    public int getCapacity() {
        return Capacity;
    }

    public int getUsedMemory() {
        return UsedMemory;
    }

    public void setUsedMemory(int UsedMemory) {
        if (UsedMemory >= 0 && UsedMemory <= Capacity){
        this.UsedMemory = UsedMemory;
        }
        else System.out.println("invalid! must be less than capacity");
    }

    public void resetUsedMemory() {
        this.UsedMemory =0;
    }

    public void amemory()
    {
        System.out.println("avalibal memory is :" + (Capacity-UsedMemory));
    }
    public void disram()
    {
        System.out.println("avalibal memory is :" + (Capacity-UsedMemory)+" GB");
        System.out.println("capacity is :"+Capacity+" GB");
        System.out.println("used memory is :" + (UsedMemory)+" GB");
    }
    public boolean allmem(double a) {
    if (a > 0 && (UsedMemory + a) <= Capacity) {
        UsedMemory += a;
        return true;
    } else {
        System.out.println("Invalid allocation! Not enough available memory.");
        return false;
    }
}
   
  public boolean relmem(double a) {
    if (a > 0 && a <= UsedMemory) {
        UsedMemory -= a;
        return true;
    } else {
        System.out.println("Invalid release! Not enough used memory.");
        return false;
    }
}
}
    

