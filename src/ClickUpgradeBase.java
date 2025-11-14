public abstract class ClickUpgradeBase {        /** Gemeinsame Eigenschaften für alle Upgrades: */
    protected int cost;                         /** Kosten für den nächsten Kauf */

    protected int level = 0;                    /** Wie oft das Upgrade gekauft wurde */

    /** Diese Methode muss jede Unterklasse selbst implementieren!
    * Sie beschreibt, was passieren soll, wenn das Upgrade angewendet wird */
    public abstract void apply(GameState game);

    /** Die Kauf-Logik für alle Upgrades: */
    public void buy(GameState game) {
        if (game.getPoints() >= cost) {             /** Genug Punkte? */
            game.addPoints(-cost);                  /** Zieht Kosten ab */

            level++;                                /** Erhöht Level */

            apply(game);                            /** Ausführen */

            cost = (int)(cost * 1.5);               /** Erhöht die Kosten */
        }
    }

    /** Button-Text für das Upgrade */
    public abstract String getLabelText();
}