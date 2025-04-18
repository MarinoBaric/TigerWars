
import javafx.application.*;
import javafx.event.*;
import javafx.geometry.Rectangle2D;
import javafx.scene.*;
import javafx.scene.image.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.animation.*;
import java.util.*;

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

      // add background
      this.movableBack = new MovableBackground();

      // Add super mario and background on the StackPane
      root.getChildren().addAll(movableBack, racer);

      // display the window
      scene = new Scene(root, screenSize.getWidth(), screenSize.getHeight());
      // scene.getStylesheets().addAll(this.getClass().getResource("style.css").toExternalForm());

      stage.setScene(scene);
      stage.show();

      racer.setTranslateX(screenSize.getWidth()/2 - 100);
      racer.setTranslateY(screenSize.getHeight()/2 - 100);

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

      public MovableBackground() {
         // Draw the icon for the racer
         aPicView = new ImageView("file:jungle_sprite.png");
         aPicView.setFitWidth(3000);
         aPicView.setFitHeight(3046);

         this.getChildren().add(aPicView);
      }

      public void update() {

         int newX = moveX + (int) racer.speedX;
         int newY = moveY + (int) racer.speedY;
         boolean movingX = false;
         boolean movingY = false;

         


         

         if (moveX >= 1436 || moveX <= 12) {

            if (moveX >= 1436 && newX < moveX && racer.racePosX == 0) {
               movingX = true;
               moveX = newX;
            } else {
               movingX = false;
            }
            if (moveX <= 12 && newX > moveX && racer.racePosX > 0) {
               movingX = true;
               moveX = newX;
            } else {
               movingX = false;
            }

         }

         else {
            moveX = newX;
            movingX = true;
            racer.stopRacer();

         }

         if (newY < 2180 || newY >= 0 && racer.racePosY == 0) {
            movingY = true;
            moveY = newY;

         }

         if (moveY <= 0) {
            movingY = false;

         }
         if (moveY >= 2180) {
            movingY = false;

         }

         if (!movingY) {
            racer.racePosY += racer.speedY;
            racer.update();
         }
         if (!movingX) {
            racer.racePosX += racer.speedX;
            racer.update();
         }

         aPicView.setTranslateX(-moveX);
         aPicView.setTranslateY(-moveY);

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

      public SuperMarioRacer() {
         // Draw the icon for the racer
         aPicView = new ImageView("file:tiger_sprite.png");
         this.getChildren().add(aPicView);
      }

      /**
       * update() method keeps the thread (racer) alive and moving.
       */
      public void update() {

         System.out.println(racePosY);
         


         if (racePosX >= 704) {
            racePosX = 704;
         }
         if (racePosX <= -704) {
            racePosX = -704;
         }

         if (racePosY <= -152) {
            racePosY = -152;
         }
         if (racePosY >= 2800) {
            racePosY = 2800;
         }

         aPicView.setTranslateX(racePosX);
         aPicView.setTranslateY(racePosY);

      } // end update()

      public void stopRacer() {
         racePosX += 0;
         racePosY += 0;
      }
   } // end inner class Racer

}

// end class Races
