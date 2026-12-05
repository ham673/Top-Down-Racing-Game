/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
    
    
 package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import model.Vehicle;

public class HUD extends HBox {
    private Label p1InfoLabel;
    private Label timerLabel;
    private Label p2InfoLabel;

    public HUD() {
        this.setPadding(new Insets(10, 20, 10, 20));
        this.setAlignment(Pos.CENTER);
        this.setStyle("-fx-background-color: #141422; -fx-border-color: #33334d; -fx-border-width: 0 0 2 0;");

        p1InfoLabel = new Label("P1 | Lap: 1/3 | Speed: 0");
        p1InfoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        p1InfoLabel.setStyle("-fx-text-fill: #ff5555;");

        timerLabel = new Label("Time: 0.0s");
        timerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        timerLabel.setStyle("-fx-text-fill: #ffcc00;");

        p2InfoLabel = new Label("P2 | Lap: 1/3 | Speed: 0");
        p2InfoLabel.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        p2InfoLabel.setStyle("-fx-text-fill: #55aaff;");

        Region leftSpacer = new Region();
        Region rightSpacer = new Region();
        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.ALWAYS);

        this.getChildren().addAll(p1InfoLabel, leftSpacer, timerLabel, rightSpacer, p2InfoLabel);
    }

    public void update(Vehicle p1, Vehicle p2, int totalLaps, double elapsedTime) {
        int p1Lap = Math.min(p1.getCurrentLap(), totalLaps);
        int p2Lap = Math.min(p2.getCurrentLap(), totalLaps);

        p1InfoLabel.setText(String.format("P1 (%s) | Lap: %d/%d | Speed: %.0f",
                p1.getName(), p1Lap, totalLaps, p1.getSpeed()));

        timerLabel.setText(String.format("Time: %.1fs", elapsedTime));

        p2InfoLabel.setText(String.format("P2 (%s) | Lap: %d/%d | Speed: %.0f",
                p2.getName(), p2Lap, totalLaps, p2.getSpeed()));
    }
}
    

