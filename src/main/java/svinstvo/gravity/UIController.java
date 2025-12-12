package svinstvo.gravity;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class UIController {
    @FXML private TextField massInput;
    @FXML private TextField posXInput, posYInput;
    @FXML private TextField velXInput, velYInput;
    @FXML private Button btnPlayPause;
    @FXML private Label statusLabel;
    @FXML private Canvas simCanvas;

    private GraphicsContext gc;
    private AnimationTimer timer;
    private boolean isRunning = false;

    @FXML
    public void initialize() {
        gc = simCanvas.getGraphicsContext2D();

        // Initial draw to make sure canvas looks alive
        drawFrame();

        // The Game Loop
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateSimulation();
                drawFrame();
            }
        };
    }

    // --- BUTTON ACTIONS ---

    @FXML
    private void onAddParticle() {
        try {
            double m = Double.parseDouble(massInput.getText());
            double x = Double.parseDouble(posXInput.getText());
            double y = Double.parseDouble(posYInput.getText());
            double vx = Double.parseDouble(velXInput.getText());
            double vy = Double.parseDouble(velYInput.getText());

            // TODO: CREATE PARTICLE OBJECT AND ADD TO LIST
            System.out.println("Added Particle: M=" + m + " Pos(" + x + "," + y + ")");

            // Temporary visual feedback
            gc.setFill(Color.WHITE);
            gc.fillOval(x, y, 10, 10);

        } catch (NumberFormatException e) {
            statusLabel.setText("Error: Invalid Inputs");
        }
    }

    @FXML
    private void onPlayPause() {
        if (isRunning) {
            timer.stop();
            btnPlayPause.setText("Play");
            statusLabel.setText("Status: Paused");
        } else {
            timer.start();
            btnPlayPause.setText("Pause");
            statusLabel.setText("Status: Running");
        }
        isRunning = !isRunning;
    }

    @FXML
    private void onClear() {
        // TODO: CLEAR PARTICLE LIST
        drawFrame(); // Redraw (which will clear canvas)
        statusLabel.setText("Status: Cleared");
    }

    // --- SIMULATION LOOP ---

    private void updateSimulation() {
        if (!isRunning) return;

        // TODO: PHYSICS LOGIC GOES HERE (PHASE 2 & 3)
        // 1. Calculate Forces
        // 2. Update Positions
        // 3. Wall Bouncing
    }

    private void drawFrame() {
        // Clear screen every frame
        gc.clearRect(0, 0, simCanvas.getWidth(), simCanvas.getHeight());

        // Draw Background (Optional: Grid/Vectors will go here)
        gc.setFill(Color.rgb(30, 30, 30));
        gc.fillRect(0, 0, simCanvas.getWidth(), simCanvas.getHeight());

        // TODO: LOOP THROUGH PARTICLES AND DRAW THEM
    }
}