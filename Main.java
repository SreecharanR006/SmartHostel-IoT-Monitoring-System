import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Sensor sensor = new Sensor();
        Scanner sc = new Scanner(System.in);

        ArrayList<Room> rooms = new ArrayList<>();

        // Create 3 Rooms
        rooms.add(new Room(101));
        rooms.add(new Room(102));
        rooms.add(new Room(103));

        while (true) {

            System.out.println("\n==== SMART HOSTEL MONITORING ====");
            System.out.println("1. Refresh All Rooms");
            System.out.println("2. View Average Temperature");
            System.out.println("3. Save Logs to File");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (Room room : rooms) {
                        double temp = sensor.getTemperature();
                        double hum = sensor.getHumidity();
                        boolean gas = sensor.detectGasLeak();

                        room.updateRoom(temp, hum, gas);
                        room.displayStatus();
                    }
                    break;

                case 2:
                    for (Room room : rooms) {
                        System.out.printf("Room %d Avg Temp: %.2f °C\n",
                                room.getRoomNumber(),
                                room.getAverageTemperature());
                    }
                    break;

                case 3:
                    saveLogs(rooms);
                    break;

                case 0:
                    System.out.println("System shutting down...");
                    return;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    public static void saveLogs(ArrayList<Room> rooms) {
        try {
            FileWriter writer = new FileWriter("room_logs.txt");

            for (Room room : rooms) {
                writer.write("Room " + room.getRoomNumber() +
                        " Avg Temp: " + room.getAverageTemperature() + "\n");
            }

            writer.close();
            System.out.println("Logs saved to room_logs.txt");

        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }
}
