package edu.unc.comp301.view;

import edu.unc.comp301.Model;
import edu.unc.comp301.Observer;
import edu.unc.comp301.board.Posn;
import edu.unc.comp301.controller.Controller;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.piece_classes.MyPlayerGio;
import edu.unc.comp301.pieces.piece_classes.MyPlayerZara;
import edu.unc.comp301.pieces.piece_classes.ShieldBuff;
import edu.unc.comp301.pieces.requirements.Player;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.*;

public class GameViewLevel1 implements FXComponent, Observer{

    private final Controller pc;
    private final Model model;
    private final Stage stage;

    private final Image heartImg = new Image("pixel-heart.png");
    private final StackPane root;
    private final ImageView[][] cellViews;
    private final HBox scoreBoard = new HBox();
    private final Label scoreValue = new Label();
    private final Map<String,Image>     imageCache  = new HashMap<>();


    public GameViewLevel1(Controller pc, Model model, Stage stage) {
        this.pc = pc;
        this.model = model;
        this.stage = stage;

        this.cellViews = new ImageView[model.getBoard().getHeight()][model.getBoard().getWidth()];
        this.root = buildUI();

        model.addView(this);
    }

    private Image loadCached(String path) {
        return imageCache.computeIfAbsent(path, Image::new);
    }

    private StackPane buildUI() {

        StackPane root = new StackPane();
        GridPane pane = new GridPane();

        applyLevelStyle(root, model.getLevel());

        for (int r = 0; r < cellViews.length; r++) {
            for (int c = 0; c < cellViews[0].length; c++) {
                ImageView iv = new ImageView();
                iv.setFitHeight(85);
                iv.setFitWidth(85);
                pane.add(iv, c, r);
                cellViews[r][c] = iv;
            }
        }
        root.getChildren().add(pane);

        scoreBoard.getStyleClass().add("scoreboard");
        StackPane.setAlignment(scoreBoard, Pos.TOP_CENTER);
        scoreValue.getStyleClass().add("score-text");
        root.getChildren().add(scoreBoard);

        refreshScoreboard();
        refreshBoard();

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
        pane.setFocusTraversable(true);
        Platform.runLater(pane::requestFocus);

        return root;
    }

    private void applyLevelStyle(StackPane root, int level) {
        // remove any old style
        root.getStyleClass().removeAll("game-view1","game-view2","game-view3");
        // add the one that matches current level
        switch (level) {
            case 1 -> root.getStyleClass().add("game-view1");
            case 3 -> root.getStyleClass().add("game-view2");
            case 5 -> root.getStyleClass().add("game-view3");
            default -> {}
        }
    }

    private void refreshBoard() {
        for (int r = 0; r < cellViews.length; r++) {
            for (int c = 0; c < cellViews[0].length; c++) {
                Piece p = model.getBoard().get(new Posn(r, c));
                ImageView iv = cellViews[r][c];
                if (p == null) {
                    iv.setImage(null);
                } else if (p == model.getBoard().getPlayer()) {
                    Player player = model.getBoard().getPlayer();
                    if (player instanceof ShieldBuff) {
                        if (player instanceof MyPlayerGio) {
                            iv.setImage(loadCached("gioShield.png"));
                        } else if (player instanceof MyPlayerZara) {
                            iv.setImage(loadCached("gioShield.png"));
                        }
                    } else {
                        iv.setImage(loadCached(p.getResourcePath()));
                    }
                } else {
                    iv.setImage(loadCached(p.getResourcePath()));
                }
            }
        }
    }

    private void refreshScoreboard() {
        scoreBoard.getChildren().clear();

        // hearts
        Player player = model.getBoard().getPlayer();
        int numHearts = player.getHealth();
        for (int i = 0; i < numHearts; i++) {
            ImageView heart = new ImageView(heartImg);
            heart.setFitWidth(50);
            heart.setFitHeight(50);
            scoreBoard.getChildren().add(heart);
        }

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        scoreBoard.getChildren().add(spacer);

        Label scoreLabel = new Label("Score: ");
        scoreLabel.getStyleClass().add("score-text");
        scoreBoard.getChildren().addAll(scoreLabel, scoreValue);

        // INGREDIENT TASK LIST - TO IMPLEMENT LATER
//        VBox ingredientList = new VBox();
//        Label ingredient = new Label("Ingredients:");
//        ingredientList.getChildren().add(ingredient);
//        ingredient.getStyleClass().add("score-text");
//        ingredientList.setAlignment(Pos.TOP_RIGHT);
//        scoreBoard.getChildren().add(ingredientList);
//
//        if (model.getLevel() == 1) {
//            Label lettuce = new Label("Lettuce");
//            lettuce.getStyleClass().add("score-text");
//            Label tomato = new Label("Tomato");
//            tomato.getStyleClass().add("score-text");
//            ingredientList.getChildren().addAll(lettuce, tomato);
//        } else if (model.getLevel() == 2) {
//            Label buns = new Label("Buns");
//            buns.getStyleClass().add("score-text");
//            Label beef = new Label("Beef");
//            beef.getStyleClass().add("score-text");
//            Label lettuce = new Label("Lettuce");
//            lettuce.getStyleClass().add("score-text");
//            ingredientList.getChildren().addAll(buns, beef, lettuce);
//        } else if (model.getLevel() == 3) {
//            Label cinnamon = new Label("Cinnamon");
//            cinnamon.getStyleClass().add("score-text");
//            Label egg = new Label("Egg");
//            egg.getStyleClass().add("score-text");
//            Label sugar = new Label("Sugar");
//            sugar.getStyleClass().add("score-text");
//            Label flour = new Label("flour");
//            flour.getStyleClass().add("score-text");
//            ingredientList.getChildren().addAll(cinnamon, egg, sugar, flour);
//        }

        scoreValue.setText(Integer.toString(model.getTotalScore()));
    }

    @Override
    public Parent render() {
        return root;
    }

    @Override
    public void update() {
        System.out.println("View.update() fired");
        Platform.runLater(() -> {
            if (model.getStatus() == Model.STATUS.GAME_OVER) {
                StackPane overlay = new StackPane();
                overlay.getStyleClass().add("overlay");

                VBox vbox = new VBox(40);
                vbox.setAlignment(Pos.CENTER);
                vbox.getStyleClass().add("level-finished-box");

                Label title = new Label("Game Over");
                title.getStyleClass().add("level-finished-title");
                Label msg = new Label("Your journey ends—for now.\n" +
                        "The Harvest Feast remains incomplete, the village waiting, their hopes still hungry.\n" +
                        "But even the finest chefs stumble. Will you rise again and reclaim your place at the table?");
                msg.getStyleClass().add("instructions");
                Button returnTitle = new Button("Return to Title Screen");
                returnTitle.getStyleClass().add("continue-button");
                returnTitle.setOnAction(
                        e -> {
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
                vbox.getChildren().addAll(title, msg, returnTitle);
                overlay.getChildren().add(vbox);

                stage.getScene().setRoot(overlay);
                overlay.requestFocus();
            }
            if (model.getStatus() == Model.STATUS.LEVEL_FINISHED) {
                LevelFinishedView levelFinishedView = new LevelFinishedView(pc, model, stage, new View(pc, model, stage));
                model.addView(levelFinishedView);
                Parent levelFinishedRoot = levelFinishedView.render();
                stage.getScene().setRoot(levelFinishedRoot);
                levelFinishedRoot.requestFocus();
                return;
            }
            refreshScoreboard();
            refreshBoard();
            applyLevelStyle(root, model.getLevel());

            for (int r = 0; r < cellViews.length; r++) {
                for (int c = 0; c < cellViews[0].length; c++) {
                    Piece piece = model.getBoard().get(new Posn(r, c));
                    ImageView iv = cellViews[r][c];
                    if (piece == null) {
                        iv.setImage(null);
                    } else {
                        iv.setImage(loadCached(piece.getResourcePath()));
                    }
                }
            }
        });
    }

}
