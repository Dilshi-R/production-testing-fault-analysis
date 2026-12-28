
import java.io.FileWriter;
import java.io.IOException;

public class TestReport {

    public void saveReport(Device device, TestResult result) {

        try {
            FileWriter writer = new FileWriter(
                    "TestReport_" + device.getDeviceID() + ".txt");

            writer.write("===== PRODUCTION TEST REPORT =====\n\n");

            writer.write("Device ID: " + device.getDeviceID() + "\n");
            writer.write("Device Name: " + device.getDeviceName() + "\n\n");

            writer.write("===== MEASUREMENT RESULTS =====\n");

            for (Measurement measurement : result.getMeasurements()) {

                writer.write(
                        measurement.getName() + ": "
                                + measurement.getValue() + " "
                                + measurement.getUnit()
                                + " - "
                                + (measurement.isWithinRange() ? "PASS" : "FAIL")
                                + "\n"
                );
            }

            writer.write("\nOverall Status: "
                    + (result.isPassed() ? "PASS" : "FAIL") + "\n");

            writer.write("\n===== DETECTED FAULTS =====\n");

            if (result.getFaults().isEmpty()) {
                writer.write("No faults detected.\n");
            } else {
                for (String fault : result.getFaults()) {
                    writer.write("- " + fault + "\n");
                }
            }

            writer.close();

            System.out.println("\nReport saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving report: " + e.getMessage());
        }
    }
}
