import java.util.ArrayList;
import processing.core.PApplet;

/**
 * @author Emil
 * Die {@code Achievements}-Klasse verwaltet eine Liste von freigeschalteten Erfolgen (Achievements).
 * Sie erlaubt das Hinzufügen, Abfragen und Anzeigen der Achievements im Spiel.
 */

public class Achievements {

    /** Liste aller freigeschalteten Achievements */
    private ArrayList<String> achievements;

    /**
     * Konstruktor der {@code Achievements}-Klasse.
     * Initialisiert eine leere Liste von Achievements.
     */
    public Achievements() {
        achievements = new ArrayList<>();
    }

    /**
     * Gibt die aktuelle Liste aller freigeschalteten Achievements zurück.
     *
     * @return Eine {@code ArrayList<String>} mit den Achievement-Namen.
     */
    public ArrayList<String> getAchievements() {
        return achievements;
    }

    /**
     * Fügt ein neues Achievement hinzu, wenn es noch nicht vorhanden ist.
     *
     * @param achievementText Der Name oder Text des freizuschaltenden Achievements.
     */
    public void addAchievement(String achievementText) {
        if (!achievements.contains(achievementText)) {
            achievements.add(achievementText);
            System.out.println("Achievement freigeschaltet: " + achievementText);
        }
    }

    /**
     * Zeigt alle freigeschalteten Achievements auf dem Bildschirm an.
     *
     * @param app     Das aktuelle {@code PApplet}-Objekt (Processing-Zeichenfläche).
     * @param startX  Die X-Position der ersten Textzeile.
     * @param startY  Die Y-Position der ersten Textzeile.
     */
    public void displayAchievements(PApplet app, int startX, int startY) {
        app.fill(0);
        app.textAlign(app.LEFT, app.TOP);
        app.fill(255);
        app.textSize(18);

        for (int i = 0; i < achievements.size(); i++) {
            app.text("- " + achievements.get(i), startX, startY + i * 20);
        }
    }

    /**
     * Prüft, ob ein bestimmtes Achievement bereits freigeschaltet wurde.
     *
     * @param achievementText Der Name des Achievements, das überprüft werden soll.
     * @return {@code true}, wenn das Achievement bereits vorhanden ist; sonst {@code false}.
     */
    public boolean hasAchievement(String achievementText) {
        return achievements.contains(achievementText);
    }
}
