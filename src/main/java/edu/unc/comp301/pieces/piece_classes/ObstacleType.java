package edu.unc.comp301.pieces.piece_classes;

public enum ObstacleType {
    FIRE_PIT       ("Fire Pit",       "Fire_Pit.png"),
    FIRE_ROCK      ("Fire Rock",      "Fire_Rock.png"),
    SNOWY_TREE     ("Snowy Tree",     "Snowy_Tree.png"),
    TREE           ("Tree",           "Tree.png"),
    ROCK           ("Rock",           "Rock.png");

    // adjust to match your classpath layout:
    private static final String BASE_PATH = "/resources/";

    private final String displayName;
    private final String fileName;

    ObstacleType(String displayName, String fileName) {
        this.displayName = displayName;
        this.fileName = fileName;
    }

    @Override
    public String toString() {
        return displayName;
    }

    /**
     * @return the resource path to this obstacle’s image
     *         (e.g. "/resources/Fire_Pit.png")
     */
    public String getFilePath() {
        return BASE_PATH + fileName;
    }
}
