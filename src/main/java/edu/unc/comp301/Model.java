package edu.unc.comp301;


import edu.unc.comp301.board.BoardImpl;
import edu.unc.comp301.board.Posn;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.piece_classes.MyPlayer;

public interface Model extends Subject {
  int getWidth();

  int getHeight();

  int getCurScore();

  int getTotalScore();

  int getRequiredScore();

  int getLevel();

  Piece get(Posn p);

  // Change status from IN_PROGRESS and END_GAME
  STATUS getStatus();

  void startGame();

  void endGame();

  void moveUp();

  void moveDown();

  void moveLeft();

  void moveRight();

  BoardImpl getBoard();

  void setLevel(int level);

  void removeAllViews();

  void setPlayer(MyPlayer player);

  int getHighScore();


  void setStatus(STATUS status);

  void setPlayerSelect(int i);

  int getPlayerSelect();


  enum STATUS {
    END_GAME,
    IN_PROGRESS,
    GAME_OVER,
    LEVEL_FINISHED
  }
}
