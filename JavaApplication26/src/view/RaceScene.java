/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */

    package view;

import java.util.List;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import model.Boost;
import model.Checkpoint;
import model.Obstacle;
import model.OilSpill;
import model.Track;
import model.TrackObject;
import model.Vehicle;

public class RaceScene {
    private Scene scene;
    private Canvas canvas;
    private GraphicsContext gc;
    private HUD hud;

    public RaceScene(double width, double height) {
        BorderPane root = new BorderPane();
        this.hud = new HUD();
        this.canvas = new Canvas(width, height - 45);
        this.gc = canvas.getGraphicsContext2D();

        root.setTop(hud);
        root.setCenter(canvas);
        this.scene = new Scene(root, width, height);
    }

    public void render(Track track, List<TrackObject> objects, Vehicle p1, Vehicle p2, double elapsedTime) {
        double w = canvas.getWidth();
        double h = canvas.getHeight();

        gc.setFill(Color.web("#2e7d32"));
        gc.fillRect(0, 0, w, h);

        gc.setFill(Color.web("#3a3a3a"));
        gc.fillRect(40, 40, w - 80, h - 80);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(4);
        gc.strokeRect(40, 40, w - 80, h - 80);

        gc.setFill(Color.web("#2e7d32"));
        gc.fillRect(220, 180, w - 440, h - 360);
        gc.setStroke(Color.WHITE);
        gc.strokeRect(220, 180, w - 440, h - 360);

        gc.setStroke(Color.YELLOW);
        gc.setLineWidth(3);
        gc.strokeLine(180, 40, 180, 180);

        for (Checkpoint cp : track.getCheckpoints()) {
            gc.setStroke(Color.rgb(255, 255, 255, 0.25));
            gc.setLineWidth(2);
            gc.strokeRect(cp.getX(), cp.getY(), cp.getWidth(), cp.getHeight());
        }

        for (TrackObject obj : objects) {
            if (!obj.isActive()) continue;
            if (obj instanceof Obstacle) {
                gc.setFill(Color.web("#d32f2f"));
                gc.fillRect(obj.getX(), obj.getY(), obj.getWidth(), obj.getHeight());
            } else if (obj instanceof Boost) {
                gc.setFill(Color.web("#00e5ff"));
                gc.fillOval(obj.getX(), obj.getY(), obj.getWidth(), obj.getHeight());
            } else if (obj instanceof OilSpill) {
                gc.setFill(Color.web("#111111"));
                gc.fillOval(obj.getX(), obj.getY(), obj.getWidth(), obj.getHeight());
            }
        }

        drawVehicle(p1, Color.web("#ff3d00"));
        drawVehicle(p2, Color.web("#2979ff"));

        hud.update(p1, p2, track.getTotalLaps(), elapsedTime);
    }

    private void drawVehicle(Vehicle v, Color color) {
        gc.save();
        double centerX = v.getX() + v.getWidth() / 2.0;
        double centerY = v.getY() + v.getHeight() / 2.0;
        gc.translate(centerX, centerY);
        gc.rotate(v.getAngle());

        gc.setFill(color);
        gc.fillRoundRect(-v.getWidth() / 2.0, -v.getHeight() / 2.0, v.getWidth(), v.getHeight(), 8, 8);

        gc.setFill(Color.WHITE);
        gc.fillRect(v.getWidth() / 2.0 - 8, -v.getHeight() / 2.0 + 3, 5, v.getHeight() - 6);
        gc.restore();
    }

    public Scene getScene() { return scene; }
}
    

