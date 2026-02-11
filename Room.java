import java.util.ArrayList;

public class Room {
    private int roomNumber;
    private double temperature;
    private double humidity;
    private boolean gasLeak;
    private boolean fanStatus;

    private ArrayList<Double> temperatureHistory = new ArrayList<>();

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void updateRoom(double temperature, double humidity, boolean gasLeak) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.gasLeak = gasLeak;

        temperatureHistory.add(temperature);

        // Smart Fan Logic
        fanStatus = temperature > 30;
    }

    public void displayStatus() {
        System.out.println("\n===== ROOM " + roomNumber + " DASHBOARD =====");
        System.out.printf("Temperature: %.2f °C\n", temperature);
        System.out.printf("Humidity: %.2f %%\n", humidity);
        System.out.println("Gas Leak: " + (gasLeak ? "⚠ DETECTED!" : "Safe"));
        System.out.println("Fan Status: " + (fanStatus ? "ON" : "OFF"));

        if (gasLeak) {
            System.out.println("🚨 ALERT: Gas leak detected!");
        }

        if (temperature > 35) {
            System.out.println("🔥 WARNING: High Temperature!");
        }
    }

    public double getAverageTemperature() {
        double sum = 0;
        for (double t : temperatureHistory) {
            sum += t;
        }
        return temperatureHistory.size() > 0 ? sum / temperatureHistory.size() : 0;
    }

    public int getRoomNumber() {
        return roomNumber;
    }
}
