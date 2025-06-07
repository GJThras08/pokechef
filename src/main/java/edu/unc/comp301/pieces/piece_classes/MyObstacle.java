package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

public class MyObstacle extends APiece implements Obstacle {
    ObstacleType obstacleType;

    public MyObstacle (ObstacleType obstacleType) {
        super(obstacleType.toString(), obstacleType.getFilePath());
        this.obstacleType = obstacleType;
    }
    public MyObstacle() {
        super("Default Obstacle", "/rock.png");
    }

    public ObstacleType getType() {
        return obstacleType;
    }
}
