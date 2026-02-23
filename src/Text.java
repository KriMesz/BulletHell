import fri.shapesge.TextBlock;
import fri.shapesge.FontStyle;

/**
 * Used for displaying text
 */

public class Text {
    private String text;
    private int pX;
    private int pY;
    private int size;
    private TextBlock txtBlock;
    
    
    /**
     * Text Constructor
     *
     * @param text text displayed
     * @param pX position X
     * @param pY position Y
     */
    Text (String text, int pX, int pY) {
        this.pX = pX;
        this.pY = pY;
        this.text = text;
        this.size = 20;
        this.txtBlock = new TextBlock(text, pX, pY);
        this.setSize(this.size);
        this.txtBlock.changeColor("white");
        
    }
    
    /**
     * Method setSize
     *
     * @param size desired size of the text
     */
    public void setSize(int size) {
        this.size = size;
        this.txtBlock.changeFont("Times New Roman", FontStyle.PLAIN, size);
        this.update();
    }
    
    /**
     * Method update
     * Updates the text after a change
     */
    private void update() {
        this.txtBlock.changeText(this.text);
        this.txtBlock.changePosition(this.pX, this.pY);
    }
    
    /**
     * Method hide
     * Hides the text
     */
    public void hide() {
        this.txtBlock.makeInvisible();
    }
    
    /**
     * Method show
     * Shows the text after hiding it
     */
    public void show() {
        this.update();
        this.txtBlock.makeVisible();
    }
    
    /**
     * Method setText
     * Changes the text
     * @param text the desired text
     */
    public void setText(String text) {
        this.text = text;
        this.update();
    }
    
    /**
     * Method setPos
     * Sets the position
     * @param pX position x
     * @param pY position y
     */
    public void setPos(int pX, int pY) {
        this.pX = pX;
        this.pY = pY;
        this.update();
    }
}
