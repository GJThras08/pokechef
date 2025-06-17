package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.pieces.requirements.Enemy;

public class Level3Enemy extends MyEnemy {
    private int attackPower;
    private int health;
    private int level;
    private EnemyType type;

    public Level3Enemy(EnemyType type) {
        super(type.toString(), type.getFilePath());
        this.attackPower = 3;
        this.health = 1;
        this.level = 3;
        this.type = type;
    }

    public void setHealth(int health) {
        this.health = health;
    }
    public int getHealth() {
        return health;
    }
    public int getAttackPower() {return attackPower;}
}
