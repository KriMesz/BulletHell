import fri.shapesge.Image;
import fri.shapesge.ImageData;

/**
 * Used for displaying images, animations
 * 
 */

public class Img {
    private ImageData imageData;
    private boolean isAnimated;
    private Image img;
    private String imageName;
    private int pX;
    private int pY;
    private int frames;
    private int currentFrame;
    private int cycles;
    private int cycleCounter;
    private int updCounter;
    
    /**
     * Img Constructor
     * Creates a regular image
     *
     * @param imageName name of the image
     */
    public Img(String imageName) {
        this.pX = 100;
        this.pY = 100;
        this.imageName = imageName;
        this.imageData = new ImageData("../resource/image/" + imageName + ".png");
        this.img = new Image(this.imageData, this.pX, this.pY);
        this.img.makeVisible();
        this.isAnimated = false;
    }
    
    /**
     * Img Constructor
     * Creates an animated image
     *
     * @param imageName name of the image
     * @param animated is it really animated?
     * @param frames how many frames does the animation have?
     * @param cycles how many times should it cycle?
     * @param pX position x
     * @param pY position y
     */
    public Img(String imageName, boolean animated, int frames, int cycles, int pX, int pY) {
        this.pX = pX;
        this.pY = pY;
        this.imageName = imageName;
        this.currentFrame = 0;
        this.cycleCounter = 0;
        this.updCounter = 0;
        this.cycles = cycles;
        this.imageData = new ImageData("../resource/anim/" + imageName + "/" + this.currentFrame + ".png");
        this.img = new Image(this.imageData, this.pX, this.pY);
        this.img.makeVisible();
        this.isAnimated = true;
        this.frames = frames;
    }
    
    /**
     * Method getFrame
     *
     * returns the current frame for animated images
     */
    public int getFrame() {
        return this.currentFrame;
    }
    
    /**
     * Method setFrame
     *
     * Sets the current frame for animated images
     */
    public void setFrame(int frame) {
        this.currentFrame = frame;
    }
    
    /**
     * Method getImgName
     *
     * Gets the name of the image used
     */
    public String getImgName() {
        return this.imageName;
    }
    
    /**
     * Method setPosition
     * sets the position of the image
     * @param pX position X
     * @param pY position Y
     */
    public void setPosition(int pX, int pY) {
        this.pX = pX;
        this.pY = pY;
    }
    
    /**
     * Method show
     * makes the image visible
     */
    public void show() {
        this.img.makeVisible();
    }
    
    /**
     * Method hide
     * makes the image invisible
     */
    public void hide() {
        this.img.makeInvisible();
    }
    
    /**
     * Method animate
     * Switches between images of the animation depending on how many frames it has
     */
    public void animate() {
        this.updCounter++;
        if (this.updCounter % 7 == 0) {
            this.currentFrame++;
            if (this.currentFrame > this.frames) {
                this.currentFrame = 0;
                this.cycleCounter++;
            }
            this.imageData = new ImageData("../resource/anim/" + imageName + "/" + this.currentFrame + ".png");
            this.img.changeImage(this.imageData);
            if (this.cycleCounter >= this.cycles) {
                Entities.endAnimation(this);
            }
            this.updCounter = 1;
        }
        
    }
    
    /**
     * Method tick
     * used as a timer for animation
     */
    public void tick() {
        if (this.isAnimated) {
            this.animate();
        }    
    }
    
    /**
     * Method update
     * changes the current position to the position in the attributes
     */
    public void update() {

        this.img.changePosition(this.pX, this.pY);
    }
}
