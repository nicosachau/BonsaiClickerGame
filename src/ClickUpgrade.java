public class ClickUpgrade {

    private int cost = 10;      /** Startkosten */

    private int level = 0;      /** Aktuelles Level */

    public int getLevel() {
        return level;
    }
    public int getCost() {
        return cost;
    }

    /** Kauflogik */
    public void buy(GameState game) {

        if (game.getPoints() >= cost) {             /** Genug Punkte? */
            game.addPoints(-cost);                  /** Ziehe die Kosten ab */
            game.increaseClickPower(1);     /** Erhöhe die Klickkraft */

            level++;                                /** Erhöhe Upgrade-Level */

            cost = (int)(cost * 1.2);               /** Multiplikator muss noch eingestellt werden */
        }
    }

    /** Button text */
    public String getLabelText() {
        return "ClickUpgrade (Level " + level + ") - Kosten: " + cost;
    }

    // Setzt das Level (wird beim Laden genutzt)
    public void setLevel(int level) {
        this.level = level;
        // Basis‐Kosten wiederherstellen (genau der Wert, den der Konstruktor setzt):
        this.cost = 10;
        // Level‐mal mit 1.2 multiplizieren, um den Preis zu rekonstruieren:
        for (int i = 0; i < level; i++) {
            this.cost = (int) (this.cost * 1.2);
        }
    }
}