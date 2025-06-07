package edu.unc.comp301.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TitleScreenView implements FXComponent {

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
        vbox.getChildren().add(startGame);

        Label names = new Label("By Zara and Gio");
        names.getStyleClass().add("name-text");
        vbox.getChildren().add(names);
        return pane;
    }
}
