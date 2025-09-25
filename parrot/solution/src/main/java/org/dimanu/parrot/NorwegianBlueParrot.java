package org.dimanu.parrot;

public class NorwegianBlueParrot extends Parrot {
    private static final double BASE_SPEED = 12.0;
    private static final int MIN_SPEED = 0;
    private static final double MAX_SPEED = 24.0;
    private static final int MIN_VOLTAGE = 0;

    private final double voltage;
    private final boolean isNailed;

    public NorwegianBlueParrot(double voltage, boolean isNailed) {
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    @Override
    public double calculateSpeed() {
        return (isNailed) ? MIN_SPEED : calculateSpeedBasedOnVoltage(voltage);
    }

    private double calculateSpeedBasedOnVoltage(double voltage) {
        return Math.min(MAX_SPEED, voltage * BASE_SPEED);
    }

    @Override
    public String getCry() {
        return voltage > MIN_VOLTAGE ? "Bzzzzzz" : "...";
    }
}
