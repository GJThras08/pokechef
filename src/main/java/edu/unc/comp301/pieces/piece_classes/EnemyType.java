package edu.unc.comp301.pieces.piece_classes;

public enum EnemyType {
    BEEF      ("Beef",    "Beef.png"),
    BUNS      ("Buns",    "Buns.png"),
    CINNAMON  ("Cinnamon","cinnamon.png"),
    EGG       ("Egg",     "Egg.png"),
    FLOUR     ("Flour",   "Flour.png"),
    LETTUCE   ("Lettuce", "enemies/lettuce_enemy.png"),
    TOMATO    ("Tomato", "enemies/tomato_enemy.png"),
    SUGAR     ("Sugar", "sugar.png");

    // classpath folder where your .png’s live:
    private static final String BASE_PATH = "/resources/";

    private final String displayName;
    private final String fileName;

    EnemyType(String displayName, String fileName) {
        this.displayName = displayName;
        this.fileName = fileName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    /**
     * @return the class‐path resource path to this ingredient’s image
     *         (e.g. "/resources/Beef.png")
     */
    public String getFilePath() {
        return BASE_PATH + fileName;
    }
}
