/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computer;

/**
 *
 * @author mansor
 */
public class SSD extends Storage{

    public SSD(int Capacity, String username) {
        super(Capacity, username);
    }
    
    
    
    
    
    
    
    @Override
    public void readData() {
        System.out.println("SSD reading at 500 MB/s");
    }

   
    @Override
    public void writeData() {
         System.out.println("SSD writing at 400 MB/s");
    }
    
}
