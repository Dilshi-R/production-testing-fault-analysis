import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. Enter device information
        System.out.println("=== PRODUCTION TESTING SYSTEM ===");

        System.out.print("Enter Device ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Device Name: ");
        String name = scanner.nextLine();

        Device device = new Device(id, name);

        // 2. Enter measurements
        System.out.println("\nEnter device measurements:");

        System.out.print("Voltage (V): ");
        double voltage = scanner.nextDouble();

        System.out.print("Temperature (C): ");
        double temperature = scanner.nextDouble();

        System.out.print("Current (A): ");
        double current = scanner.nextDouble();

        // 3. Create measurement objects
        Measurement[] measurements = {

                new Measurement("Voltage", voltage, 21.6, 26.4, "V"),

                new Measurement("Temperature", temperature, -10, 60, "C"),

                new Measurement("Current", current, 0, 5, "A")
        };

        // 4. Perform production test
        TestEngine engine = new TestEngine();

        TestResult result =
                engine.performTest(device, measurements);

        // 5. Display test results
        System.out.println("\n===== TEST RESULTS =====");

        System.out.println("Device ID: " + result.getDeviceID());

        for (Measurement measurement : result.getMeasurements()) {

            System.out.println(
                    measurement.getName() + ": "
                            + measurement.getValue() + " "
                            + measurement.getUnit()
                            + " - "
                            + (measurement.isWithinRange() ? "PASS" : "FAIL")
            );
        }

        // 6. Display overall status
        System.out.println("\nOverall Status: "
                + (result.isPassed() ? "PASS" : "FAIL"));

        // 7. Display detected faults
        if (!result.getFaults().isEmpty()) {

            System.out.println("\nDetected Faults:");

            for (String fault : result.getFaults()) {
                System.out.println("- " + fault);
            }
        }

        TestReport report = new TestReport();
        report.saveReport(device, result);

        scanner.close();
    }
}

