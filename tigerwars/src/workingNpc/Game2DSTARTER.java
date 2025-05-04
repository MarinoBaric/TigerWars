/*
@ASSESSME.USERID: eg9789
@ASSESSME.AUTHOR: Eldin Grebović
@ASSESSME.DESCRIPTION: 
@ASSESSME.ANALYZE: YES
 */
import java.awt.Color;
import static java.lang.Math.random;
import javafx.application.*;
import javafx.event.*;
import javafx.geometry.Bounds;
import javafx.geometry.Rectangle2D;
import javafx.scene.*;
import javafx.scene.image.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.animation.*;
import java.util.*;
import javafx.css.Size;
import javafx.scene.shape.Circle;
import javax.swing.plaf.basic.BasicLabelUI;

/**
 * PackmanGEOStarter with JavaFX and Thread
 */

public class Game2DSTARTER extends Application {
   // Window attributes
   private Stage stage;
   private Scene scene;
   private StackPane root;

   private static String[] args;

   private final static String ICON_IMAGE = "tiger_sprite.png"; // file with icon for a racer

   private SuperMarioRacer racer = null; // array of racers

   private List<SuperMarioRacer> npcRacerList = new ArrayList<>();

   private AnimationTimer timer; // timer to control animation

   private double movement = 100; // width (in pixels) of the icon

   // background
   private MovableBackground movableBack = null;
   private Rectangle2D screenSize = Screen.getPrimary().getVisualBounds();

   // main program
   public static void main(String[] _args) {
      args = _args;
      launch(args);
   }

   // start() method, called via launch
   public void start(Stage _stage) {
      // stage seteup
      stage = _stage;
      stage.setTitle("Game2D Starter");
      stage.setOnCloseRequest(
            new EventHandler<WindowEvent>() {
               public void handle(WindowEvent evt) {
                  System.exit(0);
               }
            });

      // root pane
      root = new StackPane();

      // create an array of Racers (Panes) and start
      initializeScene();
   }

   // start the race
   public void initializeScene() {

      // create a racer
      racer = new SuperMarioRacer();

      //create npc
      Random randLocation= new Random();
      for (int i=0; i < 5; i++){
        SuperMarioRacer npc= new SuperMarioRacer();
        npc.setTranslateX(screenSize.getWidth()/2+randLocation.nextInt(1601) - 800); 
        npc.setTranslateY(screenSize.getHeight()/2+randLocation.nextInt(1601) - 800); 
        npcRacerList.add(npc);
       // root.getChildren().add(npc);

      }

      // add background
      this.movableBack = new MovableBackground();

      // Add super mario and background on the StackPane
      root.getChildren().addAll(movableBack, racer);
      npcRacerList.stream().forEach(x->root.getChildren().add(x));


      // display the window
      scene = new Scene(root, screenSize.getWidth(), screenSize.getHeight());
      // scene.getStylesheets().addAll(this.getClass().getResource("style.css").toExternalForm());

      stage.setScene(scene);
      stage.show();

      racer.setTranslateX(screenSize.getWidth()/2 - 100);
      racer.setTranslateY(screenSize.getHeight()/2 - 100);

    //NPC THREAD
    Thread npcThread = new Thread(()->{
      Random randTime = new Random();
      Map<SuperMarioRacer, Integer> npcSpeedX = new HashMap<>();
      Map<SuperMarioRacer, Integer> npcSpeedY = new HashMap<>();
      Map<SuperMarioRacer, Long> changeTime = new HashMap<>();

      for(SuperMarioRacer npc : npcRacerList){
         npcSpeedX.put(npc, 0);
         npcSpeedY.put(npc, 0);
         changeTime.put(npc, System.currentTimeMillis());


      }

      

      while (true) {
         try {

            for(SuperMarioRacer npc : npcRacerList){
               npc.racePosX += npcSpeedX.get(npc);
               npc.racePosY += npcSpeedY.get(npc);

               double halfW = screenSize.getWidth() / 2;
               double halfH = screenSize.getHeight() / 2;

               //APPLY BORDERS HERE
               npc.racePosX = Math.max((int) - halfW + npc.Sprite_W / 2, Math.min(npc.racePosX, (int)halfW - npc.Sprite_W/2));
               npc.racePosY = Math.max((int) - halfH + npc.Sprite_H / 2, Math.min(npc.racePosY, (int)halfH - npc.Sprite_H/2));


               Platform.runLater(()->npc.update());////////////////////////////////////////////////////////////////////////////////////////


               if(System.currentTimeMillis() - changeTime.get(npc) > 500 + randTime.nextInt(1000)){
                  int direction = randTime.nextInt(4);
                  
                  switch(direction){
                     case 0:
                     npcSpeedX.put(npc, 0);
                     npcSpeedY.put(npc, -8);
                        break;
                     case 1:
                     npcSpeedX.put(npc, 0);
                     npcSpeedY.put(npc, 8);
                        break;
                     case 2:
                     npcSpeedX.put(npc, -8);
                     npcSpeedY.put(npc, 0);
                        break;
                     case 3:
                     npcSpeedX.put(npc,8);
                     npcSpeedY.put(npc, 0);
                        break;
                  }
                  changeTime.put(npc, System.currentTimeMillis());

            }
      }

            Thread.sleep(30);

         } catch (Exception e) {
            e.printStackTrace();
         }
      }
    });
    npcThread.setDaemon(true);
    npcThread.start();
 

      // set the keyboard event
      scene.setOnKeyPressed(event -> handleKeyPress(event.getCode()));
      scene.setOnKeyReleased(event -> handleKeyRelease(event.getCode()));

      // Use an animation to update the screen - this is updated based on FPS
      timer = new AnimationTimer() {
         public void handle(long now) {

            movableBack.update();

         }
      };

      // TimerTask to delay start of race for 2 seconds
      TimerTask task = new TimerTask() {
         public void run() {
            timer.start();
         }
      };
      Timer startTimer = new Timer();
      long delay = 1000L;
      startTimer.schedule(task, delay);
   }

   // Method to handle key presses
   private void handleKeyPress(KeyCode code) {
      switch (code) {
         case UP:
            System.out.println("UP_PRESS");
            racer.speedY = -4;
            break;
         case DOWN:
            System.out.println("DOWN");
            racer.speedY = 4;
            break;
         case LEFT:
            System.out.println("LEFT");
            racer.speedX = -4;
            break;
         case RIGHT:
            System.out.println("RIGHT");
            racer.speedX = 4;
            break;
         default:
            // Ignore other keys
            break;
      }
   }

   private void handleKeyRelease(KeyCode code) {
      switch (code) {
         case UP:
            racer.speedY = 0;
            break;
         case DOWN:
            racer.speedY = 0;
            break;
         case LEFT:
            racer.speedX = 0;
            break;
         case RIGHT:
            racer.speedX = 0;
            break;
         default:
            // Ignore other keys
            break;
      }
   }

   /**
    * Racer creates the race lane (Pane) and the ability to
    * keep itself going (Runnable)
    */

   protected class MovableBackground extends Pane {

      private int moveX;
      private int moveY;
      private ImageView aPicView; // a view of the icon ... used to display and move the image
      private final int BACK_W = 3000;
      private final int BACK_H = 3046;
      private List<Ball> balls = new ArrayList<>();
      private Random random = new Random();

      private static int ballCounter=0;


      public MovableBackground() {
         // Draw the icon for the racer
         aPicView = new ImageView(new Image(getClass().getResourceAsStream("jungle_sprite.png")));
         aPicView.setFitWidth(3000);
         aPicView.setFitHeight(3046);

         this.getChildren().add(aPicView);

         for (int i = 0; i< 20; i++) {
            if(ballCounter < 3){
            addRandomBall();
            ballCounter+=1;
            }
         }
      }

      private void addRandomBall() {
         int x = random.nextInt(BACK_W);
         int y = random.nextInt(BACK_H);

         double tigerX = moveX + racer.getTranslateX();
         double tigerY = moveY + racer.getTranslateY();
         double distanceToTiger = Math.hypot(x-tigerX, y-tigerY);

         if(distanceToTiger<150){
            x+=200;
            y+=200;

            x= Math.min(x, BACK_W - 10);
            y = Math.min(y, BACK_H - 10);
         }


         Ball b = new Ball (random.nextInt(BACK_W), random.nextInt(BACK_H));
         balls.add(b);
         this.getChildren().add(b);
      }

      public void update() {

         double screenW = screenSize.getWidth();
         double screenH = screenSize.getHeight();

         double halfW = screenW / 2;
         double halfH = screenH / 2;

         boolean movingX = false;
         boolean movingY = false;

         if (Math.abs(racer.racePosX) < 10) {
            int newX = moveX + (int) racer.speedX;
            if (newX >= 0 && newX <= BACK_W - screenW) {
               moveX = newX;
               movingX = true;
            }
         }

         if (Math.abs(racer.racePosY) < 10) {
            int newY = moveY + (int) racer.speedY;
            if (newY >= 0 && newY <= BACK_H - screenH) {
               moveY = newY;
               movingY = true;
            }
         }
         
         if (!movingX) {
             racer.racePosX += racer.speedX;
             racer.update();
         }

         if (!movingY) {
            racer.racePosY += racer.speedY;
            racer.update();
         }

         aPicView.setTranslateX(-moveX);
         aPicView.setTranslateY(-moveY);

        
            

         

         for(Ball b : balls){
            b.setTranslateX(b.startX - moveX);
            b.setTranslateY(b.startY - moveY);
         }

         Iterator<Ball> iterator = balls.iterator();
         while (iterator.hasNext()) {
            Ball b = iterator.next();
            Bounds bBounds = b.getBoundsInParent();
            Bounds rBounds = racer.localToParent(racer.getBoundsInLocal());
            if (bBounds.intersects(rBounds)) {
               this.getChildren().remove(b);
               iterator.remove();
               racer.grow();
               for (int i = 0; i < 1; i++) addRandomBall();
            }
         }
         //same logic but for npc collision
         Iterator<SuperMarioRacer> npcIterator = npcRacerList.iterator();
         while (npcIterator.hasNext()) {
            SuperMarioRacer npc = npcIterator.next();
            double dx = racer.getTranslateX() - npc.getTranslateX();
            double dy = racer.getTranslateY() - npc.getTranslateY();
            double distance = Math.hypot(dx, dy);
            if (distance < (racer.Sprite_W/2 + npc.Sprite_W/2) + 10) {
               if(racer.Sprite_W > npc.Sprite_W && racer.Sprite_H > npc.Sprite_H){
                  root.getChildren().remove(npc);
                  npcIterator.remove();
                  racer.grow();
               }
            }
         }

      }

   }

   protected class Ball extends StackPane {
      private int startX;
      private int startY;

      public Ball(int x, int y) {
         this.startX = x;
         this.startY = y;
         Circle circle = new Circle(10);
         circle.setFill(javafx.scene.paint.Color.RED);
         this.getChildren().add(circle);
         this.setTranslateX(startX);
         this.setTranslateY(startY);
      }
   }

   protected class SuperMarioRacer extends Pane {
      private int racePosX = 0; // x position of the racer
      private int racePosY = 0; // x position of the racer
      private int raceROT = 0; // x position of the racer
      private ImageView aPicView; // a view of the icon ... used to display and move the image
      private double speedX = 0;
      private double speedY = 0;
      private boolean inUse = false;

      private int Sprite_W = 200;
      private int Sprite_H = 200;

      public SuperMarioRacer() {
         // Draw the icon for the racer
         aPicView = new ImageView(new Image(getClass().getResourceAsStream("tiger_sprite.png")));
         aPicView.setFitWidth(Sprite_W);
         aPicView.setFitHeight(Sprite_H);
         this.getChildren().add(aPicView);
      }

      /**
       * update() method keeps the thread (racer) alive and moving.
       */
      public void update() {

         System.out.println(racePosY);
         
         double halfW = screenSize.getWidth() / 2;
         double halfH = screenSize.getHeight() / 2;

         racePosX = Math.max((int)-halfW + Sprite_W / 2, Math.min(racePosX, (int)halfW - Sprite_W / 2));
         racePosY = Math.max((int)-halfH + Sprite_H / 2, Math.min(racePosY, (int)halfH - Sprite_H / 2));

         aPicView.setTranslateX(racePosX);
         aPicView.setTranslateY(racePosY);
        
      }
      
      public void grow() {
         if(Sprite_W < 400 && Sprite_H < 400){
            Sprite_W += 5;
            Sprite_H += 5;
            aPicView.setFitWidth(Sprite_W);
            aPicView.setFitHeight(Sprite_H);
         }
      }

      // end update()

      public void stopRacer() {
         racePosX += 0;
         racePosY += 0;
      }
   } // end inner class Racer

}

// end class Races