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


    public TitleScreenView(Controller pc, Model model, Stage stage) {
        this.pc = pc;
        this.model = model;
        this.stage = stage;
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
            GameViewLevel1 gameView = new GameViewLevel1(pc, model, stage);
            gameView.render();
            stage.getScene().setRoot(gameView.render());
        }) ;

        vbox.getChildren().add(startGame);

        Label names = new Label("By Zara and Gio");
        names.getStyleClass().add("name-text");
        vbox.getChildren().add(names);
        return pane;
    }
}
