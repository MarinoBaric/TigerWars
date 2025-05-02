/*
@ASSESSME.USERID: eg9789
@ASSESSME.AUTHOR: Eldin Grebović
@ASSESSME.DESCRIPTION: 
@ASSESSME.ANALYZE: YES
 */

import java.util.ArrayList;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Game2D extends Application{
   private Stage stage;
   private Scene scene;
   private StackPane root;
   private final Rectangle2D screenSize = Screen.getPrimary().getVisualBounds();

   private Player player;
   private GameWorld gameWorld;
   private List<NPC> npcList = new ArrayList<>();

   private AnimationTimer gameLoop;
   private boolean gameOver = false;


   
   @Override
   public void start(Stage primaryStage) throws Exception {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'start'");
   }
}
