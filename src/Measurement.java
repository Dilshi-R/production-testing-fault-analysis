
public class Measurement {

    private String name;
    private double value;
    private double minValue;
    private double maxValue;
    private String unit;

    public Measurement(String name, double value,
                       double minValue, double maxValue,
                       String unit) {

        this.name = name;
        this.value = value;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.unit = unit;
    }

    public String getName() {
        return name;
    }

    public double getValue() {
        return value;
    }

    public double getMinValue() {
        return minValue;
    }

    public double getMaxValue() {
        return maxValue;
    }

    public String getUnit() {
        return unit;
    }

    // Check whether measurement is within the allowed range
    public boolean isWithinRange() {

        return value >= minValue && value <= maxValue;
    }
}

