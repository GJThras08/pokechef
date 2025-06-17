package edu.unc.comp301.pieces.piece_classes;


import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

import javax.swing.text.Position;

public class MyEnemy extends APiece implements MovablePiece, Enemy {

    public MyEnemy() {
        super("Lettuce", "enemies/lettuce_enemy.png"); // default enemy
    }

    public MyEnemy(String name, String filepath) {
        super(name, filepath);
    }

    public static MyEnemy create(int level, EnemyType type) {
        return switch (level) {
            case 1 -> new Level1Enemy(type);
            case 2 -> new Level2Enemy(type);
            case 3 -> new Level3Enemy(type);
            default -> throw new IllegalArgumentException("Unsupported level: " + level);
        };
    }

    @Override
    public CollisionEvent collide(Piece other) {
        if (other == null) {
            return new CollisionEvent(0, CollisionEvent.Result.CONTINUE, null);
        } else if (other instanceof Player) {
            return new CollisionEvent(0, CollisionEvent.Result.GAME_OVER, null);
        }
        return new CollisionEvent(0, CollisionEvent.Result.CONTINUE, null);
    }

    @Override
    public void setHealth(int health) {

    }

    @Override
    public int getHealth() {
        return 0;
    }

    @Override
    public int getAttackPower() {
        return 0;
    }
}
