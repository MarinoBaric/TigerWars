import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;

public class NPCController implements Runnable {

    private List<NPC> npcList;
    private Rectangle2D screenBounds;
    private Random random = new Random();
    private GameWorld gameWorld;

    private static final int WORLD_WIDTH = 3000;
    private static final int WORLD_HEIGHT = 3046;

    private Map<NPC, Integer> speedX = new HashMap<>();
    private Map<NPC, Integer> speedY = new HashMap<>();
    private Map<NPC, Integer> lastDirectionChange = new HashMap<>();

    public NPCController(List<NPC> npcList, Rectangle2D screenBounds, GameWorld gameWorld){
        this.npcList = npcList;
        this.screenBounds = screenBounds;
        this.gameWorld = gameWorld;

        Random rand = new Random();
        for (NPC npc : npcList){
            npc.setWorldPosition(
                rand.nextInt(WORLD_WIDTH),
                rand.nextInt(WORLD_HEIGHT)
            );

           int direction = rand.nextInt(4);
           switch (direction) {
                case 0:
                    speedX.put(npc, 0);
                    speedY.put(npc,-8);
                    break;
                case 1:
                    speedX.put(npc, 0);
                    speedY.put(npc,8);
                    break;
                case 2:
                    speedX.put(npc, -8);
                    speedY.put(npc,0);
                    break;
                case 3:
                    speedX.put(npc, 8);
                    speedY.put(npc,0);
                    break;
           }
        }
    }


	@Override
	public void run() {
		while (true) {
            try{
                moveNPCs();
                Thread.sleep(30);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e){
                e.printStackTrace();
            }
        }
	}

    private void moveNPCs(){
        final int viewportX = gameWorld.getViewportX();
        final int viewportY = gameWorld.getViewportY();

        for(NPC npc : npcList){

            int vx = speedX.getOrDefault(npc, 0);
            int vy = speedY.getOrDefault(npc, 0);

            double newX = npc.getWorldX() + vx;
            double newY = npc.getWorldY() + vy;

            newX = Math.max(0, Math.min(newX, WORLD_WIDTH - npc.getObjectWidth()));
            newY = Math.max(0, Math.min(newY, WORLD_HEIGHT - npc.getObjectHeight()));

            npc.setWorldPosition(newX, newY);

            Platform.runLater(() -> {
                npc.updateScreenPosition(viewportX, viewportY);
            });

            if (random.nextInt(100) < 5) {
            checkDirectionChange(npc);
            }
        }
    }

    private void checkDirectionChange(NPC npc){
        int direction = random.nextInt(4);


        switch (direction) {
            case 0:
                speedX.put(npc, 0);
                speedY.put(npc, -8);
                break;
        
            case 1:
                speedX.put(npc, 0);
                speedY.put(npc, 8);
                break;
            case 3:
                speedX.put(npc, -8);
                speedY.put(npc, 0);
                break;
            case 4:
                speedX.put(npc, 8);
                speedY.put(npc, 0);
                break;
        }
    }
    
}
