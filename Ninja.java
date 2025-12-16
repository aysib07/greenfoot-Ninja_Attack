import greenfoot.*; // import every greefoot function, object and more

public class Ninja extends NinjaEnemys
{
    public Ninja()
    {
        super(5); // set speed
        GreenfootImage image = new GreenfootImage("./images/ninja.png");
        this.setImage(image);
    }
    
    public void moving()
    {
        this.move(-this.speed);
    }
    
    public void skills() {}
    
    @Override
    public int getDamage() {
        return 1;
    }
}