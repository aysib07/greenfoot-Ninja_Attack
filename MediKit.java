import greenfoot.*; // import every greefoot function, object and more

public class MediKit extends Actor
{
    private int cooldown = 0;
    
    public MediKit()
    {
        GreenfootImage image = new GreenfootImage("./images/medikit.png");
        this.setImage(image);
    }
    
    public void act() {
        cooldown++;
        
        // after a certain time, it will disappear
        if (cooldown > 500) {
            MapManager.currentMap.removeObject(this);
        }
    }
    
    public int getHealLevel() {
        return 100;
    }
}