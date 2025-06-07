package edu.unc.comp301.pieces.piece_classes;

public enum EnemyType {
    BEEF      ("Beef", "enemies/beef_enemy.png"),
    BUNS      ("Buns", "enemies/buns_enemy.png"),
    CINNAMON  ("Cinnamon", "enemies/cinnamon_enemy.png"),
    EGG       ("Egg", "enemies/egg_enemy.png"),
    FLOUR     ("Flour", "enemies/flour_enemy.png"),
    LETTUCE   ("Lettuce", "enemies/lettuce_enemy.png"),
    TOMATO    ("Tomato", "enemies/tomato_enemy.png"),
    SUGAR     ("Sugar", "enemies/sugar_enemy.png");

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
     *         (e.g. "/resources/beef_enemy.png")
     */
    public String getFilePath() {
        return BASE_PATH + fileName;
    }
}
