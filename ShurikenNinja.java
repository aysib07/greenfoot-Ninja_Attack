import greenfoot.*; // import every greefoot function, object and more

public class ShurikenNinja extends NinjaEnemys
{
    private int throwCooldown = 0; // colldown of throwing the shuriken
    
    public ShurikenNinja()
    {
        super(4); // set speed
        GreenfootImage image = new GreenfootImage("./images/shuriken_ninja.png");
        this.setImage(image);
    }
    
    public void moving()
    {
        this.move(-this.speed);
    }
    
    public void skills() 
    {
        this.throwShuriken();
    }
    
    private void throwShuriken() {
        throwCooldown++;
        
        if (throwCooldown > 200) {
            Player player = (Player) getWorld().getObjects(Player.class).get(0);
            
            int speed = 6;
            // when player is infornt of the ninja, change the direction of the shuriken
            if (player.getXCord() < this.getX()) {
                speed = -speed;
            }
            
            Shuriken shuriken = new Shuriken(speed);
            MapManager.currentMap.addObject(shuriken, this.getX(), this.getY()); // place on map
            
            throwCooldown = 0; // reset cooldown
        }
    }
    
    @Override
    public int getDamage() {
        return 1;
    }
}