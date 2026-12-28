
import java.util.ArrayList;

public class TestResult {

    private String deviceID;
    private ArrayList<Measurement> measurements;
    private ArrayList<String> faults;
    private boolean passed;

    public TestResult(String deviceID) {

        this.deviceID = deviceID;

        measurements = new ArrayList<>();
        faults = new ArrayList<>();

        passed = true;
    }

    public void addMeasurement(Measurement measurement) {

        measurements.add(measurement);

        if (!measurement.isWithinRange()) {

            passed = false;

            String fault = measurement.getName()
                    + " is outside the acceptable range.";

            faults.add(fault);
        }
    }

    public String getDeviceID() {
        return deviceID;
    }

    public ArrayList<Measurement> getMeasurements() {
        return measurements;
    }

    public ArrayList<String> getFaults() {
        return faults;
    }

    public boolean isPassed() {
        return passed;
    }
}
