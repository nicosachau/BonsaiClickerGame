import javax.swing.*;                   /** Für den Timer (Swing-Variante, nicht java.util.Timer!) */
import java.awt.event.ActionEvent;      /** Für das Timer-Ereignis */
import java.awt.event.ActionListener;

public class AutoClicker {
    private int cost = 25;          /** Startkosten des AutoClickers */
    private int level = 0;          /** Startlevel */
    private GameState gameState;
    private Timer timer;
    private Statistik statistik; // Statistik-Objekt

    public int getLevel() {
        return level;
    }

    public int getCost() {
        return cost;
    }

    /** Konstruktor – wird einmal beim Spielstart aufgerufen */
    public AutoClicker(GameState gameState, Statistik statistik, Runnable runnable) {
        this.gameState = gameState;
        this.statistik = statistik; // Statistik-Objekt speichern

        /** Timer wird jede Sekunde ausgeführt */
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int punkte = level * gameState.getAutoClickMultiplier();
                gameState.addPoints(punkte);
                if (statistik != null && punkte > 0) {
                    statistik.addSetzlinge(punkte); // Statistik aktualisieren
                }
                runnable.run();                     /** Punkte-Anzeige aktualisiert */
            }
        });

        timer.start();                                  /** Startet den Timer (läuft dauerhaft im Hintergrund) */
    }

    /** Kaufmethode – wird aufgerufen, wenn Spieler auf den AutoClicker klickt */
    public void buy(GameState gameState) {
        if (gameState.getPoints() >= cost) {    /** Genug Punkte vorhanden? */
            gameState.addPoints(-cost);         /** Punkte abziehen */

            level++;                            /** Level erhöhen */

            cost = (int) (cost * 1.5);
        }
    }

    // Setzt das Level (wird beim Laden genutzt)
    public void setLevel(int level) {
        this.level = level;
        // Basis‐Kosten wiederherstellen (genau der Wert, den der Konstruktor setzt):
        this.cost = 25;
        // Level‐mal mit 1.5 multiplizieren, um den Preis zu rekonstruieren:
        for (int i = 0; i < level; i++) {
            this.cost = (int) (this.cost * 1.5);
        }
    }
}
