/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author User
 */


public class FormulaCar extends Vehicle {
    public FormulaCar() {
        super("Formula Car", 350.0, 210.0, 170.0);
    }

    @Override
    public void onCollision() {
        slowDown(0.25);
        applySlip(0.8);
    }

    @Override
    public String getSpecialEffect() {
        return "Fastest vehicle on the track, but extremely fragile on collision.";
    }
}
    

