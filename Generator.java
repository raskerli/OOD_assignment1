/*
 * Name: Rafig Asgarli
 * Project: Random Number Generator Analysis
 * Class: Object Oriented Analy & Design
 * Date: February 9, 2026
 *
 * Description: Generates random numbers and analyzes them.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

// A class definition
public class Generator {

    // A class attribute
    private static final int W = 15; // Width for columns

    // A method definition
    // Accessibility: public
    public ArrayList<Double> populate(int n, int type) {
        // Object instantiation
        ArrayList<Double> list = new ArrayList<>();

        if (type == 1) {
            // Using java.util.Random
            Random r = new Random();
            for (int i = 0; i < n; i++) list.add(r.nextDouble());
        } else if (type == 2) {
            // Using Math.random()
            for (int i = 0; i < n; i++) list.add(Math.random());
        } else {
            // Using ThreadLocalRandom
            for (int i = 0; i < n; i++) list.add(ThreadLocalRandom.current().nextDouble());
        }

        return list;
    }

    // A method definition
    public ArrayList<Double> statistics(ArrayList<Double> data) {
        // Object instantiation
        ArrayList<Double> out = new ArrayList<>();

        if (data == null || data.isEmpty()) return out;

        double n = data.size();
        double min = Collections.min(data);
        double max = Collections.max(data);
        double sum = 0.0;

        // Calculate Mean
        for (Double x : data) sum += x;
        double mean = sum / n;

        // Calculate Standard Deviation
        double sqDiff = 0.0;
        for (Double x : data) sqDiff += Math.pow(x - mean, 2);

        // Handle n=1 case
        double sd = (n > 1) ? Math.sqrt(sqDiff / (n - 1)) : 0.0;

        // Store: [n, mean, stddev, min, max]
        out.add(n);
        out.add(mean);
        out.add(sd);
        out.add(min);
        out.add(max);

        return out;
    }

    // A method definition
    public void display(ArrayList<Double> row, boolean showHeader) {
        if (showHeader) {
            System.out.printf("%-" + W + "s %-" + W + "s %-" + W + "s %-" + W + "s %-" + W + "s%n",
                    "N", "Mean", "StdDev", "Min", "Max");
            System.out.println("---------------------------------------------------------------------------");
        }

        if (row != null) {
            System.out.printf("%-" + W + ".0f %-" + W + ".5f %-" + W + ".5f %-" + W + ".5f %-" + W + ".5f%n",
                    row.get(0), row.get(1), row.get(2), row.get(3), row.get(4));
        }
    }

    // A method definition
    public void execute() {
        int[] sizes = {100, 10000, 1000000};

        for (int n : sizes) {
            System.out.println("\nSample Size: " + n);
            boolean head = true;

            // Loop 3 times for the 3 generator types
            for (int i = 1; i <= 3; i++) {
                ArrayList<Double> data = populate(n, i);
                ArrayList<Double> stats = statistics(data);

                display(stats, head);
                head = false; // Only show header once per block
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        // Object instantiation
        Generator g = new Generator();
        g.execute();
    }
}