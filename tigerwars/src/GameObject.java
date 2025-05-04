/*
@ASSESSME.USERID: eg9789
@ASSESSME.AUTHOR: Eldin Grebović
@ASSESSME.DESCRIPTION: 
@ASSESSME.ANALYZE: YES
 */
import javafx.geometry.Rectangle2D;
import javafx.scene.layout.Pane;

public abstract class GameObject extends Pane{
    protected double positionX;
    protected double positionY;

    protected Rectangle2D screenBounds;

    public GameObject(Rectangle2D screenBounds){
        this.screenBounds = screenBounds;
    }

    public void setPosition(double x, double y){
        this.positionX = x;
        this.positionY= y;
        updatePosition();
    }

    protected void updatePosition(){
        setTranslateX(positionX);
        setTranslateY(positionY);
    }

    protected void enforceBounds(){
        double halfW = screenBounds.getWidth() / 2;
        double halfH = screenBounds.getHeight() / 2;

        int objWidth = getObjectWidth();
        int objHeight = getObjectHeight();

        positionX = Math.max(-halfW + objWidth / 2, Math.min(positionX, halfW - objWidth/2));
        positionY = Math.max(-halfH + objHeight / 2, Math.min(positionY, halfH - objHeight/2));

    }

    protected abstract int getObjectWidth();
    protected abstract int getObjectHeight();
    
}
