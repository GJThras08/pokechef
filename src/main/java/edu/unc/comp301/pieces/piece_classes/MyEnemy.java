package edu.unc.comp301.pieces.piece_classes;


import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

import javax.swing.text.Position;

public class MyEnemy extends APiece implements MovablePiece, Enemy {
    int health;
    int attackPower;
    EnemyType enemyType;

    public MyEnemy() {
        super("Default Enemy", "/lettuce.png");
        this.health = 1;
        this.enemyType = EnemyType.LETTUCE;
        this.setPosn(null);
    }

    public MyEnemy(int health, int attackPower, EnemyType ingredientType) {
        super(ingredientType.toString(), ingredientType.getFilePath());
        this.health = health;
        this.enemyType = ingredientType;
        this.setPosn(null);
    }

    public void setHealth(int health) {
        this.health = health;
    }
    public int getHealth() {
        return health;
    }

    public EnemyType getType() {
        return getType();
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
}
