# Production Testing & Fault Analysis System

A Java-based application that simulates the production testing of industrial electronic controllers. The system evaluates device measurements against predefined acceptance limits, identifies potential faults, and generates automated test reports.

## Project Overview

In industrial production, electronic devices need to be tested to ensure that their measurements meet defined operating specifications.

This project simulates a production testing workflow for a 24 V industrial electronic controller. Users can enter device information and measurement values, while the application automatically evaluates the results and determines whether the device passes or fails the test.

## Features

- **Device Management:** Enter and manage device ID and device name.
- **Measurement Validation:** Evaluate voltage, temperature and current against predefined acceptance limits.
- **Automated Fault Detection:** Identify measurements outside acceptable ranges.
- **Test Result Evaluation:** Determine the overall PASS/FAIL status of a device.
- **Test Reporting:** Generate text-based production test reports.
- **Unit Testing:** Use JUnit 5 to verify measurement validation logic.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| JUnit 5 | Automated unit testing |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |

## Measurement Specifications

The application uses illustrative acceptance limits for a simulated industrial controller.

| Parameter | Minimum | Maximum | Unit |
|---|---:|---:|---|
| Voltage | 21.6 | 26.4 | V |
| Temperature | -10 | 60 | °C |
| Current | 0 | 5 | A |

*Note: These values are illustrative project assumptions and are not official specifications for a particular industrial controller.*

## Application Workflow

1. Enter the device ID and device name.
2. Enter voltage, temperature and current measurements.
3. Validate each measurement against its predefined limits.
4. Identify measurements outside the acceptable ranges.
5. Calculate the overall device test status.
6. Generate a text-based test report.

## Project Structure

```text
testing/
│
├── src/
│   ├── Device.java
│   ├── Main.java
│   ├── Measurement.java
│   ├── TestEngine.java
│   ├── TestReport.java
│   └── TestResult.java
│
├── test/
│   └── MeasurementTest.java
│
└── README.md
```

## Unit Testing

JUnit 5 is used to test the measurement validation functionality.

The current test suite covers:

- Measurements within the acceptable range.
- Measurements below the minimum limit.
- Measurements above the maximum limit.
- Lower and upper voltage boundary values.
- Valid and invalid temperature measurements.
- Valid and invalid current measurements.

The tests verify that the `isWithinRange()` method returns the expected Boolean result for different input values.

## Running the Application

1. Clone the repository:

```bash
git clone https://github.com/Dilshi-R/production-testing-fault-analysis.git
```

2. Open the project in IntelliJ IDEA.
3. Configure the Java SDK.
4. Run `Main.java`.
5. Enter the device information and measurement values.
6. View the test results and generated report.

## Running Unit Tests

1. Configure JUnit 5 in IntelliJ IDEA.
2. Open `MeasurementTest.java`.
3. Right-click and select **Run 'MeasurementTest'**.
4. Review the test execution results.

## Future Improvements

- Add a graphical user interface (GUI).
- Store production test results in a relational database.
- Support multiple device models with configurable acceptance limits.
- Export test reports in CSV format.
- Extend automated testing to cover fault detection and overall test evaluation.
- Integrate external production or ERP systems.

## Project Purpose

This project was developed as a practical exercise in Java application development, automated software testing, measurement validation and fault analysis in an industrial production context.
