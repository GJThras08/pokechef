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

  private FXComponent currentScreen;

  public View(Controller pc, Model model, Stage stage) {
    this.pc = pc;
    this.model = model;
    this.stage = stage;
    this.currentScreen = new TitleScreenView(pc, model, stage, this);
  }

  public void setScreen(FXComponent screen) {
    this.currentScreen = screen;
    Parent root = render();
    stage.getScene().setRoot(render());
  }

    @Override
  public Parent render() {
    stage.setTitle("PokeChef");
    return currentScreen.render();
  }

  @Override
  public void update() {
    stage.getScene().setRoot(render());
  }
}
