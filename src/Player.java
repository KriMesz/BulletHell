import java.awt.Rectangle;

/**
 * Movement of the player, shooting, displaying the player ship,
 */

public class Player {
    private int pX;
    private int pY;
    private int speed;
    private int size;
    private int cooldownCounter;
    private int updateCounter;
    private int moveCDCounter;
    private int hitPoints;
    private int hits;
    private Img img;
    private Projectile projectile;
    private Rectangle hitBox;
    private boolean isShooting;
    private boolean readyToShoot;
    private boolean isMoving;
    private boolean readyToMove;
    private boolean movingLeft;
    private boolean movingRight;
    private boolean movingUp;
    private boolean movingDown;
    private boolean isAlive;

    /**
     * Player Constructor
     *
     */
    public Player() {
        this.pX = 300;
        this.pY = 100;
        this.hitPoints = 3;
        this.hits = 0;
        this.speed = 10;
        this.size = 40;
        this.img = new Img("player");
        this.projectile = new Projectile("blueEnergyBlast", 15 / 2, 50, true, 180);
        this.hitBox = new Rectangle();
        this.hitBox.setBounds(this.pX - (this.size / 2), this.pY - (this.size / 2), this.size, this.size);
        this.updateCounter = 0;
        this.readyToMove = false;
        this.isAlive = true;

    }
    
    /**
     * Method setPxPy
     * Sets position
     * @param pX position X
     * @param pY position Y
     */
    public void setPxPy(int pX, int pY) {
        this.pX = pX;
        this.pY = pY;
        this.hitBox.setBounds(this.pX - (this.size / 2), this.pY - (this.size / 2), this.size, this.size);
        this.img.setPosition(this.pX - (this.size / 2), this.pY - (this.size / 2));
        this.img.update();
    }
    
    /**
     * Method getHitBox
     * returns a rectangle which represents the hitbox
     *
     * @return Rectangle representing the hitbox
     */
    public Rectangle getHitBox() {
        return this.hitBox;
    }
    
    /**
     * Method goUp
     * tells the object that it is moving up
     */
    public void goUp() {
        this.movingUp = true;
    }
    /**
     * Method stopUp
     * tells the object that it is not moving up
     */
    public void stopUp() {
        this.movingUp = false;
    }
    /**
     * Method isPlayerAlive
     * returns whether the player is alive
     */
    public boolean isPlayerAlive() {
        return this.isAlive;
    }
    
    /**
     * Method goDown
     * tells the object that it is moving down
     */
    public void goDown() {
        this.movingDown = true;
    }
    
    /**
     * Method stopDown
     * tells the object that it is not moving down
     */
    public void stopDown() {
        this.movingDown = false;
    }
    
    /**
     * Method goLeft 
     * tells the object that it is moving left
     */
    public void goLeft() {
        this.movingLeft = true;
    }
    
    /**
     * Method stopLeft
     * tells the object that it is not moving left
     */
    public void stopLeft() {
        this.movingLeft = false;
    }
    
    /**
     * Method goRight
     * tells the object that it is moving right
     */
    public void goRight() {
        this.movingRight = true;
    }
    
    /**
     * Method stopRight
     * tells the object that it is not moving right
     */
    public void stopRight() {
        this.movingRight = false;
    }
    
    /**
     * Method hit
     * tells the object that it got hit by a projectile, decreases the hitpoints
     * if hit points reach 0, it destroys the player and ends the game
     */
    public void hit() {
        this.hits++;
        if (this.hits >= this.hitPoints) {
            Entities.addAnimation(new Img("explosion1", true, 4, 1, this.pX, this.pY));
            this.isAlive = false;
            this.img.hide();
        }
    }
    

    
    private void move() {
        
        
        if (this.movingUp && this.pY > 0) {
            this.pY -= 1;
        }
        if (this.movingDown && this.pY < 800) {
            this.pY += 1;
        }
        if (this.movingLeft && this.pX > 0) {
            this.pX -= 1;
        }
        if (this.movingRight && this.pX < 600) {
            this.pX += 1;
        }
        this.readyToMove = false;
        this.img.setPosition(this.pX - (this.size / 2), this.pY - (this.size / 2));
    }
    
    /**
     * Method startShooting
     * tells the object to start shooting
     */
    public void startShooting() {
        this.isShooting = true;
    }
    
    /**
     * Method stopShooting
     * tells the object to stop shooting
     */
    public void stopShooting() {
        this.isShooting = false;
    }
    
    /**
     * Method shootProjectile
     * creates a new projectile and returns it,
     * starts a counter to stop the player from spamming the projectiles too quickly
     * @return The return value
     */
    public Projectile shootProjectile() {
        this.readyToShoot = false;
        this.cooldownCounter = 0;
        return (new Projectile(this.projectile, this.pX, this.pY - (this.size / 2), 180));
    }
    
    /**
     * Method cooldown
     * Slows down shooting
     */
    public void cooldown() {
        if (!this.readyToShoot) {
            if (this.cooldownCounter >= 2) {
                this.readyToShoot = true;
                this.cooldownCounter = 0;
            } else {
                this.cooldownCounter++;
            }
        }
    }
     
    /**
     * Method update
     * Updates hitbox, position, moves and shoots, if it is possible
     */
    public void update() {
        this.hitBox.setBounds(this.pX - (this.size / 2), this.pY - (this.size / 2), this.size, this.size);
        this.img.update();
        if (this.isShooting && this.readyToShoot && this.isAlive) {
            Entities.addProjectile(this.shootProjectile());
        }
        if (this.movingUp || this.movingDown || this.movingRight || this.movingLeft ) {
            this.isMoving = true;
        } else {
            this.isMoving = false;
        }
        if (this.isMoving && this.readyToMove) {
            this.move();
        }
        if (!this.readyToMove) {
            if (this.moveCDCounter >= 2) {
                this.readyToMove = true;
                this.moveCDCounter = 0;
            } else {
                this.moveCDCounter++;
            }
        } 
    }
}
