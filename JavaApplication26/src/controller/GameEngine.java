/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */

package controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import model.Boost;
import model.Obstacle;
import model.OilSpill;
import model.Track;
import model.TrackObject;
import model.Vehicle;
import view.RaceScene;
import view.WinnerPopup;

public class GameEngine {
    private Track track;
    private Vehicle player1;
    private Vehicle player2;
    private List<TrackObject> trackObjects;
    private RaceScene raceScene;
    private Set<KeyCode> activeKeys;
    private AnimationTimer timer;
    private long lastUpdate;
    private double elapsedTime;
    private boolean raceOver;
    private Runnable onRestart;
    private Runnable onMainMenu;

    public GameEngine(Vehicle p1, Vehicle p2, int totalLaps, Runnable onRestart, Runnable onMainMenu) {
        this.player1 = p1;
        this.player2 = p2;
        this.onRestart = onRestart;
        this.onMainMenu = onMainMenu;
        this.track = new Track(900, 555, totalLaps);
        this.raceScene = new RaceScene(900, 600);
        this.activeKeys = new HashSet<>();
        this.trackObjects = new ArrayList<>();

        setupPositions();
        setupTrackObjects();
        setupControls(raceScene.getScene());
    }

    private void setupPositions() {
        player1.reset(track.getStartX1(), track.getStartY1(), track.getStartAngle());
        player2.reset(track.getStartX2(), track.getStartY2(), track.getStartAngle());
    }

    private void setupTrackObjects() {
        trackObjects.add(new Obstacle(350, 75, 35, 35));
        trackObjects.add(new Obstacle(550, 440, 35, 35));
        trackObjects.add(new Boost(520, 95, 30, 30));
        trackObjects.add(new Boost(320, 445, 30, 30));
        trackObjects.add(new OilSpill(740, 180, 40, 30));
        trackObjects.add(new OilSpill(100, 320, 40, 30));
    }

    private void setupControls(Scene scene) {
        scene.setOnKeyPressed(e -> activeKeys.add(e.getCode()));
        scene.setOnKeyReleased(e -> activeKeys.remove(e.getCode()));
    }

    public void start() {
        lastUpdate = System.nanoTime();
        elapsedTime = 0;
        raceOver = false;

        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double deltaTime = (now - lastUpdate) / 1_000_000_000.0;
                lastUpdate = now;
                if (deltaTime > 0.05) deltaTime = 0.05;
                update(deltaTime);
                raceScene.render(track, trackObjects, player1, player2, elapsedTime);
            }
        };
        timer.start();
    }

    private void update(double dt) {
        if (raceOver) return;
        elapsedTime += dt;

        boolean p1Up = activeKeys.contains(KeyCode.W);
        boolean p1Down = activeKeys.contains(KeyCode.S);
        boolean p1Left = activeKeys.contains(KeyCode.A);
        boolean p1Right = activeKeys.contains(KeyCode.D);

        boolean p2Up = activeKeys.contains(KeyCode.UP);
        boolean p2Down = activeKeys.contains(KeyCode.DOWN);
        boolean p2Left = activeKeys.contains(KeyCode.LEFT);
        boolean p2Right = activeKeys.contains(KeyCode.RIGHT);

        player1.update(dt, p1Up, p1Down, p1Left, p1Right);
        player2.update(dt, p2Up, p2Down, p2Left, p2Right);

        track.enforceBoundaries(player1);
        track.enforceBoundaries(player2);

        handleObjectCollisions(player1);
        handleObjectCollisions(player2);

        track.updateVehicleProgress(player1);
        track.updateVehicleProgress(player2);

        if (track.hasFinishedRace(player1)) {
            endRace("Player 1", player1.getName());
        } else if (track.hasFinishedRace(player2)) {
            endRace("Player 2", player2.getName());
        }
    }

    private void handleObjectCollisions(Vehicle v) {
        for (TrackObject obj : trackObjects) {
            if (obj.intersects(v)) {
                obj.applyEffect(v);
            }
        }
    }

    private void endRace(String winnerLabel, String vehicleName) {
        raceOver = true;
        timer.stop();
        WinnerPopup.display(winnerLabel, vehicleName, onRestart, onMainMenu);
    }

    public Scene getScene() { return raceScene.getScene(); }
}

