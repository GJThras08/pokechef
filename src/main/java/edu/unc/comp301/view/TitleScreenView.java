package edu.unc.comp301.view;

import edu.unc.comp301.Model;
import edu.unc.comp301.Observer;
import edu.unc.comp301.controller.Controller;
import edu.unc.comp301.pieces.piece_classes.MyPlayerGio;
import edu.unc.comp301.pieces.piece_classes.MyPlayerZara;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TitleScreenView implements FXComponent, Observer {
    private final Controller pc;
    private final Model model;
    private final Stage stage;
    private View view;

    public TitleScreenView(Controller pc, Model model, Stage stage, View view) {
        this.pc = pc;
        this.model = model;
        this.stage = stage;
        this.view = view;
    }

    public View getView() {
        return view;
    }

    public void setView(View view) {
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
            StackPane overlay = new StackPane();
            overlay.getStyleClass().add("overlay");

            VBox popup = new VBox(15);
            popup.getStyleClass().add("popup");
            popup.setAlignment(Pos.CENTER);

            Label instructions = new Label(
                    "As the village’s most promising young chef, you’ve been entrusted with a vital mission: prepare a legendary feast for the annual Harvest Festival—a tradition that unites the entire community.\n\n"
                            + "But this isn’t just any meal. You must craft a three-course masterpiece: a mouthwatering appetizer, a hearty entrée, and a show-stopping dessert. Each dish must blend flavor, creativity, and a hint of magic to wow the villagers.\n\n"
                            + "To gather rare ingredients, venture beyond the kitchen and into the wild. Use the arrow keys to explore forests, fields, and dungeons—and run into enemies to battle them. Defeat these wild creatures to collect key ingredients, but beware—they’ll fight back.\n"
            );
            instructions.getStyleClass().add("instructions");
            instructions.setWrapText(true);
            instructions.setLineSpacing(8);

            Button continueButton = new Button("Continue");
            continueButton.getStyleClass().add("continue-button");

            popup.getChildren().addAll(instructions, continueButton);
            overlay.getChildren().add(popup);
            pane.getChildren().add(overlay);

            continueButton.setOnAction(e -> {
                model.removeAllViews();
                StackPane playerSelectionOverlay = new StackPane();
                playerSelectionOverlay.getStyleClass().add("overlay");

                VBox playerSelection = new VBox();
                playerSelection.getStyleClass().add("popup");
                playerSelectionOverlay.getChildren().add(playerSelection);
                playerSelection.setAlignment(Pos.TOP_CENTER);
                Label chooseYourPlayer = new Label("Choose Your Player");
                chooseYourPlayer.getStyleClass().add("choose-your-player");
                playerSelection.getChildren().add(chooseYourPlayer);

                Region spacer = new Region();
                VBox.setVgrow(spacer, Priority.ALWAYS);
                playerSelection.getChildren().add(spacer);

                HBox playerButtons = new HBox(20);
                playerButtons.setAlignment(Pos.CENTER);
                playerButtons.getStyleClass().add("player-buttons");

                ImageView gioImageView = new ImageView(new Image("Gio.png"));
                gioImageView.setFitHeight(100);
                gioImageView.setFitWidth(100);
                Button gioButton = new Button();
                gioButton.getStyleClass().add("player-button");
                gioButton.setGraphic(gioImageView);
                gioButton.setPrefSize(1000, 1000);
                playerButtons.getChildren().add(gioButton);

                ImageView zaraImageView = new ImageView(new Image("Zara.png"));
                Button zaraButton = new Button();
                zaraButton.getStyleClass().add("player-button");
                zaraButton.setGraphic(zaraImageView);
                zaraButton.setPrefSize(1000, 1000);
                playerButtons.getChildren().add(zaraButton);

                playerSelection.getChildren().add(playerButtons);

                gioButton.setOnAction(playerE -> {
                    model.setPlayerSelect(1);
                    model.removeAllViews();
                    model.setPlayer(new MyPlayerGio());
                    pc.startGame();
                    GameViewLevel1 gameView = new GameViewLevel1(pc, model, stage);
                    model.addView(gameView);
                    view.setScreen(gameView);
                    Parent gameRoot = gameView.render();
                    Platform.runLater(() -> stage.getScene().setRoot(gameRoot));
                });

                zaraButton.setOnAction(playerE -> {
                    model.setPlayerSelect(2);
                    model.removeAllViews();
                    model.setPlayer(new MyPlayerZara());
                    pc.startGame();
                    GameViewLevel1 gameView = new GameViewLevel1(pc, model, stage);
                    model.addView(gameView);
                    view.setScreen(gameView);
                    Parent gameRoot = gameView.render();
                    Platform.runLater(() -> stage.getScene().setRoot(gameRoot));
                });

                Platform.runLater(() -> stage.getScene().setRoot(playerSelectionOverlay));
            });
        });

        vbox.getChildren().add(startGame);

        int highScore = model.getHighScore();
        Label highScoreLabel = new Label("High Score: " + highScore);
        highScoreLabel.getStyleClass().add("name-text");
        vbox.getChildren().add(highScoreLabel);

        Label names = new Label("By Zara and Gio");
        names.getStyleClass().add("name-text");
        vbox.getChildren().add(names);

        return pane;
    }

    @Override
    public void update() {
        Platform.runLater(() -> {
            Parent newRoot = render();
            stage.getScene().setRoot(newRoot);
            newRoot.requestFocus();
        });
    }
}
