package edu.unc.comp301.board;

import edu.unc.comp301.pieces.piece_classes.*;
import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

import java.util.List;
import java.util.Random;

public class BoardImpl implements Board {
    private int width;
    private int height;
    private Piece[][] board;
    private Posn posn;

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

    //Init
    public void init(int enemies, int treasures, int walls) {
        for (int i = 0; i < this.height; i++) {
            for (int j = 0; j < this.width; j++) {
                board[i][j] = null;
            }
        }

        //Required Pieces: Player, Enemy, Treasure, Obstacle
        randomizePlacement(new MyPlayerGio());
        for (int i = 0; i < enemies; i++) {
            randomizePlacement(new MyEnemy());
        }
        for (int i = 0; i < treasures; i++) {
            randomizePlacement(new MyTreasure());
        }
        for (int i = 0; i < walls; i++) {
            randomizePlacement(new MyObstacle());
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
        Posn playerPos = null;
        Player player = null;
        for (int row = 0; row <= height; row++) {
            for (int col = 0; col <= width; col++) {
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
            return null;
        }
        int newRow = playerPos.getRow() + drow;
        int newCol = playerPos.getCol() + dcol;
        if (newRow < 0 || newRow >= height || newCol < 0 || newCol >= width) {
            return new CollisionEvent(0, );
        }

        Piece target = board[newRow][newCol];
        if (target instanceof Obstacle) {
            return;
        }
        board[playerPos.getRow()][playerPos.getCol()] = null;
        board[newRow][newCol] = (Piece) player;
        ((Piece) player).setPosn(new Posn(newRow, newCol));
    }

    @Override
    public CollisionEvent moveEnemy() {

    }
}
