import greenfoot.*; // import every greefoot function, object and more

public abstract class NinjaEnemys extends Actor implements Enemy
{
    protected int speed; // speed of the ninjas
    
    public NinjaEnemys(int speed)
    {
        this.speed = speed;
    }
    
    // ensures that all subclasses have this methods
    public abstract void moving();
    public abstract void skills();
    
    public void act() {
        this.moving();
        this.removeAtEdge();
        this.skills();
    }
    
    /**
     * Remove the ninjas if their at the edge of the world
     */
    private void removeAtEdge()
    {
        if (this.isAtEdge())
        {
            MapManager.currentMap.removeObject(this);   
        }
    }
}