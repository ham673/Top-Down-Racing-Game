/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author mora
 */

   

public abstract class TrackObject {
    private double x;
    private double y;
    private double width;
    private double height;
    private boolean active;

    public TrackObject(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.active = true;
    }

    public abstract void applyEffect(Vehicle v);

    public boolean intersects(Vehicle v) {
        if (!active) {
            return false;
        }
        return v.getX() < x + width &&
               v.getX() + v.getWidth() > x &&
               v.getY() < y + height &&
               v.getY() + v.getHeight() > y;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}


