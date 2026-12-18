import java.awt.Dimension;

public class VolvoFactory extends CarFactory {

    @Override
    public Car createCar(int x, int y) {

        String imagePath = "pics/Volvo240.jpg";
        Dimension size = CarApplication.imageSize(imagePath);

        return new Volvo240(
                x,
                y,
                size.width,
                size.height,
                imagePath
        );
    }
}