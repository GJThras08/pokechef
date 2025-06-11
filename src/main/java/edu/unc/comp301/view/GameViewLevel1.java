package edu.unc.comp301.view;

import edu.unc.comp301.Model;
import edu.unc.comp301.Observer;
import edu.unc.comp301.board.Board;
import edu.unc.comp301.board.Posn;
import edu.unc.comp301.controller.Controller;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.requirements.Player;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TitledPane;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Stack;

public class GameViewLevel1 implements FXComponent, Observer{

    private final Controller pc;
    private final Model model;
    private final Stage stage;
    private final Image heartImg = new Image("pixel-heart.png");
    private View view;
    public GameViewLevel1(Controller pc, Model model, Stage stage) {
        this.pc = pc;
        this.model = model;
        this.stage = stage;
    }

    @Override
    public Parent render() {
        StackPane root = new StackPane();

        GridPane pane = new GridPane();
        if (model.getLevel() == 1) {
            pane.getStyleClass().add("game-view1");
        }
        if (model.getLevel() == 2) {
            pane.getStyleClass().add("game-view2");
        }
        if (model.getLevel() == 3) {
            pane.getStyleClass().add("game-view3");
        }
        root.getChildren().add(pane);

        HBox scoreBoard = new HBox();
        scoreBoard.getStyleClass().add("scoreboard");


        root.getChildren().add(scoreBoard);
        StackPane.setAlignment(scoreBoard, Pos.TOP_CENTER);


        Board board = model.getBoard();
        Player player = model.getBoard().getPlayer();
        int numHearts = player.getHealth();
        System.out.println("numHearts: " + numHearts);

        scoreBoard.getChildren().clear();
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
        Label scoreValue = new Label(Integer.toString(model.getTotalScore()));
        scoreValue.getStyleClass().add("score-text");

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


        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                ImageView iv = new ImageView();
                iv.setFitWidth(85);
                iv.setFitHeight(85);
                pane.add(iv, j, i);
            }
        }

        for (int i = 0; i < board.getHeight(); i++) {
            for (int j = 0; j < board.getWidth(); j++) {
                Piece piece = board.get(new Posn(i, j));
                if (piece != null) {
                    if (piece instanceof Player) {
                        System.out.printf("  [render] hero at (%d,%d)%n", i, j);
                    }
                    ImageView iv = new ImageView(new Image(piece.getResourcePath()));
                    iv.setFitHeight(85);
                    iv.setFitWidth(85);
                    pane.add(iv, j, i);
                }
            }
        }

        pane.setOnKeyPressed((KeyEvent evt) -> {
            System.out.println(evt.getCode());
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

        if (model.getLevel() == 4) {
            View view = new View(pc, model, stage);
            TitleScreenView titleScreen = new TitleScreenView(pc, model, stage, view);
            model.addView(titleScreen);
            view.setScreen(titleScreen);
            model.setLevel(1);
            Platform.runLater(() -> stage.getScene().setRoot(titleScreen.render()));
        }
        return root;
    }

    @Override
    public void update() {
        System.out.println("View.update() fired");
        Platform.runLater(() -> {
            Parent newRoot = render();
            stage.getScene().setRoot(newRoot);
            newRoot.requestFocus();
        });
    }

}
