package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.pieces.APiece;
import edu.unc.comp301.pieces.CollisionEvent;
import edu.unc.comp301.pieces.MovablePiece;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.requirements.*;

public class MyPlayerZara extends APiece implements Player, MovablePiece {
    private int required_points;
    public MyPlayerZara() {
        super("Zara", "resources/Zara.png");
        this.setRequired_points(0);
        this.setPosn(null);
    }

    public int getRequired_points() {
        return required_points;
    }
    public void setRequired_points(int required_points) {
        this.required_points = required_points;
    }

    public CollisionEvent collide(Piece other) {
        if (other == null) {
            return new CollisionEvent(0, CollisionEvent.Result.CONTINUE);
        } else if (other instanceof Enemy) {
            return new CollisionEvent(0, CollisionEvent.Result.GAME_OVER);
        } else if (other instanceof Treasure) {
            return new CollisionEvent(1, CollisionEvent.Result.CONTINUE);
        } else if (other instanceof Buff) {
            return new CollisionEvent(0, CollisionEvent.Result.CONTINUE);
        } else if (other instanceof Exit) {
            return new CollisionEvent(0, CollisionEvent.Result.NEXT_LEVEL);
        }
        return new CollisionEvent(0, CollisionEvent.Result.CONTINUE);
    }

}

