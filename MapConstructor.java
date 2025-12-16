import greenfoot.*; // import every greefoot function, object and more

public abstract class MapConstructor
{
    public MapConstructor() {
        MapManager.currentMap.setBackground(new GreenfootImage("./images/background.png")); // set world background
    }
    
    // ensures that all maps has this methode
    public abstract void build();
}