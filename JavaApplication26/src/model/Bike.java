/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mac
 */
public class Bike extends Vehicle {
    public Bike() {
        super("Bike", 270.0, 150.0, 200.0);
        setWidth(30);
        setHeight(14);
    }

    @Override
    public void onCollision() {
        slowDown(0.3);
    }

    @Override
    public String getSpecialEffect() {
        return "Superior handling, but hitting obstacles costs a lot of speed.";
    }
}
