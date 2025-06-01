package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

public class MyObstacle extends APiece implements Obstacle {
    public MyObstacle () {
        super("Rock", "/resources/rock.png");
    }
}
