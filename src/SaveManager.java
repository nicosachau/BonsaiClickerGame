import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

/**
 * @author Nico
 * Diese Klasse sorgt für das aktive Speichern und Laden des SPielstands.
 */

public class SaveManager {

    /**
     * Liefert den Dateipfad, unter dem der Spielstand gespeichert wird
     * Hier im Home-Verzeichnis des Benutzers, Datei heißt "save.dat"
     */
    private static File getSaveFile() {
        String home = System.getProperty("user.home");
        return new File(home, "save.dat");  // .dat gibt an, dass es sich um eine Binärdatei handelt in der Java Objekte abgelegt werden
    }

    /**
     * Der von SaveData übergebene Spielstand wird in dieser Methode in die Datei geschrieben & mögliche Exceptions
     * abgefangen, damit das SPiel nicht abstürzt
     */
    public static void saveGame(SaveData data) {
        File saveFile = getSaveFile();

        /**
         * Versuch des Schreibvorgangs in eine Datei
         */
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(saveFile))) {

            /**
             * aktuellen Zeitstempel setzen
             */
            data.lastSavedTimestamp = System.currentTimeMillis();

            /**
             * Objekt schreiben
             */
            out.writeObject(data);


            /**
             * abfangen von Schreibfehlern damit das Spiel weiterläuft
             */
        } catch (IOException e) {
            System.err.println("Fehler beim Speichern des Spielstands: " + e.getMessage());
        }
    }

    /**
     * Speichert die Statistik-Daten zusammen mit anderen Spielständen
     * @param data Das SaveData-Objekt, das gespeichert werden soll
     * @param statistik Die Statistik-Instanz, die gespeichert werden soll
     */
    public static void saveGame(SaveData data, Statistik statistik) {
        statistik.saveTo(data); // Statistik-Daten in SaveData übertragen
        saveGame(data); // Bestehende Methode aufrufen
    }

    /**
     * Lädt den Spielstand aus der Datei.
     * Falls die Datei nicht existiert oder fehlerhaft ist, wird ein neues SaveData-Objekt zurückgegeben
     */
    public static SaveData loadGame() {
        File saveFile = getSaveFile();

        /**
         * Überprüfung ob eine Datei existiert
         */
        if (!saveFile.exists() || saveFile.length() == 0) {

            /**
             * falls nicht wird ein leeres Default-Objekt zurückgegeben
             */
            return null;
        }

        /**
         * Versuch das Objekt aus der Datei einzulesen
         */
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(saveFile))) {
            Object obj = in.readObject();

            if (obj instanceof SaveData) {
                SaveData data = (SaveData) obj;
                return data;

            } else {
                /**
                 * Falls der Datentyp in der Datei unpassend ist, wird ebenfalls ein leeres Default-Objekt zurückgegeben
                 */
                return new SaveData();
            }
            /**
             * Fehler durch Exceptions abfangen, um Programmfluss zu gewährleisten
             */
        } catch (IOException | ClassNotFoundException e) {

            /**
             * ist die Datei kaputt oder z.B. inkompatibel mit der aktuellen Version der serialVersionUID, welche beim letzten speichern übergeben wurde, wird ein default-Objekt zurückgegeben
             */
            System.err.println("Fehler beim Laden des Spielstands: " + e.getMessage());
            return new SaveData();
        }
    }

    /**
     * Lädt die Statistik-Daten zusammen mit anderen Spielständen
     * @param statistik Die Statistik-Instanz, die wiederhergestellt werden soll
     */
    public static SaveData loadGame(Statistik statistik) {
        SaveData data = loadGame(); // Bestehende Methode aufrufen
        if (data != null) {
            statistik.loadFrom(data); // Statistik-Daten aus SaveData wiederherstellen
        }
        return data;
    }
}
