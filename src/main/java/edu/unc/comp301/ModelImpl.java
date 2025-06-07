package edu.unc.comp301;

import edu.unc.comp301.Model;
import edu.unc.comp301.board.Board;
import edu.unc.comp301.board.BoardImpl;
import edu.unc.comp301.board.Posn;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.piece_classes.*;
import edu.unc.comp301.pieces.requirements.Enemy;
import jdk.nio.mapmode.ExtendedMapMode;

import java.util.ArrayList;
import java.util.List;

import static edu.unc.comp301.Model.STATUS.GAME_OVER;
import static edu.unc.comp301.Model.STATUS.IN_PROGRESS;

public class ModelImpl implements Model{
    List<Observer> views = new ArrayList<>();
    private Board board;
    private int width;
    private int height;
    private int curScore;
    private int requiredScore;
    private int level;
    private STATUS status;


    public ModelImpl(int width, int height) {
        this.width = width;
        this.height = height;
        this.curScore = 0;
        this.requiredScore = 0;
        this.level = 0;
        this.status = GAME_OVER;
    }

    @Override
    public int getWidth() {
        return board.getWidth();
    }

    @Override
    public int getHeight() {
        return board.getHeight();
    }

    @Override
    public int getCurScore() {
        return curScore;
    }

    @Override
    public int getRequiredScore() {
        return requiredScore;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public Piece get(Posn p) {
        return board.get(p);
    }

    @Override
    public STATUS getStatus() {
        return status;
    }

    @Override
    public void startGame() {
        status = IN_PROGRESS;
        curScore = 0;
        level = 1;

        if (level == 1) {
            board = new BoardImpl(width, height);

            EnemyType lettuce_type = EnemyType.LETTUCE;
            MyEnemy evilLettuce = new MyEnemy(100, lettuce_type);

            EnemyType tomato_type = EnemyType.TOMATO;
            MyEnemy evilTomato = new MyEnemy(100, tomato_type);

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            enemies.add(evilLettuce);
            enemies.add(evilTomato);

            ObstacleType tree = ObstacleType.TREE;
            MyObstacle tree1 = new MyObstacle(tree);
            MyObstacle tree2 = new MyObstacle(tree);

            ArrayList<MyObstacle> obstacles = new ArrayList<>();
            obstacles.add(tree1);
            obstacles.add(tree2);

            board.init(enemies, obstacles);
            // should call updateViews() but i'm confused

        }
        if (level == 2) {

            EnemyType beef = EnemyType.BEEF;
            MyEnemy evilBeef = new MyEnemy(150, beef);

            EnemyType buns = EnemyType.BUNS;
            MyEnemy evilBuns = new MyEnemy(150, buns);

            EnemyType lettuce = EnemyType.LETTUCE;
            MyEnemy evilLettuce = new MyEnemy(150, lettuce);

            ObstacleType snowyTree = ObstacleType.SNOWY_TREE;
            ObstacleType rock = ObstacleType.ROCK;
            MyObstacle tree1 = new MyObstacle(snowyTree);
            MyObstacle rock1 = new MyObstacle(rock);
            MyObstacle rock2 = new MyObstacle(rock);
        }
        if (level == 3) {
            EnemyType cinnamon = EnemyType.CINNAMON;
            MyEnemy evilCinnamon = new MyEnemy(200, cinnamon);

            EnemyType flour = EnemyType.FLOUR;
            MyEnemy evilFlour = new MyEnemy(200, flour);

            EnemyType egg = EnemyType.EGG;
            MyEnemy evilEgg = new MyEnemy(200, egg);

            EnemyType sugar = EnemyType.SUGAR;
            MyEnemy evilSugar = new MyEnemy(200, sugar);

            ObstacleType firePit = ObstacleType.FIRE_PIT;
            ObstacleType fireRock = ObstacleType.FIRE_ROCK;
            MyObstacle firePit1 = new MyObstacle(firePit);
            MyObstacle fireRock1 = new MyObstacle(fireRock);
            MyObstacle fireRock2 = new MyObstacle(fireRock);
        }
    }


    @Override
    public void endGame() {
        status = GAME_OVER;
        if (curScore > highScore) {
            highScore = curScore;
        }
    }

    @Override
    public void moveUp() {

    }

    @Override
    public void moveDown() {

    }

    @Override
    public void moveLeft() {

    }

    @Override
    public void moveRight() {

    }

    @Override
    public void addView(Observer view) {

    }
}
