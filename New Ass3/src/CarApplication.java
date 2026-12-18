import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class CarApplication
{
    static void main()
{
    // Instance of this class

    int worldWidth = 800;
    int worldHeight = 560;
    CarModel model = new CarModel(worldWidth, worldHeight);          // full type
    CarController carController = new CarController(model);  // writer
    //Create factory adding random cars
    CarFactory randomCarFactory = new RandomCarFactory();

    CarView view = new CarView("CarSim 1.0", worldWidth,worldHeight, carController, model, randomCarFactory);

    CarFactory volvoFactory = new VolvoFactory();
    CarFactory saabFactory = new SaabFactory();

    carController.addCar(volvoFactory.createCar(0, 0));
    carController.addCar(saabFactory.createCar(100, 0));

    // Start a new view and send a reference to the controller
    carController.startTimer();
}
public static Dimension imageSize(String path)
{
    try
    {
        BufferedImage image = ImageIO.read(CarApplication.class.getResourceAsStream(path));
        return new Dimension(image.getWidth(), image.getHeight());
    }
    catch (IOException ex)
    {
        ex.printStackTrace();
    }
    return new Dimension(0, 0);
}
}