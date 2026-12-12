/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computer;

/**
 *
 * @author mansor
 */
public abstract class Storage {
    private int Capacity;
private int UCapacity=0;
private String username;

    public Storage(int Capacity, int UCapacity, String username) {
        this.Capacity = Capacity;
        this.UCapacity = UCapacity;
        this.username = username;
    }

    public Storage(int Capacity, String username) {
        if ((Capacity>0) && username!=null){
        this.Capacity = Capacity;
        this.username = username;}
        
    }

    public Storage() {
    }
    
    

    public void setUCapacity(int UCapacity) {
        this.UCapacity = UCapacity;
    }

    
    
    public int getCapacity() {
        return Capacity;
    }

    
    public int getUCapacity() {
        return UCapacity;
    }

    
    
    public String getUsername() {
        return username;
    }
    
    
    
public void amemory()
    {
        System.out.println("avalibal space is :" + (Capacity-UCapacity));
    }



  public boolean storedata(double a) {
    if (a > 0 && UCapacity + a <= Capacity) {
        UCapacity += a;
        return true;
    } else {
        System.out.println("No space available or invalid amount!");
        return false;
    }
}
  
  
  
  
  
  
   public boolean removedata(double a) {
    if (a > 0 && a <= UCapacity) {
        UCapacity -= a;
        return true;
    } else {
        System.out.println("Invalid amount! Not enough used space.");
        return false;
    }
}
   
   
   
   
    public void disstorage()
    {
        System.out.println("avalibal space is :" + (Capacity-UCapacity)+" GB");
        System.out.println("capacity is :"+Capacity+" GB");
        System.out.println("used memory is :" + (UCapacity)+" GB");
    }
    public abstract void readData();
    public abstract void writeData();
}
