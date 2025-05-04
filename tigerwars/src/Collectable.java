import java.util.Random;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class Collectable extends Pane {
    private static final int DEFAULT_SIZE = 50;
    private static final String FOOD_IMAGE = "meat.png";

    private final double startX;
    private final double startY;

    private int height = DEFAULT_SIZE;
    private int width = DEFAULT_SIZE;

    private int growthMultiplier;


    public Collectable(double x, double y){
        this.startX= x;
        this.startY=y;

        Random random = new Random();
        this.growthMultiplier = random.nextInt(5)+1;

        ImageView foodImage = new ImageView(new Image(getClass().getResourceAsStream(FOOD_IMAGE)));
        foodImage.setFitHeight(height);
        foodImage.setFitWidth(width);
        getChildren().add(foodImage);

        foodImage.setFitWidth(width * (0.8 + growthMultiplier *0.1));
        foodImage.setFitHeight(height * (0.8 + growthMultiplier *0.1));

        setTranslateX(x);
        setTranslateY(y);

    }


    public double getStartX() {
        return startX;
    }


    public double getStartY() {
        return startY;
    }


    public int getObjectHeight() {
        return height;
    }


    public int getObjectWidth() {
        return width;
    }


    public int getGrowthMultiplier() {
        return growthMultiplier;
    }

}
