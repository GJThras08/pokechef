package edu.unc.comp301.board;


import edu.unc.comp301.pieces.CollisionEvent;
import edu.unc.comp301.pieces.Piece;
import edu.unc.comp301.pieces.piece_classes.*;
import edu.unc.comp301.pieces.requirements.Player;

import java.lang.reflect.Array;
import java.util.ArrayList;

/** Defines the public operations on the game board. */
public interface Board {

  void init(ArrayList<MyEnemy> enemies, ArrayList<MyObstacle> treasures, ArrayList<HealthBuff> healthBuffs, ArrayList<ShieldPiece> shieldBuffs, MyPlayer player);

  int getWidth();

  int getHeight();

  Piece get(Posn posn);

  CollisionEvent moveHero(int drow, int dcol);

  CollisionEvent moveEnemies();

  MyPlayer getPlayer();

  void setPlayer(MyPlayer player);
}
