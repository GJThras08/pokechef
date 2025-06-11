package edu.unc.comp301.pieces.piece_classes;


import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

import javax.swing.text.Position;

public class MyEnemy extends APiece implements MovablePiece, Enemy {
    private int health;
    private int attackPower;
    private EnemyType enemyType;
    private int level;

    public MyEnemy() {
        super("Default Enemy", "/lettuce.png");
        this.health = 1;
        this.enemyType = EnemyType.LETTUCE;
        this.setPosn(null);
    }

    public MyEnemy(EnemyType ingredientType, int level) {
        super(ingredientType.toString(), ingredientType.getFilePath());
        this.enemyType = ingredientType;
        this.setPosn(null);

        switch(level) {
            case 1 :
                attackPower = 1;
                health = 1;
                break;
            case 2:
                attackPower = 2;
                health = 2;
                break;
            case 3:
                attackPower = 3;
                health = 3;
                break;
        }

    }

    public void setHealth(int health) {
        this.health = health;
    }
    public int getHealth() {
        return health;
    }
    public int getAttackPower() {return attackPower;}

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
