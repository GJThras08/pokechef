package edu.unc.comp301.view;

import edu.unc.comp301.controller.Controller;
import edu.unc.comp301.controller.ControllerImpl;
import edu.unc.comp301.Model;
import edu.unc.comp301.ModelImpl;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppLauncher extends Application {
  @Override
  public void start(Stage stage) {

    //MVC Architecture
    Model model = new ModelImpl(800, 550);
    Controller controller = new ControllerImpl(model);
    View view = new View(controller,model,stage);
    model.addView(view);

    int width = 800;
    int height = 550;
    Scene scene = new Scene(view.render(), width, height);
    scene.getStylesheets().add("main.css");

    stage.setMaxWidth(width);
    stage.setMinWidth(width);
    stage.setMaxHeight(height);
    stage.setMinHeight(height);

    stage.setScene(scene);

    stage.show();
  }
}
