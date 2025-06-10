package edu.unc.comp301.view;

import edu.unc.comp301.controller.Controller;
import edu.unc.comp301.controller.ControllerImpl;
import edu.unc.comp301.Model;
import edu.unc.comp301.ModelImpl;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.logging.Level;
import java.util.logging.Logger;

public class AppLauncher extends Application {
  @Override
  public void init() {
    // turn off all INFO (and below) messages from the CSS style manager
    Logger cssLogger = Logger.getLogger("com.sun.javafx.css.StyleManager");
    cssLogger.setLevel(Level.WARNING);
    // or to disable completely: cssLogger.setLevel(Level.OFF);
  }

  @Override
  public void start(Stage stage) {

    //MVC Architecture
    int tilesWide = 800  / 85;   // e.g. 680/85 = 8
    int tilesHigh = 550 / 85;   // e.g. 680/85 = 8
    Model model = new ModelImpl(tilesWide, tilesHigh);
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
