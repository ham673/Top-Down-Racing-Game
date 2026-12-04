/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mora
 */


public class Boost extends TrackObject {
    private double multiplier;
    private double duration;

    public Boost(double x, double y, double width, double height) {
        super(x, y, width, height);
        this.multiplier = 1.4;
        this.duration = 2.0;
    }

    @Override
    public void applyEffect(Vehicle v) {
        v.applyBoost(multiplier, duration);
    }
}
