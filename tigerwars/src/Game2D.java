/*
@ASSESSME.USERID: mb8561
@ASSESSME.AUTHOR: Marino Barić
@ASSESSME.DESCRIPTION: 
@ASSESSME.ANALYZE: YES
 */

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Game2D extends Application{
   private static final int GAME_START_DELAY = 1000;

   private Stage stage;
   private Scene scene;
   private StackPane root;
   private final Rectangle2D screenSize = Screen.getPrimary().getVisualBounds();

   private Player player;
   private GameWorld gameWorld;
   private List<NPC> npcList = new ArrayList<>();

   private AnimationTimer gameLoop;
   private boolean gameOver = false;

   public static void main(String[] args) {
      launch(args);
   }

   @Override
   public void start(Stage stage) {
      this.stage = stage;
      setupStage();
      initializeGame();
      startGameLoop();
   }
   
   private void setupStage(){
      stage.setTitle("Game2D");
      stage.setOnCloseRequest(event -> System.exit(0));

      root = new StackPane();
      scene = new Scene(root, screenSize.getWidth(), screenSize.getHeight());
      stage.setScene(scene);
   }

   private void initializeGame(){
      gameWorld = new GameWorld(screenSize);

      player = new Player(screenSize);
      player.setTranslateX(screenSize.getWidth()/2 - player.getObjectWidth()/2);
      player.setTranslateY(screenSize.getWidth()/2 - player.getObjectWidth()/2);

      createNPCs();

      root.getChildren().add(gameWorld);
      root.getChildren().add(player);
      for(NPC npc : npcList){
         gameWorld.getChildren().add(npc);
      }

      setupKeyHandlers();
      

      stage.show();
      


   }

   private void createNPCs(){
      Random random = new Random();
      for(int i = 0; i<5; i++){
         NPC npc = new NPC(screenSize);
         npcList.add(npc);

         double worldWidth = 3000;
         double worldHeight = 3046;
         npc.setWorldPosition(random.nextInt((int)worldWidth), random.nextInt((int)worldHeight));
      }
      startNPCThread();
   }

   private void createNewNPC(){
      NPC npc = new NPC(screenSize);
      Random random = new Random();

      double worldWidth = 3000;
      double worldHeight = 3046;

      npc.setWorldPosition(random.nextInt((int)worldWidth), random.nextInt((int)worldHeight));

      npcList.add(npc);
      root.getChildren().add(npc);
   }

   private void startNPCThread(){
      Thread npcThread = new Thread(new NPCController(npcList, screenSize, gameWorld));
      npcThread.setDaemon(true);
      npcThread.start();
   }

 
   private void setupKeyHandlers(){
      scene.setOnKeyPressed(event -> {
         if(gameOver) return;

         double speed = 5.0;
         if(event.getCode() == KeyCode.W || event.getCode() == KeyCode.UP){
            player.setSpeedY(-speed);
         } else if(event.getCode() == KeyCode.S || event.getCode() == KeyCode.DOWN){
            player.setSpeedY(speed);
         } else if(event.getCode() == KeyCode.A || event.getCode() == KeyCode.LEFT){
            player.setSpeedX(-speed);
         } else if(event.getCode() == KeyCode.D || event.getCode() == KeyCode.RIGHT){
            player.setSpeedX(speed);
         }
      });

      scene.setOnKeyReleased(event -> {
         if(event.getCode() == KeyCode.W || event.getCode() == KeyCode.UP || event.getCode() == KeyCode.S || event.getCode() == KeyCode.DOWN) {
            player.setSpeedY(0);
         } else if(event.getCode() == KeyCode.A || event.getCode() == KeyCode.LEFT || event.getCode() == KeyCode.D || event.getCode() == KeyCode.RIGHT){
            player.setSpeedX(0);
         }
      });
   }

   private void startGameLoop(){
      gameLoop = new AnimationTimer() {
         @Override
         public void handle(long now){
            update();
         }
      };
      gameLoop.start();
   }

   private void update(){
      if(gameOver) return ;
         gameWorld.update(player);
         gameWorld.updateNPCPositions(npcList);
         checkCollisions();
         gameWorld.checkNPCCollisions(npcList);
         if (npcList.isEmpty()) {
            youWin();
         }
      
   }
   
   private void checkCollisions(){
      List<Collectable> collected = gameWorld.checkCollisions(player);
      checkPlayerNPCCollisions();
   }

   private void checkPlayerNPCCollisions(){
      if(gameOver) return;

      Iterator<NPC> iterator = npcList.iterator();
      while(iterator.hasNext()){
         NPC npc = iterator.next();

         double playerWorldX = player.getTranslateX() + gameWorld.getViewportX();
         double playerWorldY = player.getTranslateY() + gameWorld.getViewportY();

         double distance = Math.sqrt(
            Math.pow(playerWorldX - npc.getWorldX(), 2) + Math.pow(playerWorldY - npc.getWorldY(), 2)
         );

         double collisionDistance = (player.getObjectWidth() + npc.getObjectWidth()) / 2.5;

         if(distance < collisionDistance){
            if(npc.isBiggerThan(player)){
               gameOver();
            } else if(player.isBiggerThan(npc)){
               int growthMultiplier = npc.getObjectWidth() / 80;
               if (growthMultiplier < 1) growthMultiplier = 1;
               player.grow(growthMultiplier);
         
               iterator.remove();
               gameWorld.getChildren().remove(npc);
         
               System.out.println("Player ate NPC and grew!");
            }
         }
      }
   }

   private void gameOver(){
      gameOver = true;
      gameLoop.stop();

      Platform.runLater(() -> {
         Alert alert = new Alert(Alert.AlertType.INFORMATION);
         alert.setTitle("Game Over!");
         alert.setHeaderText("You have been eatern!");
         alert.setContentText("A bigger Bombardilo Krokodilo has eaten you!");

         alert.showAndWait().ifPresent(response -> {
            if(response == ButtonType.OK){
               System.exit(0);
            }
         });
      });
   }

   private void youWin() {
      gameOver = true;
      gameLoop.stop();
      Platform.runLater(() -> {
         Alert alert = new Alert(Alert.AlertType.INFORMATION);
         alert.setTitle("YOU WIN!");
         alert.setHeaderText("Congratulations!");
         alert.setContentText("You have eaten all the Tigers you are the King of the Jungle !");
         alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
               System.exit(0);
            }
         });
      });
   }




   

  

}
