package edu.unc.comp301.pieces.piece_classes;


import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

public class MyEnemy extends APiece implements MovablePiece, Enemy {
    public MyEnemy() {
        super("EvilLettuce", "/resources/lettuce.png");
        this.setPosn(null);
    }

    @Override
    public CollisionEvent collide(Piece other) {
        if (other == null) {
            return new CollisionEvent(0, CollisionEvent.Result.CONTINUE);
        } else if (other instanceof Player) {
            return new CollisionEvent(0, CollisionEvent.Result.GAME_OVER);
        }
        return new CollisionEvent(0, CollisionEvent.Result.CONTINUE);
    }
}
