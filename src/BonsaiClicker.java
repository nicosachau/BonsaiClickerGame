import processing.core.PApplet;
import processing.core.PImage;


/**
 * Hauptklasse für das BonsaiClicker-Spiel.
 * Verwaltet das Hauptspiel, die Oberfläche, Eingaben und die Spiellogik.
 */
public class BonsaiClicker extends PApplet {
    /** Zählt die Klicks innerhalb der aktuellen Sekunde für Anti-Cheat und Achievements. */
    int clicksInCurrentSecond = 0;
    /** Zeitstempel des Beginns der aktuellen Klick-Sekunde (in Millisekunden). */
    long lastSecondTimestamp = 0;

    int lastSavedPoints = -1;
    long lastAutoSaveTime = 0;


    int buttonX, buttonY, buttonSize;       /** Hintergrundbild für das Spiel. */
    PImage hintergrund;         /** Bild des Bonsai-Baums. */
    PImage bonsai_img;          /** Bonsai-Objekt, das den Baum repräsentiert und animiert. */
    Bonsai bonsai;              /** Bild für den Shop-Hintergrund. */
    PImage shop;
    PImage vorhang;
    PImage upgradeIcon;
    PImage upgradeIconGiesskanne;
    PImage upgradeIconDuenger;
    PImage upgradeIconWachstumselixier;
    PImage sonneIcon; // Icon für AutoClicker
    PImage schereIcon; // Icon für ClickUpgrade

    //Achievement Bedingungen
    /** Objekt zur Verwaltung der Achievements. */
    Achievements achievements;
    boolean hasClicked = false;         /** Gibt an, ob der Spieler mindestens einmal geklickt hat (für Achievement). */


    //Shop/Upgrades
    GameState gameState;            /** Objekt zur Verwaltung des Spielzustands (z. B. Punktestand, Upgrades). */
    ClickUpgrade clickUpgrade;          /** Upgrade für mehr Punkte pro Klick. */
    AutoClicker autoClicker;            /** Automatischer Klicker (generiert Punkte passiv). */
    GiesskanneUpgrade giesskanneUpgrade;
    DuengerUpgrade duengerUpgrade;
    WachstumselixierPowerUp wachstumselixierPowerUp; // Wachstumselixier-Objekt
    /** Upgrade für die Gießkanne (passive Boni). */

    /** Statistik-Objekt */
    Statistik statistik; // Statistik-Objekt

    long spielStartZeit = 0; // Startzeit für das Zeit-Achievement

    /**
     * Legt die Fenstergröße des Spiels fest.
     */
    public void settings() {
        size(1280, 720);
    }

    /**
     * Initialisiert das Spiel, lädt Bilder, erstellt Objekte und lädt ggf. einen gespeicherten Spielstand.
     */
    public void setup() {
        hintergrund = loadImage("hintergrund.png");

        bonsai_img = loadImage("bonsai_baum.png");
        bonsai = new Bonsai(100, 250, 300, 300, loadImage("bonsai_baum.png"));

        shop = loadImage("hintergrund_shop.png");
        vorhang = loadImage("vorhang.png");

        upgradeIcon = loadImage("TestUpgrade.png"); //wird micht mehr verwendet
        upgradeIconGiesskanne = loadImage("gießkanne.png");
        upgradeIconDuenger = loadImage("duenger.png");
        upgradeIconWachstumselixier = loadImage("wachstumselixier.png");
        sonneIcon = loadImage("sonne.png");
        schereIcon = loadImage("schere.png");

        buttonSize = 100;
        buttonX = 250;
        buttonY = height / 2;

        textAlign(CENTER, CENTER);
        textSize(32);

        achievements = new Achievements();


        //Shop/Upgrades
        gameState = new GameState();
        clickUpgrade = new ClickUpgrade();
        autoClicker = new AutoClicker(gameState, statistik, () -> {});
        giesskanneUpgrade = new GiesskanneUpgrade();
        duengerUpgrade = new DuengerUpgrade(); // Initialisiere DüngerUpgrade
        wachstumselixierPowerUp = new WachstumselixierPowerUp(); // Initialisiere Wachstumselixier

        // Statistik initialisieren
        statistik = new Statistik(5); // Initialisiere Statistik mit Gesamtzahl der Achievements
        SaveData data = SaveManager.loadGame(statistik); // Lade Spielstand und Statistik
        if (data != null) {
            SaveData.applyToGame(data, gameState, clickUpgrade, autoClicker, giesskanneUpgrade, achievements, duengerUpgrade);
        }
        spielStartZeit = statistik.getSpielStartMillis(); // Spielzeit aus Statistik laden
    }

    /**
     * Hauptzeichenmethode: zeichnet das komplette Spielfenster, Oberflächen und prüft auf Autosave.
     */
    public void draw() {
        background(200);
        image(hintergrund, 0, 0, 500, 720);
        image(shop, 500, 0, 500, 720);
        image(vorhang, 1000, 0, 280, 720);
        image(schereIcon, 550, 150, 100, 100); // ClickUpgrade (NEU mit Schere Icon)
        image(sonneIcon, 550, 300, 100, 100); // AutoClicker (NEU mit Sonne)
        image(upgradeIconWachstumselixier, 550, 450, 100, 100);
        image(upgradeIconGiesskanne, 700, 150, 100, 100);
        image(upgradeIconDuenger, 850, 150, 100, 100);
        wachstumselixierPowerUp.update(gameState); // Power-Up Status aktualisieren

        bonsai.draw(this);

        // ClickUpgrade (Gartenschere)
        fill(255);
        textSize(16);
        textAlign(CENTER, TOP);
        String upgradeText = "Gartenschere (Lv. " + clickUpgrade.getLevel() + ")";
        String preisText = "Kosten: " + clickUpgrade.getCost();
        text(upgradeText, 600, 255); // 600 = Mitte des Icons, 255 = leicht darunter
        text(preisText, 600, 275);

        // AutoClicker (Sonne)
        fill(255);
        textSize(16);
        textAlign(CENTER, TOP);
        text("Sonne (Lv. " + autoClicker.getLevel() + ")", 600, 405); // 750 = Mitte des Icons, 255 = darunter
        text("Kosten: " + autoClicker.getCost(), 600, 425);

        // Gießkanne Upgrade
        fill(255);
        textSize(16);
        textAlign(CENTER, TOP);

        text("Gießkanne (Lv. " + giesskanneUpgrade.getLevel() + ")", 750, 255);
        text("Kosten: " + giesskanneUpgrade.getCost(), 750, 275);

        // Dünger Upgrade
        fill(255);
        textSize(18);
        textAlign(CENTER, TOP);

        text("Dünger (Lv. " + duengerUpgrade.getLevel() + ")", 900, 255);
        text("Kosten: " + duengerUpgrade.getCost(), 900, 275);

        // Wachstumselixier
        fill(255);
        textSize(18);
        textAlign(CENTER, TOP);

        text("Wachstumselixier", 600, 555);
        text("Kosten: " + wachstumselixierPowerUp.getPrice(), 600, 575);

        borders();
        textBox(250, 67, 300, 100);
        textBox(750, 53, 150, 60);
        textBox(1150, 53, 220, 60);
        drawLabels();

        // Lage Statistikbox
        textBox(1140, 630, 280, 180); // weiße Box
        statistik.setAchievementsErreicht(achievements.getAchievements().size());
        statistik.draw(this, 1140, 630, 280, 180); // Text in Box

        // Achievement: Geduldiger Gärtner nach 5 Minuten Spielzeit
        if (!achievements.hasAchievement("Geduldiger Gärtner")) {
            long vergangeneZeit = millis() - spielStartZeit;
            if (vergangeneZeit >= 5 * 60 * 1000) { // 5 Minuten in Millisekunden
                achievements.addAchievement("Geduldiger Gärtner");
            }
        }

        // alle 5 Sekunden den aktuellen Punktestand speichern, da diese Zahl sich durch automation passiv ständig verändert
        long now = millis();
        if (gameState.getPoints() != lastSavedPoints && now - lastAutoSaveTime >= 5000) {
            lastSavedPoints = gameState.getPoints();
            lastAutoSaveTime = now;

            SaveData data = SaveData.fromGame(
                    gameState,
                    clickUpgrade,
                    autoClicker,
                    giesskanneUpgrade,
                    achievements,
                    duengerUpgrade
            );
            SaveManager.saveGame(data, statistik); // Speichere Spielstand und Statistik
        }
    }

    /**
     * Wird bei jedem Mausklick aufgerufen.
     * Verarbeitet Klicks auf den Bonsai, Upgrades und prüft auf Cheating.
     */
    @Override
    public void mousePressed() {
        if (bonsai.isClicked(mouseX, mouseY)) {
            gameState.addPoints(gameState.getClickPower());
            bonsai.startAnimation();

            // Statistik: Klick auf Baum und Setzlinge zählen
            statistik.addBaumKlick();
            statistik.addSetzlinge(gameState.getClickPower());

            // Achievement: Erster Klick
            if (!hasClicked) {
                achievements.addAchievement("Bonsai Padawan");
                hasClicked = true;
            }
        }

        long currentTime = millis();

        if (currentTime - lastSecondTimestamp >= 1000) {
            // Eine neue Sekunde beginnt
            clicksInCurrentSecond = 0;
            lastSecondTimestamp = currentTime;
        }

        clicksInCurrentSecond++;

        if (clicksInCurrentSecond > 50 && !achievements.hasAchievement("Cheater")) {
            achievements.addAchievement("Cheater");
        }

        // Test ClickUpgrade in der ersten Shop-Box
        if (mouseX > 550 && mouseX < 650 && mouseY > 150 && mouseY < 250) {
            int levelVorher = clickUpgrade.getLevel();
            int kostenVorher = clickUpgrade.getCost();
            clickUpgrade.buy(gameState);
            if (clickUpgrade.getLevel() > levelVorher) {
                statistik.addUpgradeKauf(kostenVorher); // Statistik: Upgrade-Kauf erfassen
            }
            // Achievement: Gärtner-Guru für 10x Gartenscheren-Kauf
            if (clickUpgrade.getLevel() == 10 && !achievements.hasAchievement("Gärtner-Guru")) {
                achievements.addAchievement("Gärtner-Guru");
            }
        }

        // Test AutoClicker (Sonne)
        if (mouseX > 550 && mouseX < 650 && mouseY > 300 && mouseY < 400) {
            int levelVorher = autoClicker.getLevel();
            int kostenVorher = autoClicker.getCost();
            autoClicker.buy(gameState);
            if (autoClicker.getLevel() > levelVorher) {
                statistik.addUpgradeKauf(kostenVorher); // Statistik: Upgrade-Kauf erfassen
            }
        }

        // Gießkanne Upgrade
        if (mouseX > 700 && mouseX < 800 && mouseY > 150 && mouseY < 250) {
            int levelVorher = giesskanneUpgrade.getLevel();
            int kostenVorher = giesskanneUpgrade.getCost();
            giesskanneUpgrade.buy(gameState);
            if (giesskanneUpgrade.getLevel() > levelVorher) {
                statistik.addUpgradeKauf(kostenVorher); // Statistik: Upgrade-Kauf erfassen
            }
            // Achievement: Gießkannen-Gottheit für 15x Gießkanne
            if (giesskanneUpgrade.getLevel() == 15 && !achievements.hasAchievement("Gießkannen-Gottheit")) {
                achievements.addAchievement("Gießkannen-Gottheit");
            }
        }

        // Dünger Upgrade
        if (mouseX > 850 && mouseX < 950 && mouseY > 150 && mouseY < 250) {
            int levelVorher = duengerUpgrade.getLevel();
            int kostenVorher = duengerUpgrade.getCost();
            duengerUpgrade.buy(gameState);
            if (duengerUpgrade.getLevel() > levelVorher) {
                statistik.addUpgradeKauf(kostenVorher); // Statistik: Upgrade-Kauf erfassen
            }
        }

        // Wachstumselixier
        if (mouseX >= 550 && mouseX <= 650 && mouseY >= 450 && mouseY <= 550) {
            if (wachstumselixierPowerUp.isAvailable() && gameState.getPoints() >= wachstumselixierPowerUp.getPrice()) {
                if (wachstumselixierPowerUp.activeate(gameState)) {
                    statistik.addUpgradeKauf(wachstumselixierPowerUp.getPrice()); // Statistik: Upgrade-Kauf erfassen
                }
            }
        }

        // Nach jeder Änderung speichern:
        SaveData data = SaveData.fromGame(gameState, clickUpgrade, autoClicker, giesskanneUpgrade, achievements, duengerUpgrade);
        SaveManager.saveGame(data, statistik); // Speichere Spielstand und Statistik

    }

    /**
     * Zeichnet Textbox mit weißem Hintergrund.
     * @param x X-Position der Mitte der Box
     * @param y Y-Position der Mitte der Box
     * @param width Breite der Box
     * @param height Höhe der Box
     */
    void textBox(int x, int y, int width, int height){
        fill(255);
        rectMode(CENTER);
        rect(x, y, width, height);
    }

    /**
     * Zeichnet die vertikalen Begrenzungslinien für die Bereiche (Shop etc.).
     */
    void borders(){
        strokeWeight(5);
        line(500,0, 500, 720);
        line(1000, 0, 1000, 720);
    }

    /**
     * Zeichnet die Überschriften und wichtigsten Labels für die Bereiche (Punkte, Shop, Achievements).
     */
    void drawLabels(){
        fill(70);
        text("Setzlinge: " + gameState.getPoints(), (float) 250, 40);
        text("pro Sekunde: " + gameState.calculateSetzlingeProSekunde(autoClicker),250,60);
        text("pro klick: " + gameState.getClickPower(), 250, 80);
        text("Shop", 750, 50);
        text("Achievements", 1150, 50);achievements.displayAchievements(this, 1020, 100);
        text("PowerUps", 700, 450);
        text("Upgrades", 700, 130);
    }

}