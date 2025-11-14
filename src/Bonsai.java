import processing.core.PApplet;
import processing.core.PImage;

public class Bonsai {

    /**
     * Die Klasse Bonsai repräsentiert eine Bonsai-Grafik, die in einer Processing-Umgebung
     * gezeichnet und animiert werden kann.
     */

    private int x, y, w, h;  /** X-Position des Bonsais. Y-Position des Bonsais. Breite des Bonsais. Höhe des Bonsais. */
    private PImage img;     /** Bild, das den Bonsai darstellt. */
    private float offsetY = 0;  /** Vertikaler Versatz für die Animation. */
    private boolean isAnimating = false;    /** Gibt an, ob gerade eine Animation läuft. */
    private int animationFrame = 0;      /** Aktueller Frame der Animation. */
    private int animationDuration = 10;


    /**
     * Erstellt ein neues Bonsai-Objekt.
     * @param x X-Position des Bonsais
     * @param y Y-Position des Bonsais
     * @param w Breite des Bonsais
     * @param h Höhe des Bonsais
     * @param img Bild, das den Bonsai darstellt
     */
    public Bonsai(int x, int y, int w, int h, PImage img) {
        this.x = x; this.y = y; this.w = w; this.h = h; this.img = img;
    }

    /**
     * Zeichnet den Bonsai auf das angegebene PApplet.
     * Falls eine Animation läuft, wird der Bonsai animiert dargestellt.
     * @param p Das PApplet, auf das gezeichnet wird
     */
    public void draw(PApplet p) {
        if (isAnimating) animate();
        p.image(img, x, y + offsetY, w, h);
    }

    /**
     * Überprüft, ob der Bonsai an der angegebenen Mausposition angeklickt wurde.
     * @param mx X-Position des Mauszeigers
     * @param my Y-Position des Mauszeigers
     * @return true, wenn der Bonsai angeklickt wurde, sonst false
     */
    public boolean isClicked(int mx, int my) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    /**
     * Startet die Animation des Bonsais.
     */
    public void startAnimation() {
        isAnimating = true;
        animationFrame = 0;
    }

    /**
     * Führt die Animationslogik für den Bonsai aus.
     * Die Methode wird intern von {@link #draw(PApplet)} aufgerufen.
     */
    private void animate() {
        float progress = (float) animationFrame / animationDuration;
        offsetY = (float) Math.sin(progress * Math.PI) * -20;
        animationFrame++;
        if (animationFrame >= animationDuration) {
            isAnimating = false;
            offsetY = 0;
        }
    }
}

