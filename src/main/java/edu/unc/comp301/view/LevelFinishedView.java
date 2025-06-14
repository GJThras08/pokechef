package edu.unc.comp301.view;

import edu.unc.comp301.Model;
import edu.unc.comp301.Observer;
import edu.unc.comp301.controller.Controller;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LevelFinishedView implements FXComponent, Observer {
    private final Controller pc;
    private final Model model;
    private final Stage stage;
    private View view;

    public LevelFinishedView(Controller pc, Model model, Stage stage, View view) {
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
        StackPane overlay = new StackPane();
        if (model.getLevel() == 7) {
            overlay.getStyleClass().add("overlay");

            VBox vbox = new VBox(40);
            vbox.setAlignment(Pos.CENTER);
            vbox.getStyleClass().add("level-finished-box");

            Label msg = new Label(getLevelMessage());
            msg.getStyleClass().add("level-finished-title");

            ImageView imgView = new ImageView(new Image(getImagePath()));
            imgView.setFitWidth(180);
            imgView.setPreserveRatio(true);

            Button continueButton = new Button("Continue");
            continueButton.getStyleClass().add("continue-button");
            continueButton.setOnAction(event -> {
                StackPane overlay2 = new StackPane();
                overlay2.getStyleClass().add("overlay");

                VBox box = new VBox(20);
                box.getStyleClass().add("level-finished-box");

                Label title = new Label("Congratulations, Chef!");
                title.getStyleClass().add("level-finished-title");

                Label desc = new Label(
                        "You’ve completed the legendary feast for the Harvest Festival!\n" +
                                "With a delicious salad, a magical burger, and a cinnamon roll to remember,\n" +
                                "your village will talk about this feast for generations.");
                desc.getStyleClass().add("instructions");
                desc.setWrapText(true);
                desc.setMaxWidth(600);

                HBox dishes = new HBox(20);
                dishes.setAlignment(Pos.CENTER);

                ImageView salad = new ImageView(new Image("salad.png"));
                salad.setFitHeight(100);
                salad.setPreserveRatio(true);

                ImageView burger = new ImageView(new Image("burger.png"));
                burger.setFitHeight(100);
                burger.setPreserveRatio(true);

                ImageView cinnamonRoll = new ImageView(new Image("cinnamon_roll.png"));
                cinnamonRoll.setFitHeight(100);
                cinnamonRoll.setPreserveRatio(true);

                dishes.getChildren().addAll(salad, burger, cinnamonRoll);

                Button returnTitle = new Button("Return To Title Screen");
                returnTitle.getStyleClass().add("continue-button");
                returnTitle.setOnAction(
                        e -> {
                            model.setStatus(Model.STATUS.GAME_OVER);
                            TitleScreenView gameOverView =
                                    new TitleScreenView(
                                            pc,
                                            model,
                                            stage,
                                            new View(pc, model, stage));
                            model.addView(gameOverView);
                            Parent gameOverRoot = gameOverView.render();
                            stage.getScene().setRoot(gameOverRoot);
                            gameOverRoot.requestFocus();
                            return;
                        });
                box.getChildren().addAll(title, desc, dishes, returnTitle);
                overlay.getChildren().add(box);
            });

            vbox.getChildren().addAll(msg, imgView, continueButton);
            overlay.getChildren().add(vbox);
        } else {
              overlay.getStyleClass().add("overlay");

              VBox vbox = new VBox(40);
              vbox.setAlignment(Pos.CENTER);
              vbox.getStyleClass().add("level-finished-box");

              Label msg = new Label(getLevelMessage());
              msg.getStyleClass().add("level-finished-title");

              ImageView imgView = new ImageView(new Image(getImagePath()));
              imgView.setFitWidth(180);
              imgView.setPreserveRatio(true);

              Button continueButton = new Button("Continue");
              continueButton.getStyleClass().add("continue-button");
              continueButton.setOnAction(
                  e -> {
                    if (model.getLevel() == 7) {
                      model.setStatus(Model.STATUS.GAME_OVER);
                      TitleScreenView gameOverView =
                          new TitleScreenView(
                              pc,
                              model,
                              stage,
                              new View(pc, model, stage));
                      model.addView(gameOverView);
                      Parent gameOverRoot = gameOverView.render();
                      stage.getScene().setRoot(gameOverRoot);
                      gameOverRoot.requestFocus();
                      return;
                    }
                    model.removeAllViews();
                    pc.startGame();
                    GameViewLevel1 gameView = new GameViewLevel1(pc, model, stage);
                    model.addView(gameView);
                    view.setScreen(gameView);
                    Parent gameRoot = gameView.render();
                    Platform.runLater(() -> stage.getScene().setRoot(gameRoot));
                  });

              vbox.getChildren().addAll(msg, imgView, continueButton);
              overlay.getChildren().add(vbox);
            }
    return overlay;
    }
    private String getLevelMessage() {
        switch (model.getLevel()) {
            case 3: return "CONGRATS! YOU MADE A SALAD!";
            case 5: return "CONGRATS! YOU MADE A BURGER!";
            case 7: return "CONGRATS! YOU MADE A CINNAMON ROLL!";
            default: return "LEVEL COMPLETE!";
        }
    }

    private String getImagePath() {
        switch (model.getLevel()) {
            case 3: return "salad.png";
            case 5: return "Burger.png";
            case 7: return "Cinnamon_Roll.png";
            default: return "salad.png";
        }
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
