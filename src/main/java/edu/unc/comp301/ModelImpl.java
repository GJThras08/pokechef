package edu.unc.comp301;

import edu.unc.comp301.Model;
import edu.unc.comp301.board.Posn;
import edu.unc.comp301.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements Model{
    List<Observer> views = new ArrayList<>();

    public ModelImpl() {

    }

    @Override
    public int getWidth() {
        return 0;
    }

    @Override
    public int getHeight() {
        return 0;
    }

    @Override
    public int getCurScore() {
        return 0;
    }

    @Override
    public int getHighScore() {
        return 0;
    }

    @Override
    public int getLevel() {
        return 0;
    }

    @Override
    public Piece get(Posn p) {
        return null;
    }

    @Override
    public STATUS getStatus() {
        return null;
    }

    @Override
    public void startGame() {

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
