import java.util.Scanner;

public class DistanceFromAverage {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int MAX = 15;
        final double SENTINEL = 99999;

        double[] values = new double[MAX];
        int count = 0;

        System.out.println("=== Distance From Average ===");
        System.out.println("Enter up to " + MAX + " double values.");
        System.out.println("Type " + (int)SENTINEL + " to stop.\n");

        // TODO 1: Loop while count < MAX
        // - prompt user each time
        // - read double
        // - if value == SENTINEL -> stop loop
        // - else store and increment count
        double value;
        while (count < MAX) {
            System.out.print("Enter value: ");
            value = input.nextDouble();
            if (value == SENTINEL) break;
            values[count++] = value;
        }

        // TODO 2: If count == 0, print:
        // "Error: No numbers entered."
        // and exit
        if (count == 0) {
            System.out.println("Error: No numbers entered.");
            return;
        }

        // TODO 3: Compute average (sum / count)
        double average = 0;
        for (int i = 0; i < count; i++) {
            average += values[i];
        }
        average /= count;

        // TODO 4: Display:
        // - count
        // - average
        // - each entered value and its distance from average (value - average)
        // Tip: use printf for formatting
        System.out.printf("Count: %d\nAverage: %.2f\n", count, average);
        for (int i = 0; i < count; i++) {
            System.out.printf("%.2f: %.2f\n", values[i], Math.abs(values[i] - average));
        }

        input.close();
    }
}
