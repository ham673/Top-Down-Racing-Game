/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author 3mmar Elmetwally
 */


import java.util.ArrayList;
import java.util.List;

public class Track {
    private double width;
    private double height;
    private double startX1;
    private double startY1;
    private double startX2;
    private double startY2;
    private double startAngle;
    private int totalLaps;
    private List<Checkpoint> checkpoints;

    public Track(double width, double height, int totalLaps) {
        this.width = width;
        this.height = height;
        this.totalLaps = totalLaps;
        this.startX1 = 150;
        this.startY1 = 100;
        this.startX2 = 150;
        this.startY2 = 140;
        this.startAngle = 0;
        this.checkpoints = new ArrayList<>();
        setupDefaultCheckpoints();
    }

    private void setupDefaultCheckpoints() {
        checkpoints.add(new Checkpoint(0, 450, 70, 30, 110));
        checkpoints.add(new Checkpoint(1, 750, 250, 120, 30));
        checkpoints.add(new Checkpoint(2, 450, 450, 30, 110));
        checkpoints.add(new Checkpoint(3, 180, 70, 30, 110));
    }

    public void updateVehicleProgress(Vehicle v) {
        int nextIndex = v.getCurrentCheckpointIndex();
        if (nextIndex < checkpoints.size()) {
            Checkpoint target = checkpoints.get(nextIndex);
            if (target.isReachedBy(v)) {
                if (nextIndex == checkpoints.size() - 1) {
                    v.incrementLap();
                    v.setCurrentCheckpointIndex(0);
                } else {
                    v.setCurrentCheckpointIndex(nextIndex + 1);
                }
            }
        }
    }

    public void enforceBoundaries(Vehicle v) {
        if (v.getX() < 40) {
            v.setX(40);
            v.slowDown(0.7);
        }
        if (v.getX() + v.getWidth() > width - 40) {
            v.setX(width - 40 - v.getWidth());
            v.slowDown(0.7);
        }
        if (v.getY() < 40) {
            v.setY(40);
            v.slowDown(0.7);
        }
        if (v.getY() + v.getHeight() > height - 40) {
            v.setY(height - 40 - v.getHeight());
            v.slowDown(0.7);
        }
    }

    public boolean hasFinishedRace(Vehicle v) {
        return v.getCurrentLap() > totalLaps;
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getStartX1() { return startX1; }
    public double getStartY1() { return startY1; }
    public double getStartX2() { return startX2; }
    public double getStartY2() { return startY2; }
    public double getStartAngle() { return startAngle; }
    public int getTotalLaps() { return totalLaps; }
    public void setTotalLaps(int totalLaps) { this.totalLaps = totalLaps; }
    public List<Checkpoint> getCheckpoints() { return checkpoints; }
}
