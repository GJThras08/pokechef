package edu.unc.comp301.pieces.piece_classes;

public class Level2Enemy extends MyEnemy {
    private int attackPower;
    private int health;
    private int level;
    private EnemyType type;

    public Level2Enemy(EnemyType type) {
        super(type.toString(), type.getFilePath());
        this.attackPower = 2;
        this.health = 1;
        this.level = 2;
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
