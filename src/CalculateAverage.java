import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

public class CalculateAverage {

    private static class StationStats {
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        double sum = 0.0;
        long count = 0;

        void update(double temp) {
            if (temp < min) min = temp;
            if (temp > max) max = temp;
            sum += temp;
            count++;
        }

        private static double round(double sum, double count) {
            final var value = (Math.round(sum * 10.0) / 10.0) / count;
            return Math.round(value * 10.0) / 10.0;
        }

        @Override
        public String toString() {
            return min + "/" + round(sum, count) + "/" + max;
        }
    }

    public static void main(String[] args) {
        String fileName = "src/test/resources/measurements.txt";
        Map<String, StationStats> stations = new TreeMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                int sep = line.indexOf(';');
                if (sep == -1) continue;

                String name = line.substring(0, sep);
                double temp = Double.parseDouble(line.substring(sep + 1));

                stations.computeIfAbsent(name, k -> new StationStats()).update(temp);
            }

            String result = stations.toString();
            System.out.println(result.substring(1, result.length() - 1));

        } catch (IOException e) {
            System.out.println("File not found!");
        }
    }
}