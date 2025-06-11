package edu.unc.comp301.pieces.piece_classes;

import edu.unc.comp301.pieces.requirements.*;
import edu.unc.comp301.pieces.*;

public class HealthBuff extends APiece implements Buff {
    private int health_amount;

    public HealthBuff() {
        super("Health Potion", "health_pot.png");
        this.health_amount = 1;
    }

    public int getHealth_amount() {
        return health_amount;
    }
}
