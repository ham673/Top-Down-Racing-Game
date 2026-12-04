/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mac
 */
public class SportsCar extends Vehicle {
    public SportsCar() {
        super("Sports Car", 320.0, 180.0, 140.0);
    }

    @Override
    public void onCollision() {
        slowDown(0.5);
        applySlip(0.6);
    }

    @Override
    public String getSpecialEffect() {
        return "High top speed & acceleration, but loses control easily on impact.";
    }
}


