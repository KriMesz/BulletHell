import java.awt.Rectangle;
/**
 * An enemy, the ship type, speed, projectile, size, hp, can be set
 */



public class Enemy {
    private int pX;
    private int pY;
    private int size;
    private int speed;
    private int updateCounter;
    private int hitPoints;
    private int hits;
    private boolean readyToMove;
    private int moveCDCounter;
    private String shipImage;
    private Img img;
    private Projectile projectile;
    private Rectangle hitBox;
    
    
    /**
     * Enemy Constructor
     *
     * @param pX position X
     * @param pY position Y
     * @param size hitBox size
     * @param speed speed of ship
     * @param shipImage which image this ship uses
     * @param hp hit points
     */
    public Enemy(int pX, int pY, int size, int speed, String shipImage, int hp) {
        this.pX = pX;
        this.pY = pY;
        this.hitPoints = hp;
        this.size = size;
        this.speed = speed;
        this.shipImage = shipImage;
        this.img = new Img(shipImage);
        this.img.setPosition(this.pX - (size / 2), this.pY - (size / 2));
        this.img.update();
        this.projectile = new Projectile("redEnergyBlast", 15 / 2, 50, false, 0);
        this.hitBox = new Rectangle();
        this.hitBox.setBounds(this.pX - (size / 2), this.pY - (size / 2), size, size);
        this.hits = 0;
        this.moveCDCounter = 0;
        this.img.hide();
    }
    
    
    /**
     * displays the ship
     *
     */
    public void show() {
        this.img.show();
    }
    
    
    /**
     * Handles being hit by a projectile
     *
     */
    public void hit() {
        this.hits++;
        if (this.hits >= this.hitPoints) {
            Entities.addAnimation(new Img("explosion1", true, 4, 1, this.pX, this.pY));
            
            Entities.removeEnemy(this);
            
            Entities.addScore(this.hitPoints * 100);
        }
        
    }
    
    /**
     * Moves the ship down
     *
     */
    private void moveDown() {
        if (this.moveCDCounter >= this.speed) {
            this.pY += 1;
            this.hitBox.setBounds(this.pX - (this.size / 2), this.pY - (this.size / 2), this.size, this.size);
            this.img.setPosition(this.pX - (this.size / 2), this.pY - (this.size / 2));
            this.img.update();
            this.moveCDCounter = 0;
        } else {
            this.moveCDCounter++;
        }
    }
    
    /**
     * Returns a rectangle which represents the hitbox of the ship
     */
    public Rectangle getHitBox() {
        return this.hitBox;
    }    
    
    /**
     * Update
     * moves the ship, fires, removes itself if out of bounds
     */
    public void update() {
        if (this.updateCounter % 2000 == 0 ) {
                 
            for (int i = 0; i < 3; i++) {
                Entities.addProjectile(new Projectile(this.projectile, this.pX, this.pY, -30 + (i * 30)));
            }
            
            this.hitBox.setBounds(this.pX - (this.size / 2), this.pY - (this.size / 2), this.size, this.size);
            this.updateCounter = 0;
        }
        this.moveDown();
        this.updateCounter++;
        if (this.pY > 800) {
            Entities.removeEnemy(this);
        }
        this.show();
    }
    
    /**
     * returns the image of the ship
     */
    public Img getImg() {
        return this.img;
    }
}
