package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.pieces.CollisionEvent;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.requirements.Enemy;

public class ShieldBuff extends PlayerDecorator {
    private boolean used = false;

    public ShieldBuff(MyPlayer player) {
        super(player);
    }

    public boolean isUsed() {
        return used;
    }

    public void markUsed() {
        this.used = true;
    }

    public MyPlayer getUnwrapped() {
        return wrappedPlayer;
    }

    @Override
    public CollisionEvent collide(Piece other) {
        if (other instanceof Enemy && !used) {
            used = true;
            return new CollisionEvent(0, CollisionEvent.Result.CONTINUE, null);
        }
        return wrappedPlayer.collide(other); // fall back to original
    }
}