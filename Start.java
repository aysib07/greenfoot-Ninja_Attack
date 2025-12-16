import greenfoot.*; // import every greefoot function, object and more

public class Start extends MapConstructor
{
    public Start()
    {
        this.build();
    }
    
    public void build() {
        Button startButton = new Button("start");
        MapManager.currentMap.addObject(startButton, 500, 250);
        
        Image image = new Image("./images/ninja_attack.png");
        MapManager.currentMap.addObject(image, MapManager.getWidth() / 2, 80);
    }
}