package edu.unc.comp301.pieces.piece_classes;

public class Level1Enemy extends MyEnemy {
    private int attackPower;
    private int health;
    private int level;
    private EnemyType type;

    public Level1Enemy(EnemyType type) {
        super(type.toString(), type.getFilePath());
        System.out.println(type.toString() + " " + type.getFilePath());
        this.attackPower = 1;
        this.health = 1;
        this.level = 1;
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
