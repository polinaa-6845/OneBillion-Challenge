import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Generator {
    public static void main(String[] args) {
        String fileName = "test/resources/measurements.txt";
        String[] cities = {"Kyiv", "Lviv", "Odesa", "London", "Paris", "Berlin"};
        Random random = new Random();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 0; i < 1000000; i++) {
                String city = cities[random.nextInt(cities.length)];
                double temp = -20.0 + (random.nextDouble() * 50.0);
                writer.write(city + ";" + Math.round(temp * 10.0) / 10.0);
                writer.newLine();
            }
            System.out.println("File created!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}