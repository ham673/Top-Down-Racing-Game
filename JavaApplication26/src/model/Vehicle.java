/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author User
 */



public abstract class Vehicle {
    private String name;
    private double x;
    private double y;
    private double width;
    private double height;

    private double speed;
    private double maxSpeed;
    private double acceleration;
    private double handling;
    private double angle;

    private int currentLap;
    private int currentCheckpointIndex;

    private double boostTimer;
    private double speedMultiplier;
    private double slipTimer;

    public Vehicle(String name, double maxSpeed, double acceleration, double handling) {
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;
        this.speed = 0;
        this.angle = 0;
        this.currentLap = 1;
        this.currentCheckpointIndex = 0;
        this.boostTimer = 0;
        this.speedMultiplier = 1.0;
        this.slipTimer = 0;
        this.width = 40;
        this.height = 20;
    }

    public abstract void onCollision();
    public abstract String getSpecialEffect();

    public void update(double deltaTime, boolean accelerating, boolean braking, boolean turningLeft, boolean turningRight) {
        if (boostTimer > 0) {
            boostTimer -= deltaTime;
            if (boostTimer <= 0) {
                speedMultiplier = 1.0;
            }
        }

        if (slipTimer > 0) {
            slipTimer -= deltaTime;
        }

        double effectiveMaxSpeed = maxSpeed * speedMultiplier;

        if (accelerating) {
            speed += acceleration * deltaTime;
            if (speed > effectiveMaxSpeed) {
                speed = effectiveMaxSpeed;
            }
        } else if (braking) {
            speed -= acceleration * 1.5 * deltaTime;
            if (speed < -effectiveMaxSpeed / 2.0) {
                speed = -effectiveMaxSpeed / 2.0;
            }
        } else {
            if (speed > 0) {
                speed = Math.max(0, speed - (acceleration * 0.5 * deltaTime));
            } else if (speed < 0) {
                speed = Math.min(0, speed + (acceleration * 0.5 * deltaTime));
            }
        }

        if (slipTimer <= 0 && Math.abs(speed) > 5) {
            double reverseFactor = (speed < 0) ? -1 : 1;
            if (turningLeft) {
                angle -= handling * deltaTime * reverseFactor;
            }
            if (turningRight) {
                angle += handling * deltaTime * reverseFactor;
            }
        }

        double radians = Math.toRadians(angle);
        x += Math.cos(radians) * speed * deltaTime;
        y += Math.sin(radians) * speed * deltaTime;
    }

    public void applyBoost(double multiplier, double duration) {
        this.speedMultiplier = multiplier;
        this.boostTimer = duration;
        this.speed = Math.min(maxSpeed * multiplier, this.speed + 50);
    }

    public void applySlip(double duration) {
        this.slipTimer = duration;
    }

    public void slowDown(double factor) {
        this.speed *= factor;
    }

    public String getName() { return name; }
    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
    public double getWidth() { return width; }
    public void setWidth(double width) { this.width = width; }
    public double getHeight() { return height; }
    public void setHeight(double height) { this.height = height; }
    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = Math.max(-maxSpeed / 2, Math.min(speed, maxSpeed * speedMultiplier)); }
    public double getMaxSpeed() { return maxSpeed; }
    public double getAcceleration() { return acceleration; }
    public double getHandling() { return handling; }
    public double getAngle() { return angle; }
    public void setAngle(double angle) { this.angle = angle; }
    public int getCurrentLap() { return currentLap; }
    public void incrementLap() { this.currentLap++; }
    public int getCurrentCheckpointIndex() { return currentCheckpointIndex; }
    public void setCurrentCheckpointIndex(int index) { this.currentCheckpointIndex = index; }
    public boolean isSlipping() { return slipTimer > 0; }
    public boolean isBoosted() { return boostTimer > 0; }

    public void resetForNewRace(double startX, double startY, double startAngle) {
        this.x = startX;
        this.y = startY;
        this.angle = startAngle;
        this.speed = 0;
        this.currentLap = 1;
        this.currentCheckpointIndex = 0;
        this.boostTimer = 0;
        this.speedMultiplier = 1.0;
        this.slipTimer = 0;
    }
}