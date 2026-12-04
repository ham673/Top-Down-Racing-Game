/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mora
 */

   

public class Obstacle extends TrackObject {
    public Obstacle(double x, double y, double width, double height) {
        super(x, y, width, height);
    }

    @Override
    public void applyEffect(Vehicle v) {
        v.onCollision();
    }
}


