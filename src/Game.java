


import fri.shapesge.Manager;
/** 
 * Manages the entities and creates an instance of the player and an enemy
 */
public class Game {
    private Player player;
    private Manager manager;
    private Text scoreTxt;
    private Text endTxt;
    /**
     * Game Constructor
     * Creates a new player instance, instance of a Text object to count score,
     * creates a new text instance to appear when the game is over,
     * creates the first enemy, sets the initial location of the player
     */
    public Game() {
        this.player = new Player();
        this.manager = new Manager();
        this.scoreTxt = new Text(" ", 10, 20);
        this.endTxt = new Text("Game over", 250, 380);
        Entities.setPlayer(this.player);
        Entities.setScoreTxt(this.scoreTxt);
        Entities.setEndTxt(this.endTxt);
        this.manager.manageObject(this.player);
        this.manager.manageObject(this);
        this.player.setPxPy(300, 500);
        Entities.addEnemy(new Enemy(300, 50, 35, 35, "enemy1", 3));
    }
    
    /**
     * Tells the player object that space has been pressed
     *
     */
    public void spacePressed() {
        this.player.startShooting();
    }
    
    /**
     * Tells the player object that space has been released
     *
     */
    public void spaceReleased() {
        this.player.stopShooting();
    }
    
    /**
     * Sends a tick every second to the Entity object
     *
     */
    public void second() {
        Entities.secondsTick();
    }
    
    /**
     * Tells the Entity object to update
     *
     */
    public void update() {
        Entities.update();
    }
    
    /**
     * Sends a tick to the Entity object
     *
     */
    public void tick() {
        Entities.animate();
        Entities.spawnEnemies();
    }
    
    
    /**
     * Tells the player object that up has been pressed
     *
     */
    public void upPressed() {
        this.player.goUp();
    }
    /**
     * Tells the player object that up has been released
     *
     */
    public void upReleased() {
        this.player.stopUp();
    }
    /**
     * Tells the player object that down has been pressed
     *
     */
    public void downPressed() {
        this.player.goDown();
    }
    /**
     * Tells the player object that down has been released
     *
     */
    public void downReleased() {
        this.player.stopDown();
    }
    /**
     * Tells the player object that left has been pressed
     *
     */
    public void leftPressed() {
        this.player.goLeft();
    }
    /**
     * Tells the player object that left has been released
     *
     */
    public void leftReleased() {
        this.player.stopLeft();
    }
    /**
     * Tells the player object that right has been pressed
     *
     */
    public void rightPressed() {
        this.player.goRight();
    }
    /**
     * Tells the player object that right has been released
     *
     */
    public void rightReleased() {
        this.player.stopRight();
    }
    /**
     * Adds a projectile to the entity object from the player
     *
     */
    public void shoot() {
        Entities.addProjectile(this.player.shootProjectile());
    }
    

    
}
