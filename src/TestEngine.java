
public class TestEngine {

    public TestResult performTest(
            Device device,
            Measurement[] measurements) {

        TestResult result =
                new TestResult(device.getDeviceID());

        // Check each measurement
        for (Measurement measurement : measurements) {

            result.addMeasurement(measurement);
        }

        return result;
    }
}
