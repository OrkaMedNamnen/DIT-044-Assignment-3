import java.awt.Dimension;

public class SaabFactory extends CarFactory {

    @Override
    public Car createCar(int x, int y) {

        String imagePath = "pics/Saab95.jpg";
        Dimension size = CarApplication.imageSize(imagePath);

        return new Saab95(
                x,
                y,
                size.width,
                size.height,
                imagePath
        );
    }
}