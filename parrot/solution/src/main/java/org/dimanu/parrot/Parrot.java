package org.dimanu.parrot;

public class Parrot {

    protected static final double BASE_SPEED = 12.0;

    private final ParrotType type;
    private final int numberOfCoconuts;
    private final double voltage;
    private final boolean isNailed;

    public Parrot(ParrotType type, int numberOfCoconuts, double voltage, boolean isNailed) {
        this.type = type;
        this.numberOfCoconuts = numberOfCoconuts;
        this.voltage = voltage;
        this.isNailed = isNailed;
    }

    public static Parrot createParrot(ParrotType type, int numberOfCoconuts, double voltage, boolean isNailed) {
        if (type == ParrotType.EUROPEAN){
            return new EuropeanParrot(type, numberOfCoconuts, voltage, isNailed);
        }
        if (type == ParrotType.AFRICAN){
            return new AfricanParrot(type, numberOfCoconuts, voltage, isNailed);
        }
        if (type == ParrotType.NORWEGIAN_BLUE){
            return new NorwegianBlueParrot(type, numberOfCoconuts, voltage, isNailed);
        }
        throw new IllegalArgumentException("Unknown parrot type: " + type);
    }

    public double getSpeed() {
        return switch (type) {
            case EUROPEAN -> BASE_SPEED;
            case AFRICAN -> Math.max(0, BASE_SPEED - getLoadFactor() * numberOfCoconuts);
            case NORWEGIAN_BLUE -> (isNailed) ? 0 : getBaseSpeed(voltage);
        };
    }

    private double getBaseSpeed(double voltage) {
        return Math.min(24.0, voltage * BASE_SPEED);
    }

    private double getLoadFactor() {
        return 9.0;
    }

    public String getCry() {
        return switch (type) {
            case EUROPEAN -> "Sqoork!";
            case AFRICAN -> "Sqaark!";
            case NORWEGIAN_BLUE -> voltage > 0 ? "Bzzzzzz" : "...";
        };
    }
}