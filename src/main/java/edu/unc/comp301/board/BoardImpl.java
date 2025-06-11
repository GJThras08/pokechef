package edu.unc.comp301.board;

import edu.unc.comp301.Observer;
import edu.unc.comp301.pieces.piece_classes.*;
import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BoardImpl implements Board {
    private int width;
    private int height;
    private Piece[][] board;
    private Posn posn;
    private MyPlayerGio player;
    private int playerRow, playerCol;     // ← track hero pos

    public BoardImpl(int width, int height) {
        this.width = width;
        this.height = height;
        this.board = new Piece[height][width];
    }
    public BoardImpl(Piece[][] newBoard) {
        this.board = newBoard;
        this.height = newBoard.length;
        this.width = newBoard[0].length;
    }

    //Getters and Setters
    public int getWidth() {
        return this.width;
    }
    public int getHeight() {
        return this.height;
    }
    public Piece get(Posn posn) {
        return board[posn.getRow()][posn.getCol()];
    }
    public MyPlayerGio getPlayer() {
        return this.player;
    }
    public Piece[][] getBoard() {
        return this.board;
    }

    //Init
    public void init(ArrayList<MyEnemy> enemies, ArrayList<MyObstacle> obstacles, ArrayList<HealthBuff> healthBuffs) {
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.width; j++) {
                board[i][j] = null;
            }
        }

        //Required Pieces: Player, Enemy, Treasure, Obstacle
        //board[400][225] = player;
        this.player = new MyPlayerGio();
        Posn playerPos = new Posn(height / 2, width / 2);
        this.player.setPosn(playerPos);
        board[playerPos.getRow()][playerPos.getCol()] = this.player;

        for (int i = 0; i < enemies.size(); i++) {
            randomizePlacement(enemies.get(i));
        }
        for (int i = 0; i < obstacles.size(); i++) {
            randomizePlacement(obstacles.get(i));
        }
        for (int i = 0; i < healthBuffs.size(); i++) {
            randomizePlacement(healthBuffs.get(i));
        }
    }

    //Init Helper Class
    public void randomizePlacement(Piece piece) {
        Random rand = new Random();
        boolean tester = true;

        while (tester) {
            int row = rand.nextInt(this.height);
            int col = rand.nextInt(this.width);

            if (this.board[row][col] == null) {
                this.board[row][col] = piece;
                piece.setPosn(new Posn(row, col));
                tester = false;
            }
        }
    }

    @Override
    public String toString() {
        String output = "";
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                Piece piece = board[row][col];
                if (piece == null) {
                    output += ".";
                } else {
                    output += piece.toString();
                }
                output += " ";
            }
            output += "\n";
        }
        return output;
    }

    @Override
    public CollisionEvent moveHero(int drow, int dcol) {
        System.out.println(drow + " " + dcol);
        Posn playerPos = null;
        Player player = null;
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                Piece piece = board[row][col];
                if (piece instanceof Player) {
                    playerPos = new Posn(row, col);
                    player = (Player) piece;
                    break;
                }
            }
            if (playerPos != null) break;
        }
        if (playerPos == null) {
            return new CollisionEvent(0, CollisionEvent.Result.NONE, null);
        }
        int newRow = playerPos.getRow() + drow;
        int newCol = playerPos.getCol() + dcol;

        // check bounds
        if (newRow < 0 || newRow >= height || newCol < 0 || newCol >= width) {
            return new CollisionEvent(0, CollisionEvent.Result.NONE, null);
        }

        Piece target = board[newRow][newCol];
        if (target instanceof Obstacle) {
            return new CollisionEvent(0, CollisionEvent.Result.NONE, target);
        }

        board[playerPos.getRow()][playerPos.getCol()] = null;
        board[newRow][newCol] = (Piece) player;
        ((Piece) player).setPosn(new Posn(newRow, newCol));
        System.out.printf("    moving hero from (%d,%d) to (%d,%d)%n",
                playerPos.getRow(), playerPos.getCol(),
                newRow, newCol);

        if (target instanceof Enemy) {
            return new CollisionEvent(1, CollisionEvent.Result.ATTACKED, target);
        }

        if (target instanceof HealthBuff) {
            return new CollisionEvent(0, CollisionEvent.Result.HEALED, target);
        }

        return new CollisionEvent(0, CollisionEvent.Result.CONTINUE, null);
    }

    @Override
    public CollisionEvent moveEnemies() {
        List<MyEnemy> enemies = new ArrayList<>();
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                Piece piece = board[row][col];
                if (piece instanceof MyEnemy) {
                    enemies.add((MyEnemy) piece);
                }
            }
        }
        Random rand = new Random();
        for (MyEnemy enemy : enemies) {
            Posn oldPos = enemy.getPosn();
            int row = oldPos.getRow();
            int col = oldPos.getCol();

            // 0 = up, 1 = down, 2 = left, 3 = right
            int dir = rand.nextInt(4);
            int drow = 0;
            int dcol = 0;
            switch (dir) {
                case 0: drow = -1; break;
                case 1: drow = +1; break;
                case 2: dcol = -1; break;
                case 3: dcol = +1; break;
            }
            int newRow = row + drow;
            int newCol = col + dcol;
            if (newRow < 0 || newRow >= height || newCol < 0 || newCol >= width) {
                continue;
            }
            Piece target = board[newRow][newCol];
            if (target instanceof MyObstacle || target instanceof MyEnemy) {
                continue;
            }
            if (target instanceof Player) {
                board[row][col] = null;
                board[newRow][newCol] = enemy;
                enemy.setPosn(new Posn(newRow, newCol));
                return new CollisionEvent(0, CollisionEvent.Result.ATTACKED, target);
            }
            board[row][col] = null;
            board[newRow][newCol] = enemy;
            enemy.setPosn(new Posn(newRow, newCol));
        }
        return new CollisionEvent(0, CollisionEvent.Result.NONE, null);
    }
}
