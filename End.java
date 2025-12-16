import greenfoot.*; // import every greefoot function, object and more
import java.util.*; // import java utils

public class End extends MapConstructor
{
    
    public End()
    {
        this.build();
    }
    
    public void build() {
        Image image = new Image("./images/game_over.png");
        MapManager.currentMap.addObject(image, MapManager.getWidth() / 2, 80);
        
        Button startButton = new Button("start");
        MapManager.currentMap.addObject(startButton, 500, 330);
        
        int yCord = 200;
        ArrayList<String> lastPlayedTimes = GameManager.getLastPlayedTimes();
        for (int i = 0; i < lastPlayedTimes.size(); i++) {
            String text = "";
            if (i == 0) {
                text = "Deine Zeit: ";
            } else if (i == 1) {
                text = "Vorher: ";
            } else {
                text = "Davor: ";
            }
            
            String time = lastPlayedTimes.get(0);
            MapManager.showText(text + time, MapManager.getWidth() / 2, yCord);
            yCord += 25;
        }
    }
}