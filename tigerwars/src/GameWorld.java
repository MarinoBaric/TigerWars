/*
@ASSESSME.USERID: eg9789
@ASSESSME.AUTHOR: Eldin Grebović
@ASSESSME.DESCRIPTION: 
@ASSESSME.ANALYZE: YES
 */

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;


public class GameWorld extends Pane {
    private static final String BACKGROUND_IMAGE = "jungle_sprite.png";
    private static final int WORLD_WIDTH  = 3000;
    private static final int WORLD_HEIGHT = 3046;

    private int viewportX = 0;
    private int viewportY = 0;

    private double playerWorldX;
    private double playerWorldY;

    private ImageView background;
    private Rectangle2D screenBounds;
    private List<Collectable> collectables = new ArrayList<>();
    private Random random = new Random();

    public GameWorld(Rectangle2D screenBounds) {
        this.screenBounds = screenBounds;

        background = new ImageView(new Image(getClass().getResourceAsStream(BACKGROUND_IMAGE)));
        background.setFitWidth(WORLD_WIDTH);
        background.setFitHeight(WORLD_HEIGHT);

        getChildren().add(background);

        for (int i=0; i <20 ;i++){
            addCollectable();
        }

        playerWorldX = WORLD_WIDTH / 2;
        playerWorldY = WORLD_HEIGHT / 2;

    }

    public void update(Player player){
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();

        playerWorldX += player.getSpeedX();
        playerWorldY += player.getSpeedY();
        
        double playerHalfWidth = player.getObjectWidth() / 2;
        double playerHalfHeight = player.getObjectHeight() / 2;

        playerWorldX = Math.max(playerHalfWidth, Math.min(playerWorldX, WORLD_WIDTH - playerHalfWidth));
        playerWorldY = Math.max(playerHalfHeight, Math.min(playerWorldY, WORLD_HEIGHT - playerHalfHeight));

        int idealViewportX = (int)(playerWorldX - screenWidth / 2);
        int idealViewportY = (int)(playerWorldY - screenHeight / 2);

        viewportX = Math.max(0, Math.min(idealViewportX, WORLD_WIDTH - (int)screenWidth));
        viewportY = Math.max(0, Math.min(idealViewportY, WORLD_HEIGHT - (int)screenHeight));

        double playerScreenX = playerWorldX - viewportX;
        double playerScreenY = playerWorldY - viewportY;

        player.setTranslateX(playerScreenX - playerHalfWidth);
        player.setTranslateY(playerScreenY - playerHalfHeight);

        background.setTranslateX(-viewportX);
        background.setTranslateY(-viewportY);

        updateCollectablePosition();

    }

    public void updateCollectablePosition() {
        for (Collectable collectable : collectables){
            collectable.setTranslateX(collectable.getStartX() - viewportX);
            collectable.setTranslateY(collectable.getStartY() - viewportY);

        }
    }

    public void addCollectable(){
        Collectable collectable = new Collectable( random.nextInt(WORLD_WIDTH), random.nextInt(WORLD_HEIGHT));
        collectables.add(collectable);
        getChildren().add(collectable);
    }

    public List<Collectable> checkCollisions(Player player){
        List<Collectable> collected = new ArrayList<>();
        Iterator<Collectable> iterator = collectables.iterator();

        double px = playerWorldX;
        double py = playerWorldY;
        double pr = player.getObjectWidth() / 2.0;

        while (iterator.hasNext()) {
            Collectable collectable = iterator.next();
            
            double cx = collectable.getStartX() + collectable.getObjectWidth() / 2.0;
            double cy = collectable.getStartY() + collectable.getObjectHeight() / 2.0;

            double dist = Math.hypot(px - cx, py - cy);
            double cr = collectable.getObjectWidth() / 2.0;


            if(dist < pr + cr){
                int multiplier = collectable.getGrowthMultiplier();
                player.grow(multiplier);

                getChildren().remove(collectable);
                iterator.remove();
                collected.add(collectable);

                addCollectable();
            }
        }
        return collected;
    }

    public int getViewportX() {
        return viewportX;
    }

    public int getViewportY() {
        return viewportY;
    }
    

    public void updateNPCPositions(List<NPC> npcList){
        for(NPC npc : npcList){
            npc.updateScreenPosition(viewportX, viewportY);
        }
    }

    public void checkNPCCollisions(List<NPC> npcList){
        for(int i=0; i < npcList.size(); i++){
           for(int j= i+1; j < npcList.size(); j++){
              NPC npc1 = npcList.get(i);
              NPC npc2 = npcList.get(j);
              if(npc1.collidesWith(npc2)){
                 npc1.setDirectionRandom();
                 npc2.setDirectionRandom();
              }
           }
        }
     }

}
