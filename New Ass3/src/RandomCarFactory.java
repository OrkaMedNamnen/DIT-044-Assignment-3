
import java.util.Random;

public class RandomCarFactory extends CarFactory {

    private final Random random = new Random();

    private final CarFactory volvoFactory = new VolvoFactory();
    private final CarFactory saabFactory = new SaabFactory();

    @Override
    public Car createCar(int x, int y) {
        if (random.nextBoolean()) {
            return volvoFactory.createCar(x, y);
        } else {
            return saabFactory.createCar(x, y);
        }
    }
}