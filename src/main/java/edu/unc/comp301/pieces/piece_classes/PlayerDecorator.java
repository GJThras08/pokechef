package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.board.Posn;
import edu.unc.comp301.pieces.CollisionEvent;
import edu.unc.comp301.pieces.Piece;

public abstract class PlayerDecorator extends MyPlayer {
    protected MyPlayer wrappedPlayer;

    public PlayerDecorator(MyPlayer player) {
        super(player.getName(), player.getResourcePath()); // Copy visual info
        this.wrappedPlayer = player;
    }

    @Override
    public int getHealth() {
        return wrappedPlayer.getHealth();
    }

    @Override
    public void setHealth(int health) {
        wrappedPlayer.setHealth(health);
    }

    @Override
    public CollisionEvent collide(Piece other) {
        return wrappedPlayer.collide(other);
    }

    // Add this if you use position in game logic
    @Override
    public Posn getPosn() {
        return wrappedPlayer.getPosn();
    }

    @Override
    public void setPosn(Posn posn) {
        wrappedPlayer.setPosn(posn);
    }
}