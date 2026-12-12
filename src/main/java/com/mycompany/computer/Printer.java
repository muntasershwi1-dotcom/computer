/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.computer;

/**
 *
 * @author mansor
 */
public class Printer implements Connectable {

    private String model;
    private boolean connected;

    public Printer(String model) {
        this.model = model;
        this.connected = false;
    }

    @Override
    public void connect() {
        if (!connected) {
            connected = true;
            System.out.println(model + " connected!");
        } else {
            System.out.println(model + " is already connected!");
        }
    }

    @Override
    public void disconnect() {
        if (connected) {
            connected = false;
            System.out.println(model + " disconnected!");
        } else {
            System.out.println(model + " is already disconnected!");
        }
    }

    @Override
    public String toString() {
        return "Printer{" + "model=" + model + ", connected=" + connected + '}';
    }
    
}
