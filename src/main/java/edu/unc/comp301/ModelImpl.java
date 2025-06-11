package edu.unc.comp301;

import edu.unc.comp301.board.Board;
import edu.unc.comp301.board.BoardImpl;
import edu.unc.comp301.board.Posn;
import edu.unc.comp301.pieces.CollisionEvent;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.piece_classes.*;

import java.util.ArrayList;
import java.util.List;

import static edu.unc.comp301.Model.STATUS.GAME_OVER;
import static edu.unc.comp301.Model.STATUS.IN_PROGRESS;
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
    private MyPlayerGio player = new MyPlayerGio();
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

    @Override
    public BoardImpl getBoard() {
        return (BoardImpl) board;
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
            requiredScore = 2;
            this.totalScore = 0;

            curScore = 0;
            int lvl1_health = 1;
            int lvl1_attackPower = 1;

            EnemyType lettuce_type = EnemyType.LETTUCE;
            MyEnemy evilLettuce = new MyEnemy(lettuce_type, 1);

            EnemyType tomato_type = EnemyType.TOMATO;
            MyEnemy evilTomato = new MyEnemy(tomato_type, 1);

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            enemies.add(evilLettuce);
            enemies.add(evilTomato);

            ObstacleType tree = ObstacleType.TREE;
            MyObstacle tree1 = new MyObstacle(tree);
            MyObstacle tree2 = new MyObstacle(tree);

            ArrayList<MyObstacle> obstacles = new ArrayList<>();
            obstacles.add(tree1);
            obstacles.add(tree2);

            ArrayList<HealthBuff> healthBuffs = new ArrayList<HealthBuff>();
            for (int i = 0; i < 3; i++) {
                HealthBuff healthPot = new HealthBuff();
                healthBuffs.add(healthPot);
            }

            board.init(enemies, obstacles, healthBuffs);
            player = board.getPlayer();
            board.getPlayer().setHealth(currentHealth);

            // should call updateViews() but i'm confused
            updateViews();

        }

        if (level == 2) {
            board = new BoardImpl(width, height);
            requiredScore = 3;

            EnemyType beef = EnemyType.BEEF;
            MyEnemy evilBeef = new MyEnemy(beef, 2);

            EnemyType buns = EnemyType.BUNS;
            MyEnemy evilBuns = new MyEnemy(buns, 2);

            EnemyType lettuce = EnemyType.LETTUCE;
            MyEnemy evilLettuce = new MyEnemy(lettuce, 2);

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            enemies.add(evilLettuce);
            enemies.add(evilBeef);
            enemies.add(evilBuns);

            ObstacleType snowyTree = ObstacleType.SNOWY_TREE;
            ObstacleType rock = ObstacleType.ROCK;
            MyObstacle tree1 = new MyObstacle(snowyTree);
            MyObstacle rock1 = new MyObstacle(rock);
            MyObstacle rock2 = new MyObstacle(rock);

            ArrayList<MyObstacle> obstacles = new ArrayList<>();
            obstacles.add(tree1);
            obstacles.add(rock1);
            obstacles.add(rock2);

            ArrayList<HealthBuff> healthBuffs = new ArrayList<HealthBuff>();
            for (int i = 0; i < 4; i++) {
                HealthBuff healthPot = new HealthBuff();
                healthBuffs.add(healthPot);
            }

            board.init(enemies, obstacles, healthBuffs);
            currentHealth = player.getHealth();
            player = board.getPlayer();

            board.getPlayer().setHealth(currentHealth);

            updateViews();
        }
        if (level == 3) {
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
            MyObstacle firePit1 = new MyObstacle(firePit);
            MyObstacle fireRock1 = new MyObstacle(fireRock);
            MyObstacle fireRock2 = new MyObstacle(fireRock);

            ArrayList<MyObstacle> obstacles = new ArrayList<>();
            obstacles.add(firePit1);
            obstacles.add(fireRock1);
            obstacles.add(fireRock2);

            ArrayList<HealthBuff> healthBuffs = new ArrayList<HealthBuff>();
            for (int i = 0; i < 5; i++) {
                HealthBuff healthPot = new HealthBuff();
                healthBuffs.add(healthPot);
            }

            board.init(enemies, obstacles, healthBuffs);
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
        if (level == 3 && curScore == requiredScore) {
            endGame();
        }
    }

    public void isLost() {
        if (player.getHealth() <= 0) {
            endGame();
        }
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

    @Override
    public void moveUp() {
        CollisionEvent heroEvent = board.moveHero(-1, 0);
        player = board.getPlayer();
        System.out.println("    hero collision: " + heroEvent.getResults());

        if (heroEvent.getResults() == HEALED) {
            player.setHealth(player.getHealth() + 1);
        } else if (heroEvent.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy) heroEvent.getPiece();
            int attackPower = target.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);
            target.setHealth(target.getHealth() - 1);
            totalScore++;
        }

        CollisionEvent enemyEvent = board.moveEnemies();
        System.out.println("    enemy collision: " + enemyEvent.getResults());
        if (enemyEvent.getResults() == ATTACKED) {
            handleEnemyEvent(enemyEvent);
        }

        curScore += heroEvent.getPoints() + enemyEvent.getPoints();
        System.out.println("    heroEvent.getPoints(): " + heroEvent.getPoints());
        System.out.println("    enemyEvent.getPoints(): " + enemyEvent.getPoints());

        if (curScore >= requiredScore) {
            level++;
            startGame();
        }

        checkHealth();
        updateViews();
    }


    @Override
    public void moveDown() {
        CollisionEvent heroEvent = board.moveHero(1, 0);
        player = board.getPlayer();
        System.out.println("    hero collision: " + heroEvent.getResults());

        if (heroEvent.getResults() == HEALED) {
            player.setHealth(player.getHealth() + 1);
        } else if (heroEvent.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy) heroEvent.getPiece();
            int attackPower = target.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);
            target.setHealth(target.getHealth() - 1);
            totalScore++;
        }

        CollisionEvent enemyEvent = board.moveEnemies();
        System.out.println("    enemy collision: " + enemyEvent.getResults());
        if (enemyEvent.getResults() == ATTACKED) {
            handleEnemyEvent(enemyEvent);
        }

        curScore += heroEvent.getPoints() + enemyEvent.getPoints();
        System.out.println("    heroEvent.getPoints(): " + heroEvent.getPoints());
        System.out.println("    enemyEvent.getPoints(): " + enemyEvent.getPoints());

        if (curScore >= requiredScore) {
            level++;
            startGame();
        }

        checkHealth();
        updateViews();
    }

    @Override
    public void moveLeft() {
        CollisionEvent heroEvent = board.moveHero(0, -1);
        player = board.getPlayer();
        System.out.println("    hero collision: " + heroEvent.getResults());

        if (heroEvent.getResults() == HEALED) {
            player.setHealth(player.getHealth() + 1);
        } else if (heroEvent.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy) heroEvent.getPiece();
            int attackPower = target.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);
            target.setHealth(target.getHealth() - 1);
            totalScore++;
        }

        CollisionEvent enemyEvent = board.moveEnemies();
        System.out.println("    enemy collision: " + enemyEvent.getResults());
        if (enemyEvent.getResults() == ATTACKED) {
            handleEnemyEvent(enemyEvent);
        }

        curScore += heroEvent.getPoints() + enemyEvent.getPoints();
        System.out.println("    heroEvent.getPoints(): " + heroEvent.getPoints());
        System.out.println("    enemyEvent.getPoints(): " + enemyEvent.getPoints());

        if (curScore >= requiredScore) {
            level++;
            startGame();
        }

        checkHealth();
        updateViews();
    }

    @Override
    public void moveRight() {
        CollisionEvent heroEvent = board.moveHero(0, 1);

        player = board.getPlayer();
        System.out.println("    hero collision: " + heroEvent.getResults());

        if (heroEvent.getResults() == HEALED) {
            player.setHealth(player.getHealth() + 1);
        } else if (heroEvent.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy) heroEvent.getPiece();
            int attackPower = target.getAttackPower();
            player.setHealth(player.getHealth() - attackPower);
            target.setHealth(target.getHealth() - 1);
            totalScore++;
        }

        CollisionEvent enemyEvent = board.moveEnemies();
        System.out.println("    enemy collision: " + enemyEvent.getResults());
        if (enemyEvent.getResults() == ATTACKED) {
            handleEnemyEvent(enemyEvent);
        }

        curScore += heroEvent.getPoints() + enemyEvent.getPoints();
        System.out.println("    heroEvent.getPoints(): " + heroEvent.getPoints());
        System.out.println("    enemyEvent.getPoints(): " + enemyEvent.getPoints());

        if (curScore >= requiredScore) {
            level++;
            startGame();
        }

        checkHealth();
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
