package org.dimanu.parrot;

public abstract class Parrot {

    protected static final double BASE_SPEED = 12.0;

    public static Parrot createParrot(ParrotType type, int numberOfCoconuts, double voltage, boolean isNailed) {
        return switch (type) {
            case EUROPEAN -> new EuropeanParrot();
            case AFRICAN -> new AfricanParrot(numberOfCoconuts);
            case NORWEGIAN_BLUE -> new NorwegianBlueParrot(voltage, isNailed);
            case null -> throw new IllegalArgumentException("Unknown parrot type: " + type);
        };
    }

    public abstract double getSpeed();

    public abstract String getCry();
}