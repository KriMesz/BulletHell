import java.awt.Rectangle;

/**
 * Can be used to create a template of a projectile
 * then creating an actual projectile
 */

public class Projectile {
    private int pX;
    private int pY;
    private int size;
    private int speed;
    private int heading;
    private double headingRadians;
    private String projectileImg;
    private Img img;
    private Rectangle hitBox;
    private boolean isFriendly;
    private boolean isReal;
    private int updateCounter = 0;
    
    /**
     * Projectile Constructor
     * This one is used to store a projectile as a template
     * @param projectileImg image of the projectile
     * @param size size of projectile
     * @param speed speed of the projectile
     * @param isFriendly is the projectile supposed to hit enemies?
     * @param heading heading of the projectile
     */
    public Projectile(String projectileImg, int size, int speed, boolean isFriendly, int heading) {
        this.heading = heading;
        this.headingRadians = Math.toRadians(this.heading);
        this.projectileImg = projectileImg;
        this.size = size;
        this.speed = speed;
        this.hitBox = new Rectangle();
        this.hitBox.setBounds(this.pX - (size / 2), this.pY - (size / 2), size, size);
        this.isFriendly = isFriendly;
        this.isReal = false;
        this.img = new Img(projectileImg);
        this.img.hide();
    }
    
    /**
     * Projectile Constructor
     * This one is used to fire a projectile from a template
     * @param projectile template for the new projectile
     * @param pX position X
     * @param pY position Y
     * @param heading heading of the projectile
     */
    public Projectile(Projectile projectile, int pX, int pY, int heading) {
        this.pX = pX;
        this.pY = pY;
        this.heading = heading;
        this.projectileImg = projectile.getProjectileImg();
        this.size = projectile.getSize();
        this.speed = projectile.getSpeed();
        this.hitBox = new Rectangle();
        this.headingRadians = Math.toRadians(this.heading);
        this.hitBox.setBounds(this.pX - (this.size / 2), this.pY - (this.size / 2), this.size, this.size);
        this.isFriendly = projectile.isFriendly();
        this.isReal = true;
        this.img = new Img(projectile.getImg().getImgName());
        this.img.setPosition(this.pX - (this.size / 2), this.pY - (this.size / 2));
        if (this.speed == 100) {
            this.speed = 99;
        }
        this.img.show();
    }
    
    /**
     * sets the next position of the projectile
     *
     */
    private void setNextPos() {
        this.pX += (int)(Math.sin(this.headingRadians) * 5);
        this.pY += (int)(Math.cos(this.headingRadians) * 5);
    }
    
    /**
     * If the projectile is not a template, moves itself and its hitbox
     *
     */
    public void update() {
        if (this.isReal) {
            if (this.updateCounter % (100 - speed) == 0 ) {
                 
                this.setNextPos();
                
                this.hitBox.setBounds(this.pX - (this.size / 2), this.pY - (this.size / 2), this.size, this.size);
                this.updateCounter = 0;
            }
            this.img.setPosition(this.pX - (this.size / 2), this.pY - (this.size / 2));
            this.img.update();
            this.updateCounter++;
        }
        
    }
    
    /**
     * Returns a rectangle which represents the hitbox of the projectile
     */
    public Rectangle getHitbox() {
        return this.hitBox;
    }
    
    /**
     * Returns the position X of the projectile
     */
    public int getPX() {
        return this.pX;
    }
    
    /**
     * Returns the position Y of the projectile
     */
    public int getPY() {
        return this.pY;
    }
    
    /**
     * returns the image of the projectile
     */
    public Img getImg() {
        return this.img;
    }
    
    /**
     * Returns the name of the image of the projectile
     */
    public String getProjectileImg() {
        return this.projectileImg;
    }
    
    /**
     * Returns the size of the projectile
     */
    public int getSize() {
        return this.size;
    }
    
    /**
     * Returns the speed of the projectile
     */
    public int getSpeed() {
        return this.speed;
    }
    
    /**
     * Returns the heading of the projectile
     */
    public int getHeading() {
        return this.heading;
    }
    
    /**
     * Sets the heading of the projectile
     */
    public void setHeading(int heading) {
        this.heading = heading;
    }
    
    /**
     * Returns if the projectile is friendly
     */
    public boolean isFriendly() {
        return this.isFriendly;
    }
}
