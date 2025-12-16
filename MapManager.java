import greenfoot.*; // import every greefoot function, object and more

/**
 * Wrapper for map building and stuff of greenfoot
 */
public class MapManager extends Manager 
{
    public static World currentMap;
    private static int width = 1000;
    private static int height = 400;
    private static int groundHeight = 35;
    
    public static void insertMap() {
        Greenfoot.setWorld(new Map());
    }
    
    public static void setMap(World map) {
        currentMap = map;
        
        // show end screen
        if (GameManager.isGameOver()) {
            new End();
            return;
        }
        
        // show start screen
        if (!GameManager.isGameStarted() ) {
            new Start();
            return;
        }
        
        new Fujiyama();
    }
    
    public static int getWidth() {
        return width;
    }
    
    public static int getHeight() {
        return height;
    }
    
    public static int getGroundHeight() {
        return groundHeight;
    }
    
    public static void showText(String text, int xCord, int yCord) {
        currentMap.showText(text, xCord, yCord);
    }
}