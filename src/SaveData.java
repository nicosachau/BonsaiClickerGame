import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * @author Nico
 * Diese Klasse sammelt erstmal alle Variablen, die persistent sein sollen in einer Daten-Schachtel
 * und implementiert Serializable um die Java Funktion zu nutzen, dass die Daten automatisch in eine
 * Datei geschrieben werden können
 */

public class SaveData implements Serializable {

    /**
     * Variable für den aktuellen Punktestand/Menge der Setzlinge auf dem Konto
     */
    public long setzlinge = 0;

    /**
     * Variable für die aktuelle Anzahl wie viele Setzlinge pro Klick generiert werden
     */
    public double setzlingeProKlick = 0;

    /**
     * Variable für die aktuelle Anzahl wie viele Setzlinge pro Sekunde generiert werden
     */
    public double setzlingeProSekunde = 0;

    /**
     * HashMap für die bisher gekauften automationUpgrades und ihre Stückzahl
     */
    public Map<String, Integer> automationUpgrades = new HashMap<>();

    /**
     * HashMap für die bisher gekauften clickerUpgrades und ihre Stückzahl
     */
    public Map<String, Integer> clickerUpgrades = new HashMap<>();

    /**
     * HashSet für die bisher freigeschalteten achievements
     */
    private Set<String> achievements = new HashSet<>();

    /**
     * long variable für den letzten Speicherzeitpunkt
     */
    public long lastSavedTimestamp = System.currentTimeMillis();

    /**
     * Statistik-Daten
     */
    public int gesamtSetzlinge = 0;
    public int baumKlicks = 0;
    public int ausgegebenFuerUpgrades = 0;
    public int upgradesGekauft = 0;
    public int achievementsErreicht = 0;
    public int achievementsGesamt = 0;

    /**
     * Zeitstempel des Spielstarts in Millisekunden
     */
    public long spielStartMillis = System.currentTimeMillis();

    /**
     * Hier wird ein Default Konstruktor erstellt
     */
    public SaveData(){
    }

    /**
     * Getter Methode für achievements
     */
    public Set<String> getAchievements() {
        return achievements;
    }

    /**
     * Setter Methode für achievements
     */
    public void setAchievements(Set<String> achievements) {
        this.achievements = achievements;
    }

    /**
     * Getter und Setter für Statistik-Daten
     */
    public int getGesamtSetzlinge() {
        return gesamtSetzlinge;
    }

    public void setGesamtSetzlinge(int gesamtSetzlinge) {
        this.gesamtSetzlinge = gesamtSetzlinge;
    }

    public int getBaumKlicks() {
        return baumKlicks;
    }

    public void setBaumKlicks(int baumKlicks) {
        this.baumKlicks = baumKlicks;
    }

    public int getAusgegebenFuerUpgrades() {
        return ausgegebenFuerUpgrades;
    }

    public void setAusgegebenFuerUpgrades(int ausgegebenFuerUpgrades) {
        this.ausgegebenFuerUpgrades = ausgegebenFuerUpgrades;
    }

    public int getUpgradesGekauft() {
        return upgradesGekauft;
    }

    public void setUpgradesGekauft(int upgradesGekauft) {
        this.upgradesGekauft = upgradesGekauft;
    }

    public int getAchievementsErreicht() {
        return achievementsErreicht;
    }

    public void setAchievementsErreicht(int achievementsErreicht) {
        this.achievementsErreicht = achievementsErreicht;
    }

    public int getAchievementsGesamt() {
        return achievementsGesamt;
    }

    public void setAchievementsGesamt(int achievementsGesamt) {
        this.achievementsGesamt = achievementsGesamt;
    }

    /**
     * Erzeugt ein SaveData-Objekt aus dem aktuellen Spielzustand
     * Wird beim Speichern aufgerufen
     */
    public static SaveData fromGame(GameState gameState,
                                    ClickUpgrade clickUpgrade,
                                    AutoClicker autoClicker,
                                    GiesskanneUpgrade giesskanneUpgrade,
                                    Achievements achievements,
                                    DuengerUpgrade duengerUpgrade) {
        SaveData data = new SaveData();
        data.setzlinge = gameState.getPoints();                     // Punktestand
        data.setzlingeProKlick = gameState.getClickPower();         // Klickstärke
        data.setzlingeProSekunde = autoClicker.getLevel();          // Auto-Click-Rate

        /**
         * Speichern der Upgrade Level in den HashMaps
         */
        data.clickerUpgrades.put("ClickUpgrade", clickUpgrade.getLevel());
        data.automationUpgrades.put("AutoClicker", autoClicker.getLevel());
        data.clickerUpgrades.put("Giesskanne", giesskanneUpgrade.getLevel());
        data.clickerUpgrades.put("Duenger", duengerUpgrade.getLevel());

        /**
         * Hier werden die Achievement IDs übergeben
         */
        data.setAchievements(new HashSet<>(achievements.getAchievements()));

        return data;
    }

    /**
     * Überträgt die gespeicherten Daten zurück in die Spielobjekte
     * Wird beim Laden aufgerufen
     */
    public static void applyToGame(SaveData data,
                                   GameState gameState,
                                   ClickUpgrade clickUpgrade,
                                   AutoClicker autoClicker,
                                   GiesskanneUpgrade giesskanneUpgrade,
                                   Achievements achievements,
                                   DuengerUpgrade duengerUpgrade) {
        gameState.setPoints((int) data.setzlinge);                  // Punktestand wiederherstellen
        gameState.setClickPower((int) data.setzlingeProKlick);      // Klickstärke wiederherstellen

        /**
         * achievements wiederherstellen
         */
        achievements.getAchievements().clear();
        for (String id : data.getAchievements()) {
            achievements.addAchievement(id);
        }

        /**
         * Die verschiedenen Level der Upgrades setzen, default 0, falls nciht vorhanden
         */
        // getOrDefault ist eine Methode aus der Java-Standardbibliothek
        clickUpgrade.setLevel(data.clickerUpgrades.getOrDefault("ClickUpgrade", 0));
        autoClicker.setLevel(data.automationUpgrades.getOrDefault("AutoClicker", 0));
        giesskanneUpgrade.setLevel(data.clickerUpgrades.getOrDefault("Giesskanne", 0));
        duengerUpgrade.setLevel(data.clickerUpgrades.getOrDefault("Duenger", 0));
    }
}
