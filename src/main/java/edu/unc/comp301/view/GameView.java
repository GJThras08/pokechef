package edu.unc.comp301.view;

import edu.unc.comp301.Model;
import edu.unc.comp301.controller.Controller;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.Stack;

public class GameView implements FXComponent{

    private final Controller pc;
    private final Model model;
    private final Stage stage;

    public GameView(Controller pc, Model model, Stage stage) {
        this.pc = pc;
        this.model = model;
        this.stage = stage;
    }

    @Override
    public Parent render() {
        GridPane pane = new GridPane();
        pane.getStyleClass().add("game-view");

        return pane;
    }
}
