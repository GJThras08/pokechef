package edu.unc.comp301.view;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class TitleScreenView implements FXComponent {

    @Override
    public Parent render() {
        StackPane pane = new StackPane();
        pane.getStyleClass().add("title-background");
        Label title = new Label("PokeChef");
        title.getStyleClass().add("title-text");
        pane.getChildren().add(title);

        Button startGame = new Button();
        startGame.getStyleClass().add("start-game");
        pane.getChildren().add(startGame);

        return pane;
    }
}
