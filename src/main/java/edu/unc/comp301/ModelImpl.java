package edu.unc.comp301;

import edu.unc.comp301.Model;
import edu.unc.comp301.board.Board;
import edu.unc.comp301.board.BoardImpl;
import edu.unc.comp301.board.Posn;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.piece_classes.MyTreasure;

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
    private int highScore;
    private int level;
    private STATUS status;


    public ModelImpl(int width, int height) {
        this.width = width;
        this.height = height;
        board = new BoardImpl(width, height);
        this.curScore = 0;
        this.highScore = 0;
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
    public int getHighScore() {
        return highScore;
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

        MyTreasure treasure = new MyTreasure();
    }

    @Override
    public void endGame() {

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
