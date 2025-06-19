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
    private int playerSelect;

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

    public void setPlayerSelect(int playerSelect) {
        this.playerSelect = playerSelect;
    }

    public int getPlayerSelect() {
        return this.playerSelect;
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
        highScore = 0;
        int currentHealth = 10;

        if (level == 1) {
            requiredScore = 4;
            this.totalScore = 0;

            curScore = 0;

            EnemyType lettuceType = EnemyType.LETTUCE;
            EnemyType tomatoType = EnemyType.TOMATO;

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            for (int i = 0; i < 2; i++) {
                enemies.add(MyEnemy.create(1, lettuceType));
                enemies.add(MyEnemy.create(1, tomatoType));
            }

            ObstacleType tree = ObstacleType.TREE;
            ArrayList<MyObstacle> obstacles = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                obstacles.add(new MyObstacle(tree));
            }

            ArrayList<HealthBuff> healthBuffs = new ArrayList<HealthBuff>();
            for (int i = 0; i < 3; i++) {
                HealthBuff healthPot = new HealthBuff();
                healthBuffs.add(healthPot);
            }

            ArrayList<ShieldPiece> shieldPieces = new ArrayList<>();
            shieldPieces.add(new ShieldPiece());

            board.init(enemies, obstacles, healthBuffs, shieldPieces, player);
            board.getPlayer().setHealth(currentHealth);

            updateViews();

        }

        if (level == 3) {
            board = new BoardImpl(width, height);
            requiredScore = 4;

            EnemyType beefType = EnemyType.BEEF;
            EnemyType bunsType = EnemyType.BUNS;
            EnemyType lettuceType = EnemyType.LETTUCE;
            EnemyType tomatoType = EnemyType.TOMATO;

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            enemies.add(MyEnemy.create(2, beefType));
            enemies.add(MyEnemy.create(2, bunsType));
            enemies.add(MyEnemy.create(2, lettuceType));
            enemies.add(MyEnemy.create(2, tomatoType));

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
            ArrayList<ShieldPiece> shieldPieces = new ArrayList<>();
            shieldPieces.add(new ShieldPiece());

            board.init(enemies, obstacles, healthBuffs, shieldPieces, player);
            currentHealth = player.getHealth();
            player = board.getPlayer();

            board.getPlayer().setHealth(currentHealth);

            updateViews();
        }
        if (level == 5) {
            board = new BoardImpl(width, height);
            requiredScore = 4;

            EnemyType cinnamonType = EnemyType.CINNAMON;
            EnemyType flourType = EnemyType.FLOUR;
            EnemyType eggType = EnemyType.EGG;
            EnemyType sugarType = EnemyType.SUGAR;

            ArrayList<MyEnemy> enemies = new ArrayList<>();
            enemies.add(MyEnemy.create(3, cinnamonType));
            enemies.add(MyEnemy.create(3, flourType));
            enemies.add(MyEnemy.create(3, eggType));
            enemies.add(MyEnemy.create(3, sugarType));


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
            ArrayList<ShieldPiece> shieldPieces = new ArrayList<>();
            shieldPieces.add(new ShieldPiece());

            board.init(enemies, obstacles, healthBuffs, shieldPieces, player);
            currentHealth = player.getHealth();
            player = board.getPlayer();

            board.getPlayer().setHealth(currentHealth);

            updateViews();
        }
    }


    @Override
    public void endGame() {
        highScore = totalScore;
        status = GAME_OVER;
    }

    public void isWon() {
        highScore = 12;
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
        updateViews();
        CollisionEvent event = board.moveHero(-1, 0);
        player = board.getPlayer();
        System.out.println("    collision: " + event.getResults());
        if (event.getResults() == HEALED) {
            player.setHealth(player.getHealth() +1);
        }
        if (event.getResults() == CollisionEvent.Result.SHIELDED) {
            if (!(player instanceof ShieldBuff)) {
                player = new ShieldBuff(player);
                board.setPlayer(player);
                System.out.println("Shield activated!");
                updateViews();
            }
        }
        if (event.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy)event.getPiece();
            int attackPower = target.getAttackPower();
            if (player instanceof ShieldBuff shieldedPlayer && !shieldedPlayer.isUsed()) {
                shieldedPlayer.markUsed();
                player = shieldedPlayer.getUnwrapped();
                board.setPlayer(player);
                System.out.println("Shield absorbed the hit!");
            } else {
                if ((player.getHealth() - attackPower) < 0) {
                    player.setHealth(0);
                    endGame();
                    updateViews();
                } else {
                  player.setHealth(player.getHealth() - attackPower);
                }
                if (player.getHealth() <= 0) {
                    endGame();
                    updateViews();
                }
            }

            target.setHealth(target.getHealth() - 1);
            totalScore++;
            if (!isLost()) finishedLevel();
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
        updateViews();
        CollisionEvent event = board.moveHero(1, 0);
        player = board.getPlayer();
        System.out.println("    collision: " + event.getResults());
        if (event.getResults() == HEALED) {
            player.setHealth(player.getHealth() +1);
        }
        if (event.getResults() == CollisionEvent.Result.SHIELDED) {
            if (!(player instanceof ShieldBuff)) {
                player = new ShieldBuff(player);
                board.setPlayer(player);
                System.out.println("Shield activated!");
                updateViews();
            }
        }
        if (event.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy)event.getPiece();
            int attackPower = target.getAttackPower();
            if (player instanceof ShieldBuff shieldedPlayer && !shieldedPlayer.isUsed()) {
                shieldedPlayer.markUsed();        // shield absorbs hit
                player = shieldedPlayer.getUnwrapped();  // unwrap player to base
                board.setPlayer(player);
                System.out.println("Shield absorbed the hit!");
            } else {
                if ((player.getHealth() - attackPower) < 0) {
                    player.setHealth(0);
                    endGame();
                    updateViews();
                } else {
                    player.setHealth(player.getHealth() - attackPower);
                }
                if (player.getHealth() <= 0) {
                    endGame();
                    updateViews();
                }
            }

            target.setHealth(target.getHealth() - 1);
            totalScore++;
            if (!isLost()) finishedLevel();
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
        updateViews();
        CollisionEvent event = board.moveHero(0, -1);
        System.out.println("    collision: " + event.getResults());
        player = board.getPlayer();
        if (event.getResults() == HEALED) {
            player.setHealth(player.getHealth() +1);
        }
        if (event.getResults() == CollisionEvent.Result.SHIELDED) {
            if (!(player instanceof ShieldBuff)) {
                player = new ShieldBuff(player);
                board.setPlayer(player);
                System.out.println("Shield activated!");
                updateViews();
            }
        }
        if (event.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy)event.getPiece();
            int attackPower = target.getAttackPower();
            if (player instanceof ShieldBuff shieldedPlayer && !shieldedPlayer.isUsed()) {
                shieldedPlayer.markUsed();        // shield absorbs hit
                player = shieldedPlayer.getUnwrapped();  // unwrap player to base
                board.setPlayer(player);
                System.out.println("Shield absorbed the hit!");
            } else {
                if ((player.getHealth() - attackPower) < 0) {
                    player.setHealth(0);
                    endGame();
                    updateViews();
                } else {
                    player.setHealth(player.getHealth() - attackPower);
                }
                if (player.getHealth() <= 0) {
                    endGame();
                    updateViews();
                }
            }

            // Enemy takes damage, level checks, etc.
            target.setHealth(target.getHealth() - 1);
            totalScore++;
            if (!isLost()) finishedLevel();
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
        updateViews();
        CollisionEvent event = board.moveHero(0, 1);

        if (event.getResults() == HEALED) {
            player.setHealth(player.getHealth() +1);
        }
        if (event.getResults() == CollisionEvent.Result.SHIELDED) {
            if (!(player instanceof ShieldBuff)) {
                player = new ShieldBuff(player);
                board.setPlayer(player);
                System.out.println("Shield activated!");
                updateViews();
            }
        }
        if (event.getResults() == ATTACKED) {
            MyEnemy target = (MyEnemy)event.getPiece();
            int attackPower = target.getAttackPower();
            if (player instanceof ShieldBuff shieldedPlayer && !shieldedPlayer.isUsed()) {
                shieldedPlayer.markUsed();        // shield absorbs hit
                player = shieldedPlayer.getUnwrapped();  // unwrap player to base
                board.setPlayer(player);
                System.out.println("Shield absorbed the hit!");
            } else {
                if ((player.getHealth() - attackPower) < 0) {
                    player.setHealth(0);
                    endGame();
                    updateViews();
                } else {
                    player.setHealth(player.getHealth() - attackPower);
                }
                if (player.getHealth() <= 0) {
                    endGame();
                    updateViews();
                }
            }

            // Enemy takes damage, level checks, etc.
            target.setHealth(target.getHealth() - 1);
            totalScore++;
            if (!isLost()) finishedLevel();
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
