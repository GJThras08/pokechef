package edu.unc.comp301;

import edu.unc.comp301.board.Board;
import edu.unc.comp301.board.BoardImpl;
import edu.unc.comp301.board.Posn;
import edu.unc.comp301.pieces.CollisionEvent;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.piece_classes.*;
import edu.unc.comp301.pieces.requirements.Obstacle;

import java.util.ArrayList;
import java.util.List;

import static edu.unc.comp301.Model.STATUS.*;
import static edu.unc.comp301.Model.STATUS.GAME_OVER;
import static edu.unc.comp301.pieces.CollisionEvent.Result.*;

public class ModelImpl implements Model{
    List<Observer> views = new ArrayList<>();
    private Board board;
    private int width;
    private int height;
    private int curScore;
    private int requiredScore;
    private int highScore;
    private int level;
    private STATUS status;
    private MyPlayer player;
    //int playerHealth = 10;
    private int totalScore;

    public ModelImpl(int width, int height) {
        this.width = width;
        this.height = height;
        this.curScore = 0;
        this.requiredScore = 0;
        highScore = 0;
        this.level = 1;
        this.status = GAME_OVER;
        this.board = new BoardImpl(width, height);
        this.totalScore = 0;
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

    public int getTotalScore() {return totalScore;}

    public int getHighScore() {
        return highScore;
    }
    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public Piece get(Posn p) {
        return board.get(p);
    }

    @Override
    public STATUS getStatus() {
        return status;
    }
    public void setStatus(STATUS status) {
        this.status = status;
    }

    @Override
    public BoardImpl getBoard() {
        return (BoardImpl) board;
    }

    public MyPlayer getPlayer() {
        return player;
    }

    @Override
    public void setPlayer(MyPlayer p) {
        this.player = p;
    }


    @Override
    public void startGame() {
        if (status == GAME_OVER) {
            level = 1;
            curScore = 0;
            totalScore = 0;
            //playerHealth = 10;
        }
        status = IN_PROGRESS;
        curScore = 0;
        int currentHealth = 10;

        if (level == 1) {
            requiredScore = 4;
            this.totalScore = 0;

            curScore = 0;
            int lvl1_health = 1;
            int lvl1_attackPower = 1;

            EnemyType lettuce_type = EnemyType.LETTUCE;
            EnemyType tomato_type = EnemyType.TOMATO;

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            enemies.add(new MyEnemy(lettuce_type, lvl1_health));
            enemies.add(new MyEnemy(lettuce_type, lvl1_health));
            enemies.add(new MyEnemy(tomato_type, lvl1_health));
            enemies.add(new MyEnemy(tomato_type, lvl1_health));

            ObstacleType tree = ObstacleType.TREE;

            ArrayList<MyObstacle> obstacles = new ArrayList<>();

            obstacles.add(new MyObstacle(tree));
            obstacles.add(new MyObstacle(tree));
            obstacles.add(new MyObstacle(tree));
            obstacles.add(new MyObstacle(tree));
            obstacles.add(new MyObstacle(tree));

            ArrayList<HealthBuff> healthBuffs = new ArrayList<HealthBuff>();
            for (int i = 0; i < 3; i++) {
                HealthBuff healthPot = new HealthBuff();
                healthBuffs.add(healthPot);
            }

            board.init(enemies, obstacles, healthBuffs, player);
            board.getPlayer().setHealth(currentHealth);

            updateViews();

        }

        if (level == 3) {
            board = new BoardImpl(width, height);
            requiredScore = 4;

            EnemyType beef = EnemyType.BEEF;
            MyEnemy evilBeef = new MyEnemy(beef, 2);

            EnemyType buns = EnemyType.BUNS;
            MyEnemy evilBuns = new MyEnemy(buns, 2);

            EnemyType lettuce = EnemyType.LETTUCE;
            MyEnemy evilLettuce = new MyEnemy(lettuce, 2);

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            EnemyType tomato_type = EnemyType.TOMATO;
            enemies.add(evilLettuce);
            enemies.add(evilBeef);
            enemies.add(evilBuns);
            enemies.add(new MyEnemy(tomato_type, 2));

            ObstacleType snowyTree = ObstacleType.SNOWY_TREE;
            ObstacleType rock = ObstacleType.ROCK;

            ArrayList<MyObstacle> obstacles = new ArrayList<>();

            for (int i = 0; i < 3; i++) {
                obstacles.add(new MyObstacle(snowyTree));
            }

            for (int i = 0; i < 3; i++) {
                obstacles.add(new MyObstacle(rock));
            }

            ArrayList<HealthBuff> healthBuffs = new ArrayList<HealthBuff>();
            for (int i = 0; i < 4; i++) {
                HealthBuff healthPot = new HealthBuff();
                healthBuffs.add(healthPot);
            }

            board.init(enemies, obstacles, healthBuffs, player);
            currentHealth = player.getHealth();
            player = board.getPlayer();

            board.getPlayer().setHealth(currentHealth);

            updateViews();
        }
        if (level == 5) {
            board = new BoardImpl(width, height);
            requiredScore = 4;

            EnemyType cinnamon = EnemyType.CINNAMON;
            MyEnemy evilCinnamon = new MyEnemy(cinnamon, 3);

            EnemyType flour = EnemyType.FLOUR;
            MyEnemy evilFlour = new MyEnemy(flour, 3);

            EnemyType egg = EnemyType.EGG;
            MyEnemy evilEgg = new MyEnemy(egg, 3);

            EnemyType sugar = EnemyType.SUGAR;
            MyEnemy evilSugar = new MyEnemy(sugar, 3);

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            enemies.add(evilCinnamon);
            enemies.add(evilFlour);
            enemies.add(evilEgg);
            enemies.add(evilSugar);

            ObstacleType firePit = ObstacleType.FIRE_PIT;
            ObstacleType fireRock = ObstacleType.FIRE_ROCK;

            ArrayList<MyObstacle> obstacles = new ArrayList<>();

            for (int i = 0; i < 3; i++) {
                obstacles.add(new MyObstacle(firePit));
                obstacles.add(new MyObstacle(fireRock));
            }

            ArrayList<HealthBuff> healthBuffs = new ArrayList<HealthBuff>();
            for (int i = 0; i < 5; i++) {
                HealthBuff healthPot = new HealthBuff();
                healthBuffs.add(healthPot);
            }

            board.init(enemies, obstacles, healthBuffs, player);
            currentHealth = player.getHealth();
            player = board.getPlayer();

            board.getPlayer().setHealth(currentHealth);

            updateViews();
        }
    }


    @Override
    public void endGame() {
        status = GAME_OVER;
    }

    public void isWon() {
        if (level == 5 && curScore == requiredScore) {
            endGame();
            updateViews();
        }
    }

    public boolean isLost() {
        if (player.getHealth() <= 0) {
            endGame();
            return true;
        }
        return false;
    }
    private void handleEnemyEvent(CollisionEvent event) {
        if (event.getResults() == ATTACKED) {
            MyEnemy enemy = (MyEnemy) event.getPiece();
            int attackPower = enemy.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);
            totalScore++;
            isLost();
            isWon();
        }
    }
    public void finishedLevel() {
        if (player.getHealth() == 0) {
            status = GAME_OVER;
            return;
        }
        if (level == 2) {
            status = LEVEL_FINISHED;
            level++;
        } else if (level == 4) {
            status = LEVEL_FINISHED;
            level++;
        } else if (level == 6) {
            status = LEVEL_FINISHED;
            level++;
            System.out.println(this.getLevel());
        }
    }


    @Override
    public void moveUp() {
        CollisionEvent event = board.moveHero(-1, 0);
        player = board.getPlayer();
        System.out.println("    collision: " + event.getResults());
        if (event.getResults() == HEALED) {
            player.setHealth(player.getHealth() +1);
        }
        if (event.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy)event.getPiece();
            int attackPower = target.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);
            MyEnemy enemy = (MyEnemy) event.getPiece();
            enemy.setHealth(enemy.getHealth() -1);
            totalScore++;
            if (!isLost()) {
                finishedLevel();
            }
            isWon();
        }
        handleEnemyEvent(board.moveEnemies());
        checkHealth();

        curScore += event.getPoints();
        if (curScore == requiredScore) {
            if (level == 7) {
                isWon();
                updateViews();
            } else {
                level++;
                if (level == 2 || level == 4 || level == 6) {
                   finishedLevel();
                } else {
                    startGame();
                }
            }
        }
        updateViews();
    }

    @Override
    public void moveDown() {
        CollisionEvent event = board.moveHero(1, 0);
        player = board.getPlayer();
        System.out.println("    collision: " + event.getResults());
        if (event.getResults() == HEALED) {
            player.setHealth(player.getHealth() +1);
        }
        if (event.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy)event.getPiece();
            int attackPower = target.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);            MyEnemy enemy = (MyEnemy) event.getPiece();
            enemy.setHealth(enemy.getHealth() -1);
            if (!isLost()) {
                finishedLevel();
            }
            totalScore++;
            isWon();
        }
        handleEnemyEvent(board.moveEnemies());
        checkHealth();

        curScore += event.getPoints();
        if (curScore == requiredScore) {
            if (level == 6) {
                isWon();
                updateViews();
            } else {
                level++;
                if (level == 2 || level == 4 || level == 6) {
                    finishedLevel();
                } else {
                    startGame();
                }
            }
        }
        updateViews();
    }

    @Override
    public void moveLeft() {
        CollisionEvent event = board.moveHero(0, -1);
        System.out.println("    collision: " + event.getResults());
        player = board.getPlayer();
        if (event.getResults() == HEALED) {
            player.setHealth(player.getHealth() +1);
        }
        if (event.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy)event.getPiece();
            int attackPower = target.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);
            MyEnemy enemy = (MyEnemy) event.getPiece();
            enemy.setHealth(enemy.getHealth() -1);
            if (!isLost()) {
                finishedLevel();
            }
            totalScore++;
            isWon();
        }
        handleEnemyEvent(board.moveEnemies());
        checkHealth();

        curScore += event.getPoints();
        if (curScore == requiredScore) {
            if (level == 6) {
                isWon();
                updateViews();
            } else {
                level++;
                if (level == 2 || level == 4 || level == 6) {
                    finishedLevel();
                } else {
                    startGame();
                }
            }
        }
        updateViews();
    }

    @Override
    public void moveRight() {
        CollisionEvent event = board.moveHero(0, 1);

        if (event.getResults() == HEALED) {
            player.setHealth(player.getHealth() +1);
        }
        if (event.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy)event.getPiece();
            int attackPower = target.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);
            player = board.getPlayer();

            MyEnemy enemy = (MyEnemy) event.getPiece();
            enemy.setHealth(enemy.getHealth() -1);
            if (!isLost()) {
                finishedLevel();
            }
            totalScore++;
            isWon();
        }
        handleEnemyEvent(board.moveEnemies());
        checkHealth();

        curScore += event.getPoints();
        if (curScore == requiredScore) {
            if (level == 6) {
                isWon();
                updateViews();
            } else {
                level++;
                if (level == 2 || level == 4 || level == 6) {
                    finishedLevel();
                } else {
                    startGame();
                }
            }
        }
        updateViews();
    }
    public void checkHealth() {
        if (player.getHealth() <= 0) {
            endGame();
        }
    }

    @Override
    public void addView(Observer view) {
        views.add(view);
    }

    @Override
    public void removeAllViews() {
        views.clear();
    }
    public void updateViews() {
        for (Observer view : views) {
            view.update();
        }
    }
}
