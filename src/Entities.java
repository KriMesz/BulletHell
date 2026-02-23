import java.util.ArrayList;
/**
 * Manages and cleans up entities, also handles collisions
 */

public class Entities {
    private static ArrayList<Projectile> projectiles = new ArrayList<Projectile>();
    private static ArrayList<Projectile> clearProjectiles = new ArrayList<Projectile>();
    private static ArrayList<Enemy> enemies = new ArrayList<Enemy>();
    private static ArrayList<Enemy> clearEnemies = new ArrayList<Enemy>();
    private static ArrayList<Img> animations = new ArrayList<Img>();
    private static ArrayList<Img> clearAnimations = new ArrayList<Img>();
    private static int score = 0;
    private static Player player;
    private static Text scoreTxt;
    private static Text endTxt;
    private static int secondsPassed;
    private static int spawnCooldown;
    
    /**
     * Sets which player should be managed
     */
    public static void setPlayer(Player player) {
        Entities.player = player;
    }
    
    /**
     * Sets which text is the game over text
     */
    public static void setEndTxt(Text endTxt) {
        Entities.endTxt = endTxt;
        endTxt.hide();
    }
    
    /**
     * Sets which text displays score
     */
    public static void setScoreTxt(Text scoreTxt) {
        Entities.scoreTxt = scoreTxt;
        scoreTxt.setText("Score: " + score);
        scoreTxt.show();
    }
    
    /**
     * Adds a projectile to be managed and checked for collisions
     */
    public static void addProjectile(Projectile projectile) {
        projectiles.add(projectile);
    }
    
    /**
     * Adds an enemy to be managed
     */
    public static void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }
    
    /**
     * Adds an enemy to the cleanup queue
     */
    public static void removeEnemy(Enemy enemy) {
        clearEnemies.add(enemy);
    }
    
    /**
     * Adds an animation to be managed
     */
    public static void addAnimation(Img img) {
        animations.add(img);
    }
    
    /**
     * Adds an animation to the cleanup queue
     */
    public static void endAnimation(Img img) {
        clearAnimations.add(img);
    }
    
    /**
     * Removes objects
     *
     */
    private static void cleanup() {
        if (!clearProjectiles.isEmpty()) {
            for (Projectile projectile: clearProjectiles) {
                projectile.getImg().hide();
                projectiles.remove(projectile);
            }
        }
        if (!clearEnemies.isEmpty()) {
            for (Enemy enemy: clearEnemies) {
                enemy.getImg().hide();
                enemies.remove(enemy);
            }
        }
        if (!clearAnimations.isEmpty()) {
            for (Img img: clearAnimations) {
                img.hide();
                animations.remove(img);
            }
        }
        
    }
    
    /**
     * Adds score to the counter
     */
    public static void addScore(int add) {
        score = score + add;
        scoreTxt.setText("Score: " + score);
    }
    
    /**
     * Returns the score
     */
    public static int getScore() {
        return score;
    }
    
    /**
     * Ticks all animations
     *
     */
    public static void animate() {
        for (Img img: animations) {
            img.animate();
        }
    }
    
    /**
     * Counts seconds
     *
     */
    public static void secondsTick() {
        secondsPassed++;
    }
    
    /**
     * Randomly spawns enemies, varies their health and speed
     * Makes them more difficult depending on the time passed
     */
    public static void spawnEnemies() {
        if (spawnCooldown >= 500) {
            Entities.addEnemy(new Enemy( (int)(Math.random() * 500), 50, 35, (int)(Math.random() * 20 + 10), "enemy1", (int)(Math.random() * 2 + 1 + (secondsPassed / 10))));
            spawnCooldown = 0 + ( secondsPassed * 5 );
            if (spawnCooldown > 490) {
                spawnCooldown = 490;
            }
        } else {
            spawnCooldown++;
        }
    }
    
    /**
     * Updates all entities managed by this class, checks for collisions and cleans up
     *
     */
    public static void update() {
        
        int i = 0;
        if (!enemies.isEmpty()) {
            for (Enemy enemy: enemies) {
                enemy.update(); 
            }
        }
        
        if (!projectiles.isEmpty()) {
            for (Projectile projectile: projectiles) {
                if (!(projectile == null)) {
                    projectile.update();
                    projectile.getImg().show();
                    if (projectile.getPX() > 600 || projectile.getPX() < 0) {
                        clearProjectiles.add(projectile);
                    }
                    if (projectile.getPY() > 800 || projectile.getPY() < 0) {
                        clearProjectiles.add(projectile);
                    }
                    
                    if (projectile.isFriendly()) {
                        if (!enemies.isEmpty()) {
                            for (Enemy enemy: enemies) {
                                if (projectile.getHitbox().intersects(enemy.getHitBox())) {
                                    clearProjectiles.add(projectile);
                                    enemy.hit();
                                }
                            }
                        }
                    } else {
                        if (projectile.getHitbox().intersects(player.getHitBox())) {
                            clearProjectiles.add(projectile);
                            player.hit();
                        }
                    }
                    
                }

                i++;
            }
        }
        
        if (!player.isPlayerAlive()) {
            for (Enemy enemy: enemies) {
                clearEnemies.add(enemy);
            }
            for (Projectile projectile: projectiles) {
                clearProjectiles.add(projectile);
            }
            scoreTxt.setPos(250, 400);
            endTxt.show();
        }
        
        cleanup();
        
        i = 0;
    }
}
