/**
 * @author Jasper
 * abstrakte Klasse für PowerUps
 * definiert die grundlegenden Eigenschaften und Methoden, die von konkreten Power-Ups implementiert werden
 */
public abstract class PowerUpBase {
    protected String name;
    protected String description;
    protected int price;
    protected int duration;
    protected int cooldown;

    protected long activeSince;
    protected long lastUsed;

    protected boolean active = false;

    /**
     * Konstruktor: Initialisiert die Eigenschaften des Power-Ups
     * @param name        der Name des Power-Ups
     * @param description die Beschreibung des Power-Ups
     * @param price       der Preis des Power-Ups
     * @param duration    die Dauer des Power-Ups in Sekunden
     * @param cooldown    die Abklingzeit des Power-Ups in Sekunden
     */
    public PowerUpBase(String name, String description, int price, int duration, int cooldown) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.duration = duration;
        this.cooldown = cooldown;
        this.lastUsed = -cooldown * 1000L; // Cooldown beim Start in die Vergangenheit, damit man es anfangs verwenden kann
    }

    /**
     * Aktiviert das Power-Up und führt es aus, wenn es verfügbar ist
     * @param gameState der aktuelle Spielzustand
     */
    public boolean activeate(GameState gameState) {
        if (isAvailable()) {
            activeSince = System.currentTimeMillis();
            lastUsed = activeSince;
            active = true;
            applyEffect(gameState);
            return true;
        }
        return false;
    }

    /**
     * Aktualisiert den Zustand des Power-Ups und deaktiviert es, wenn Dauer abgelaufen ist
     * @param gameState der aktuelle Spielzustand
     */
    public void update(GameState gameState) {
        if (active && System.currentTimeMillis() - activeSince >= duration * 1000L) {
            deactivate(gameState);
        }
    }

    /**
     * Deaktiviert das Power-Up und entfernt den Effekt
     * @param gameState der aktuelle Spielzustand
     */
    public void deactivate(GameState gameState) {
        if (active) {
            removeEffect(gameState);
            active = false;
            lastUsed = System.currentTimeMillis();
        }
    }


    /**
     * Überprüft, ob das PowerUp verfügbar ist (nicht aktiv und Abklingzeit abgelaufen)
     * @return true, wenn das Power-Up verfügbar ist, sonst false
     */
    public boolean isAvailable() {
        return !active && System.currentTimeMillis() - lastUsed >= cooldown * 1000L;
    }

    /**
     * Gibt den Preis des PowerUps zurück
     * @return der Preis des Power-Ups
     */
    public int getPrice() {
        return price;
    }


    /**
     * Wendet Effekt des PowerUps an
     * @param gameState der aktuelle Spielzustand
     */
    public void applyEffect(GameState gameState) {
    }

    /**
     * Entfernt den Effekt des PowerUps
     * @param gameState der aktuelle Spielzustand
     */
    public void removeEffect(GameState gameState) {
    }
}
