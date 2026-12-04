/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mac
 */
public class Truck extends Vehicle {
    public Truck() {
        super("Truck", 210.0, 110.0, 95.0);
        setWidth(50);
        setHeight(24);
    }

    @Override
    public void onCollision() {
        slowDown(0.85);
    }

    @Override
    public String getSpecialEffect() {
        return "Heavy armor: barely slowed down by obstacles.";
    }
}