public class GameState {
    private int points = 0;         /** Speichert den aktuellen Punktestand*/

    private int clickPower = 1;     /** Speichert die Klickkraft */

    private int autoClickMultiplier = 1; // Multiplikator für Auto-Click-Ertrag

    /** Methode zum Hinzufügen von Punkten */
    public void addPoints(int amount) {
        this.points += amount;      /** Beispiel: addPoints(5) erhöht die Punkte um 5 */
    }

    /** Methode zum Erhöhen der Klickkraft */
    public void increaseClickPower(int amount) {
        this.clickPower += amount;  /** Beispiel: increaseClickPower(1) erhöht die Klickkraft um 1 */
    }

    /** Gibt den aktuellen Punktestand zurück */
    public int getPoints() {
        return points;
    }

    /** Gibt die aktuelle Klickkraft zurück */
    public int getClickPower() {
        return clickPower;
    }

    // Setzt den Punktestand (wird beim Laden genutzt)
    public void setPoints(int points) {
        this.points = points;
    }

    // Setzt die Klickkraft (wird beim Laden genutzt)
    public void setClickPower(int clickPower) {
        this.clickPower = clickPower;
    }
    public void setAutoClickMultiplier(int multiplier) {
        this.autoClickMultiplier = multiplier;
    }

    public int getAutoClickMultiplier() {
        return autoClickMultiplier;
    }

    public int calculateSetzlingeProSekunde(AutoClicker autoClicker) {
        return autoClicker.getLevel() * getAutoClickMultiplier();
    }
}