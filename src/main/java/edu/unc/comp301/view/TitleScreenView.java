package edu.unc.comp301.view;

import edu.unc.comp301.Model;
import edu.unc.comp301.controller.Controller;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TitleScreenView implements FXComponent {
    private final Controller pc;
    private final Model model;
    private final Stage stage;
    private final View view;

    public TitleScreenView(Controller pc, Model model, Stage stage, View view) {
        this.pc = pc;
        this.model = model;
        this.stage = stage;
        this.view = view;
    }

    @Override
    public Parent render() {
        StackPane pane = new StackPane();
        VBox vbox = new VBox();
        StackPane.setAlignment(vbox, Pos.CENTER);
        vbox.setAlignment(Pos.CENTER);
        pane.getChildren().add(vbox);
        pane.getStyleClass().add("title-background");
        Label title = new Label("PokeChef");
        title.getStyleClass().add("title-text");
        vbox.getChildren().add(title);
        vbox.setSpacing(15);

        Button startGame = new Button("Start Game");
        startGame.getStyleClass().add("start-game");
        startGame.setOnAction(evt -> {
            pc.startGame(); // actually start the game logic
            GameViewLevel1 gameView = new GameViewLevel1(pc, model, stage);
            model.addView(gameView);
            view.setScreen(gameView);
        }) ;

        vbox.getChildren().add(startGame);

        Label currentScoreLabel = new Label("Current Score: " + model.getCurScore());
        currentScoreLabel.getStyleClass().add("score-text");
        vbox.getChildren().add(currentScoreLabel);


        Label names = new Label("By Zara and Gio");
        names.getStyleClass().add("name-text");
        vbox.getChildren().add(names);
        return pane;
    }
}
