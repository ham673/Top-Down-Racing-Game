/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mora
 */


public class OilSpill extends TrackObject {
    private double slipDuration;

    public OilSpill(double x, double y, double width, double height) {
        super(x, y, width, height);
        this.slipDuration = 1.0;
    }

    @Override
    public void applyEffect(Vehicle v) {
        v.applySlip(slipDuration);
    }
}
