import java.util.Random;

public class Sensor 
{
    private Random random = new Random();

    public double getTemperature() {
        return 20 + (40 - 20) * random.nextDouble();
    }

    public double getHumidity() {
        return 30 + (90 - 30) * random.nextDouble();
    }

    public boolean detectGasLeak() {
        return random.nextInt(20) == 1; // small chance of gas leak
    }
}
