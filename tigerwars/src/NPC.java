/*
@ASSESSME.USERID: eg9789
@ASSESSME.AUTHOR: Eldin Grebović
@ASSESSME.DESCRIPTION: 
@ASSESSME.ANALYZE: YES
 */
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class NPC extends GameObject{
    private static final String NPC_IMAGE = "tiger_sprite.png";
    private int width = 120;
    private int height= 120;

    private double worldX;
    private double worldY;

    private ImageView sprite;

    public NPC(Rectangle2D screenBounds){
        super(screenBounds);

        sprite = new ImageView(new Image(getClass().getResourceAsStream(NPC_IMAGE)));
        sprite.setFitHeight(height);
        sprite.setFitWidth(width);

        getChildren().add(sprite);
    }

    public void setWorldPosition(double x, double y){
        this.worldX = x;
        this.worldY = y;

    }

    public double getWorldX() {
        return worldX;
    }

    public double getWorldY() {
        return worldY;
    }

    public void grow(int multiplier){
        width += 5*multiplier;
        height+= 5 *multiplier;
        sprite.setFitWidth(width);
        sprite.setFitHeight(height);

        System.out.println("NPC grew to size: X" + width + ", Y" + height);
    }

    public void updateScreenPosition(int viewportX, int viewportY){
        setTranslateX(worldX - viewportX);
        setTranslateY(worldY - viewportY);

        boolean visible = isInViewport(viewportX, viewportY);
        setVisible(visible);

    }

    private boolean isInViewport (int viewportX, int viewportY){
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();

        return worldX + width > viewportX &&
               worldX < viewportX + screenWidth &&
               worldY + height > viewportY && 
               worldY < viewportY + screenHeight;
    }

    

    @Override
    protected int getObjectWidth() {
        return width;
    }

    @Override
    protected int getObjectHeight() {
        return height;
    }

    public boolean isBiggerThan(Player player){
        return this.width > player.getObjectWidth();
    }
}
