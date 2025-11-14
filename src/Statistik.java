import java.io.Serializable;

import processing.core.PApplet;

/**
 * verwaltet und zeigt Spielstatistiken
 * speichert Informationen wie die Gesamtzahl der Setzlinge, Zahl der Klicks, Spielzeit,
 * Ausgaben Upgrades, Anzahl Upgrades und erreichte Achievements
 *
 * @author Victoria
 */
public class Statistik implements Serializable {
    /** Gesamtzahl Setzlinge  */
    private int gesamtSetzlinge = 0;
    /** Anzahl Klicks */
    private int baumKlicks = 0;
    /** Zeitstempel Spielstart in Millisekunden */
    private long spielStartMillis;
    /** Gesamtbetrag für Upgrades ausgegeben*/
    private int ausgegebenFuerUpgrades = 0;
    /** Anzahl gekaufter Upgrades */
    private int upgradesGekauft = 0;
    /** Anzahl erreichter Achievements */
    private int achievementsErreicht = 0;
    /** Gesamtanzahl möglichen Achievements */
    private int achievementsGesamt = 0;

    /**
     * Konstruktor für die {@code Statistik}-Klasse
     * Initialisiert Statistik und legt Gesamtzahl der Achievements fest
     * @param achievementsGesamt  Gesamtzahl verfügbarer Achievements
     */
    public Statistik(int achievementsGesamt) {
        this.spielStartMillis = System.currentTimeMillis();
        this.achievementsGesamt = achievementsGesamt;
    }

    /**
     * Erhöht Gesamtzahl der Setzlinge um den angegebenen Wert
     * @param anzahl Die Anzahl der hinzugefügten Setzlinge.
     */
    public void addSetzlinge(int anzahl) {
        gesamtSetzlinge += anzahl;
    }

    /**
     * Erhöht Anzahl der tatsächlich getätigten Klicks um eins
     */
    public void addBaumKlick() {
        baumKlicks++;
    }

    /**
     * Erhöht Anzahl der gekauften Upgrades und summiert Ausgaben
     * @param kosten  Kosten des gekauften Upgrades
     */
    public void addUpgradeKauf(int kosten) {
        upgradesGekauft++;
        ausgegebenFuerUpgrades += kosten;
    }

    /**
     * Setzt Anzahl erreichter Achievements
     * @param erreicht Anzahl erreichter Achievements
     */
    public void setAchievementsErreicht(int erreicht) {
        this.achievementsErreicht = erreicht;
    }

    /**
     * Zeichnet Statistik-Anzeige
     * Überschrift zentriert, Statistiken linksbündig darunter
     * @param app Das aktuelle {@code PApplet}-Objekt (Processing-Zeichenfläche)
     * @param x X-Position der Mitte der Box
     * @param y Y-Position der Mitte der Box
     * @param w Breite der Box
     * @param h Höhe der Box
     */
    public void draw(PApplet app, int x, int y, int w, int h) {
        // Überschrift zentriert
        app.fill(70);
        app.textAlign(app.CENTER, app.TOP);
        app.textSize(16);
        app.text("Statistik:", x, y - h/2 + 10);

        // Statistiken linksbündig
        app.textAlign(app.LEFT, app.TOP);
        int textX = x - w/2 + 15;
        int textY = y - h/2 + 32;
        int line = 0;

        app.text("Setzlinge gesamt per Klick: " + gesamtSetzlinge, textX, textY + line++ * 22);
        app.text("Baum geklickt: " + baumKlicks + "x", textX, textY + line++ * 22);
        app.text("Spielzeit: " + getSpielzeitString(), textX, textY + line++ * 22);
        app.text("Für Upgrades ausgegeben: " + ausgegebenFuerUpgrades, textX, textY + line++ * 22);
        app.text("Upgrades gekauft: " + upgradesGekauft, textX, textY + line++ * 22);
        app.text("Achievements: " + achievementsErreicht + " / " + achievementsGesamt, textX, textY + line++ * 22);
    }

    /**
     * vergangene Spielzeit im Format "hh:mm:ss"
     * @return vergangene Spielzeit als String
     */
    private String getSpielzeitString() {
        long sekunden = (System.currentTimeMillis() - spielStartMillis) / 1000;
        long stunden = sekunden / 3600;
        long minuten = (sekunden % 3600) / 60;
        long restSek = sekunden % 60;
        return String.format("%02d:%02d:%02d", stunden, minuten, restSek);
    }

    /**
     * Überträgt die Statistik-Daten in ein SaveData-Objekt
     * @param data Das SaveData-Objekt, in das die Daten gespeichert werden
     */
    public void saveTo(SaveData data) {
        data.gesamtSetzlinge = this.gesamtSetzlinge;
        data.baumKlicks = this.baumKlicks;
        data.ausgegebenFuerUpgrades = this.ausgegebenFuerUpgrades;
        data.upgradesGekauft = this.upgradesGekauft;
        data.achievementsErreicht = this.achievementsErreicht;
        data.achievementsGesamt = this.achievementsGesamt;
        data.spielStartMillis = this.spielStartMillis; // Spielzeit speichern
    }

    /**
     * Stellt die Statistik-Daten aus einem SaveData-Objekt wieder her
     * @param data Das SaveData-Objekt, aus dem die Daten geladen werden
     */
    public void loadFrom(SaveData data) {
        this.gesamtSetzlinge = data.gesamtSetzlinge;
        this.baumKlicks = data.baumKlicks;
        this.ausgegebenFuerUpgrades = data.ausgegebenFuerUpgrades;
        this.upgradesGekauft = data.upgradesGekauft;
        this.achievementsErreicht = data.achievementsErreicht;
        this.achievementsGesamt = data.achievementsGesamt;
        this.spielStartMillis = data.spielStartMillis;
    }

    /**
     * Gibt den Zeitstempel des Spielstarts zurück
     * @return Zeitstempel des Spielstarts in Millisekunden
     */
    public long getSpielStartMillis() {
        return spielStartMillis;
    }
}
