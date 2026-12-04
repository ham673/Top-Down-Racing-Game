/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author 3mmar Elmetwally
 */


public class Checkpoint {
    private int index;
    private double x;
    private double y;
    private double width;
    private double height;

    public Checkpoint(int index, double x, double y, double width, double height) {
        this.index = index;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean isReachedBy(Vehicle v) {
        return v.getX() < x + width &&
               v.getX() + v.getWidth() > x &&
               v.getY() < y + height &&
               v.getY() + v.getHeight() > y;
    }

    public int getIndex() { return index; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
}
