
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MeasurementTest {

    // ==============================
    // VOLTAGE TESTS (21.6 - 26.4 V)
    // ==============================

    @Test
    public void testVoltageWithinRange() {

        Measurement voltage =
                new Measurement("Voltage", 24.0, 21.6, 26.4, "V");

        assertTrue(voltage.isWithinRange());
    }

    @Test
    public void testVoltageBelowRange() {

        Measurement voltage =
                new Measurement("Voltage", 18.0, 21.6, 26.4, "V");

        assertFalse(voltage.isWithinRange());
    }

    @Test
    public void testVoltageAboveRange() {

        Measurement voltage =
                new Measurement("Voltage", 28.0, 21.6, 26.4, "V");

        assertFalse(voltage.isWithinRange());
    }

    @Test
    public void testVoltageLowerBoundary() {

        Measurement voltage =
                new Measurement("Voltage", 21.6, 21.6, 26.4, "V");

        assertTrue(voltage.isWithinRange());
    }

    @Test
    public void testVoltageUpperBoundary() {

        Measurement voltage =
                new Measurement("Voltage", 26.4, 21.6, 26.4, "V");

        assertTrue(voltage.isWithinRange());
    }


    // ==============================
    // TEMPERATURE TESTS (-10 - 60 C)
    // ==============================

    @Test
    public void testTemperatureWithinRange() {

        Measurement temperature =
                new Measurement("Temperature", 25.0, -10, 60, "C");

        assertTrue(temperature.isWithinRange());
    }

    @Test
    public void testTemperatureBelowRange() {

        Measurement temperature =
                new Measurement("Temperature", -15.0, -10, 60, "C");

        assertFalse(temperature.isWithinRange());
    }

    @Test
    public void testTemperatureAboveRange() {

        Measurement temperature =
                new Measurement("Temperature", 65.0, -10, 60, "C");

        assertFalse(temperature.isWithinRange());
    }


    // ==============================
    // CURRENT TESTS (0 - 5 A)
    // ==============================

    @Test
    public void testCurrentWithinRange() {

        Measurement current =
                new Measurement("Current", 2.0, 0, 5, "A");

        assertTrue(current.isWithinRange());
    }

    @Test
    public void testCurrentBelowRange() {

        Measurement current =
                new Measurement("Current", -1.0, 0, 5, "A");

        assertFalse(current.isWithinRange());
    }

    @Test
    public void testCurrentAboveRange() {

        Measurement current =
                new Measurement("Current", 6.0, 0, 5, "A");

        assertFalse(current.isWithinRange());
    }
}

