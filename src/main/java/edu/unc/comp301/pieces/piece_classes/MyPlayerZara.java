package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.pieces.APiece;
import edu.unc.comp301.pieces.CollisionEvent;
import edu.unc.comp301.pieces.MovablePiece;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.requirements.*;

import java.util.ArrayList;

public class MyPlayerZara extends APiece implements Player, MovablePiece {
    private int health;
    public MyPlayerZara() {
        super("Zara", "resources/Zara.png");
        this.setPosn(null);
    }

    public int getHealth() {
        return health;
    }
    public void setHealth(int health) {
        this.health = health;
    }

    public CollisionEvent collide(Piece other) {
        if (other == null) {
            return new CollisionEvent(0, CollisionEvent.Result.CONTINUE, null);
        } else if (other instanceof Enemy) {
            return new CollisionEvent(0, CollisionEvent.Result.GAME_OVER, null);
        } else if (other instanceof Treasure) {
            return new CollisionEvent(1, CollisionEvent.Result.CONTINUE, null);
        } else if (other instanceof Buff) {
            return new CollisionEvent(0, CollisionEvent.Result.CONTINUE,null);
        } else if (other instanceof Exit) {
            return new CollisionEvent(0, CollisionEvent.Result.NEXT_LEVEL, null);
        }
        return new CollisionEvent(0, CollisionEvent.Result.CONTINUE, null);
    }

}

