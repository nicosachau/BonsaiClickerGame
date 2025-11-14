/**
 * @author Jasper
 * Dünger erhöht die Setzlinge pro Klick
 * nutzt die Basisklasse ClickUpgradeBase
 */
public class DuengerUpgrade extends ClickUpgradeBase {

    /**
     * Konstruktor: Initialisiert die Anfangskosten des Upgrades auf 20 Punkte
     */
    public DuengerUpgrade() {
        this.cost = 20;
    }

    /**
     * Gibt das aktuelle Level des Upgrades zurück
     *
     * @return das Level des Upgrades
     */
    public int getLevel() {
        return level;
    }

    /**
     * Gibt die aktuellen Kosten des Upgrades zurück
     *
     * @return die Kosten des Upgrades
     */
    public int getCost() {
        return cost;
    }

    /**
     * Wendet das Upgrade an: Erhöhr Setzlinge pro Klick um 10%
     *
     * @param game der aktuelle Spielzustand
     */
    @Override
    public void apply(GameState game) {
        int currentClickPower = game.getClickPower();
        game.setClickPower((int) (currentClickPower * 1.1)); // Hier kann man die Prozentzahl für die erhöhung einstellen
    }

    /**
     * Gibt Name und Kosten des Upgrades zurück
     *
     * @return der Text für Name und Kosten des Upgrades
     */
    @Override
    public String getLabelText() {
        return "Dünger (Level " + level + ") - Kosten: " + cost;
    }

    /**
     * Setzt das Level des Upgrades und berechnet die Kosten basierend auf dem Level
     *
     * @param level das neue Level des Upgrades
     */
    public void setLevel(int level) {
        this.level = level;
        this.cost = 20;
        for (int i = 0; i < level; i++) {
            this.cost = (int) (this.cost * 1.5);
        }
    }
}
