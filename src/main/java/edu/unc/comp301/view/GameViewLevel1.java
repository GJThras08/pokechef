package edu.unc.comp301.view;

import edu.unc.comp301.Model;
import edu.unc.comp301.controller.Controller;
import javafx.scene.Parent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class GameViewLevel1 implements FXComponent{

    private final Controller pc;
    private final Model model;
    private final Stage stage;

    public GameViewLevel1(Controller pc, Model model, Stage stage) {
        this.pc = pc;
        this.model = model;
        this.stage = stage;
    }

    @Override
    public Parent render() {
        GridPane pane = new GridPane();
        pane.getStyleClass().add("game-view");
        pc.startGame();

        pane.setFocusTraversable(true);
        pane.requestFocus();

        pane.setOnKeyPressed((KeyEvent evt) -> {
            KeyCode code = evt.getCode();
            switch (code) {
                case UP -> pc.moveUp();
                case DOWN -> pc.moveDown();
                case LEFT -> pc.moveLeft();
                case RIGHT -> pc.moveRight();
                default -> {}
            }
            evt.consume();
        });

        return pane;
    }
}
