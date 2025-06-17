package edu.unc.comp301.pieces;

public class CollisionEvent {
  private final int points;
  private final Result res;
  private Piece piece;

  public CollisionEvent(int points, Result res, Piece piece) {
    this.points = points;
    this.res = res;
    this.piece = piece;
  }

  public int getPoints() {
    return points;
  }

  public Result getResults() {
    return res;
  }

  public Piece getPiece() { return piece;}

  public enum Result {
    CONTINUE,
    GAME_OVER,
    NEXT_LEVEL,
    NONE,
    ATTACKED,
    HEALED,
    SHIELDED;
  }
}
