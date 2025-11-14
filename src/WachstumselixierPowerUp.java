/**
 * @author Jasper
 * Kinderklasse von PowerUpBase
 * Auto-Click wird für eine begrenzte Zeit verdoppelt
 */
public class WachstumselixierPowerUp extends PowerUpBase {
    private static final String NAME = "Wachstumselixier";
    private static final String DESCRIPTION = "Verdoppelt Klick- und Auto-Click-Ertrag für 30 Sekunden.";
    private static final int PRICE = 250;
    private static final int DURATION = 30; // Dauer in Sekunden
    private static final int COOLDOWN = 90; // Cooldown in Sekunden

    /**
     * Konstruktor: Initialisiert das Wachstumselixier-Power-Up mit vordefinierten Eigenschaften
     */
    public WachstumselixierPowerUp() {
        super(NAME, DESCRIPTION, PRICE, DURATION, COOLDOWN);
    }

    /**
     * Aktiviert das Wachstumselixier-Power-Up, wenn es verfügbar ist und genügend Punkte vorhanden sind
     *
     * @param gameState der aktuelle Spielzustand
     */
    @Override
    public boolean activeate(GameState gameState) {
        if (isAvailable() && gameState.getPoints() >= price) {
            gameState.addPoints(-price);
            activeSince = System.currentTimeMillis();
            lastUsed = activeSince;
            active = true;
            applyEffect(gameState);
            System.out.println("Wachstumselixier aktiviert!"); // Debug-Ausgabe
            return true;
        } else {
            System.out.println("Nicht genügend Punkte oder Cooldown aktiv!"); // Debug-Ausgabe
            return false;
        }
    }

    /**
     * Wendet den Effekt des Wachstumselixier-Power-Ups an, indem der Auto-Clicker verdoppelt wird
     *
     * @param gameState der aktuelle Spielzustand
     */
    @Override
    public void applyEffect(GameState gameState) {
        gameState.setAutoClickMultiplier(gameState.getAutoClickMultiplier() * 2); // Auto-Click-Ertrag verdoppeln
    }

    /**
     * Entfernt den Effekt des Wachstumselixier-Power-Ups, indem der Auto-Click-Ertrag zurückgesetzt wird
     *
     * @param gameState der aktuelle Spielzustand
     */
    @Override
    public void removeEffect(GameState gameState) {
        gameState.setAutoClickMultiplier(gameState.getAutoClickMultiplier() / 2);
    }
}
