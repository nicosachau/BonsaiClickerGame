/** Diese Klasse ist ein konkretes Upgrade und erweitert die abstrakte Basisklasse */
public class GiesskanneUpgrade extends ClickUpgradeBase {

    /** Wie viel soll das Upgrade Kosten? */
    public GiesskanneUpgrade() {
        this.cost = 15;
    }

    public int getLevel() {
        return level;
    }
    public int getCost() {
        return cost;
    }

    /** Diese Methode wird aufgerufen, wenn das Upgrade gekauft wurde. */
    @Override
    public void apply(GameState game) {
        game.increaseClickPower(2);
    }

    /** Gibt den aktuellen Text für den Button zurück, */
    @Override
    public String getLabelText() {
        return "Gießkanne (Level " + level + ") - Kosten: " + cost;
    }

    // Setzt das Level (wird beim Laden genutzt)
    public void setLevel(int level) {
        this.level = level;
        // Basis‐Kosten wiederherstellen (genau der Wert, den der Konstruktor setzt):
        this.cost = 15;
        // Level‐mal mit 1.5 multiplizieren, um den Preis zu rekonstruieren:
        for (int i = 0; i < level; i++) {
            this.cost = (int) (this.cost * 1.5);
        }
    }
}