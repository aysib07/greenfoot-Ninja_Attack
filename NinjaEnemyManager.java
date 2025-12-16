import greenfoot.*; // import every greefoot function, object and more
import java.util.*; // import java utils

/**
 * Manage the ninja enemys
 */
public class NinjaEnemyManager extends Manager 
{
    private static ArrayList<NinjaEnemys> ninjaEnemyArray = new ArrayList<>(); // manage nanja enemys
    
    public static NinjaEnemys getNinjaEnemy(int index) {
        return ninjaEnemyArray.get(index);
    }
    
    public static void insert() {
        Ninja ninja = new Ninja();
        ninjaEnemyArray.add(ninja);
        
        ShadowNinja shadowNinja = new ShadowNinja();
        ninjaEnemyArray.add(shadowNinja);
        
        ShurikenNinja shurikenNinja = new ShurikenNinja();
        ninjaEnemyArray.add(shurikenNinja);
    }
    
    public static void clear() {
        ninjaEnemyArray.clear();
    }
    
    public static void addNinjaEnemy(NinjaEnemys ninjaEnemy) {
        ninjaEnemyArray.add(ninjaEnemy);
    }
    
    public static int getArrayLength() {
        return ninjaEnemyArray.size();
    }
    
    /**
     * Randomly spawn ninjas
     */
    public static void control() {
        int num = 195;
        
        if (num < 15) {
            num = 195;
        }
        if (GameManager.getCurrentPlayTime() % 40000 == 0) {
            num -= 10;
            NinjaEnemyManager.insert();
        }
        
        if (Greenfoot.getRandomNumber(200) > num) {
            int index = Greenfoot.getRandomNumber(NinjaEnemyManager.getArrayLength());
            NinjaEnemys ninjaEnemy = NinjaEnemyManager.getNinjaEnemy(index);
            
            MapManager.currentMap.addObject(ninjaEnemy, MapManager.getWidth(), MapManager.getHeight() - ninjaEnemy.getImage().getHeight()/2 - MapManager.getGroundHeight());
        }
    }
}