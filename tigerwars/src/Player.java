/*
@ASSESSME.USERID: eg9789
@ASSESSME.AUTHOR: Eldin Grebović
@ASSESSME.DESCRIPTION: 
@ASSESSME.ANALYZE: YES
 */
import javafx.geometry.Rectangle2D;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;


public class Player extends GameObject{
    private static final String PLAYER_IMAGE = "tiger_sprite.png";

    private int width = 40;
    private int height = 40;
    private double speedX = 0;
    private double speedY = 0;

    private ImageView sprite;

    public Player (Rectangle2D screenBounds) {
        super(screenBounds);

        sprite = new ImageView(new Image(getClass().getResourceAsStream(PLAYER_IMAGE)));
        sprite.setFitHeight(height);
        sprite.setFitWidth(width);

        getChildren().add(sprite);
    }

    public void setSpeedX(double speedX){
        this.speedX = speedX;
    }
    public void setSpeedY(double speedY){
        this.speedY = speedY;
    }

    

    public double getSpeedX() {
        return speedX;
    }

    public double getSpeedY() {
        return speedY;
    }

    public void grow(int multiplier){
        width += 5*multiplier;
        height+= 5 *multiplier;
        sprite.setFitWidth(width);
        sprite.setFitHeight(height);

        System.out.println("Player grew to size: X" + width + ", Y" + height);
    }

    @Override
    protected int getObjectWidth() {
        return width;
    }

    @Override
    protected int getObjectHeight() {
        return height;
    }

    public boolean isBiggerThan (NPC npc){
        return this.width > npc.getObjectWidth();
    }
    
}
