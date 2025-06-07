package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

public class MyTreasure extends APiece implements Treasure{
    IngredientType ingredientType;

    public MyTreasure(IngredientType ingredientType) {
        super(ingredientType.toString(), ingredientType.getFilePath());
        this.ingredientType = ingredientType;
    }

    public MyTreasure() {
        super("Default Treasure", "/lettuce.png");
        this.ingredientType = IngredientType.LETTUCE;
    }
}
