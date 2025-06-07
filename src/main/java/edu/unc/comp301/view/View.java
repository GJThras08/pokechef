package edu.unc.comp301.view;

import edu.unc.comp301.Model;
import edu.unc.comp301.controller.Controller;
import edu.unc.comp301.Model;
import edu.unc.comp301.Observer;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;



public class View implements FXComponent, Observer {
  private final Controller pc;
  private final Model model;
  private final Stage stage;

  public View(Controller pc, Model model, Stage stage) {
    this.pc = pc;
    this.model = model;
    this.stage = stage;
  }

    @Override
  public Parent render() {

    StackPane layout = new StackPane();
    stage.setTitle("PokeChef");
    Label label = new Label("Hello World");
    layout.getChildren().add(label);
    return layout;
  }

  @Override
  public void update() {
    stage.getScene().setRoot(render());
  }
}
