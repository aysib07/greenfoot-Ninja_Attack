import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Fujiyama extends MapConstructor
{
    public Fujiyama()
    {    
        this.build();
    }
    
    public void build() {
        Player player = new Player();
        MapManager.currentMap.addObject(player, player.getXCord(), player.getYCord());
    }
}